package com.mss.mimesis.data.auth

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import com.mss.mimesis.BuildConfig
import com.mss.mimesis.data.local.ProgressStore
import com.mss.mimesis.data.model.CardRating
import com.mss.mimesis.data.model.DayActivity
import com.mss.mimesis.data.model.EnglishProgress
import com.mss.mimesis.data.model.LessonProgress
import com.mss.mimesis.data.model.SimuladoRecord
import com.mss.mimesis.data.model.RoutineDayGoal
import com.mss.mimesis.data.model.RoutinePlan
import com.mss.mimesis.data.model.UserProgress
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec
import kotlinx.coroutines.Dispatchers
import kotlinx.serialization.serializer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonArray
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.decodeFromJsonElement
import kotlinx.serialization.json.encodeToJsonElement
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.booleanOrNull
import kotlinx.serialization.json.intOrNull
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.longOrNull
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonArray
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody

data class AuthUser(
    val id: String,
    val email: String,
    val name: String,
    val provider: String = "email",
)

sealed interface AuthState {
    data object Guest : AuthState
    data class SignedIn(val user: AuthUser, val lastSyncAtMillis: Long = 0L) : AuthState
}

class AuthException(message: String) : Exception(message)

/**
 * Account client for the Cloudflare auth Worker. The refresh token is stored
 * encrypted with an Android Keystore key; the short-lived access token only
 * lives in memory. Passwords are sent over HTTPS and never stored locally.
 */
class AuthRepository(
    context: Context,
    private val progressStore: ProgressStore,
    private val json: Json,
) {
    private val prefs = context.getSharedPreferences("auth", Context.MODE_PRIVATE)
    private val client = OkHttpClient()
    private var accessToken: String? = null
    private val _state = MutableStateFlow<AuthState>(restoreState())
    val state: StateFlow<AuthState> = _state.asStateFlow()

    val guestChosen: Boolean get() = prefs.getBoolean(KEY_GUEST, false)

    fun chooseGuest() {
        prefs.edit().putBoolean(KEY_GUEST, true).apply()
        _state.value = AuthState.Guest
    }

    /** Updates the display name shown in the profile on this device. */
    fun updateDisplayName(name: String) {
        val current = _state.value as? AuthState.SignedIn ?: return
        if (name.isBlank()) return
        prefs.edit().putString(KEY_USER_NAME, name).apply()
        _state.value = current.copy(user = current.user.copy(name = name))
    }

    suspend fun register(name: String, email: String, password: String) =
        authenticate("/v1/auth/register", "email", buildJsonObject {
            put("name", name); put("email", email); put("password", password)
        })

    suspend fun login(email: String, password: String) =
        authenticate("/v1/auth/login", "email", buildJsonObject {
            put("email", email); put("password", password)
        })

    suspend fun loginWithGoogle(idToken: String) =
        authenticate("/v1/auth/google", "google", buildJsonObject { put("idToken", idToken) })

    suspend fun requestPasswordReset(email: String) {
        post("/v1/auth/reset-request", buildJsonObject { put("email", email) })
    }

    suspend fun confirmPasswordReset(token: String, password: String) {
        post("/v1/auth/reset-confirm", buildJsonObject {
            put("token", token); put("password", password)
        })
    }

    suspend fun logout() {
        val refresh = readRefreshToken()
        if (refresh != null) {
            runCatching {
                post("/v1/auth/logout", buildJsonObject { put("refreshToken", refresh) })
            }
        }
        clearSession()
    }

    suspend fun deleteAccount() {
        val token = ensureAccessToken() ?: throw AuthException("Sessão expirada.")
        request("DELETE", "/v1/account", null, token)
        clearSession()
    }

    /** Pushes local progress item by item and merges the server state back. */
    suspend fun syncProgress() {
        val token = ensureAccessToken() ?: return
        val local = progressStore.progress.value
        val now = System.currentTimeMillis()
        val items = buildJsonArray {
            local.lessons.values.forEach { lesson ->
                add(item("lesson:${lesson.lessonId}",
                    json.encodeToJsonElement(LessonProgress.serializer(), lesson),
                    maxOf(lesson.lastStudiedAtMillis, lesson.completedAtMillis)
                        .takeIf { it > 0 } ?: now))
            }
            local.cardRatings.forEach { (cardId, rating) ->
                add(item("card:$cardId",
                    json.encodeToJsonElement(CardRating.serializer(), rating), now))
            }
            add(item("english", json.encodeToJsonElement(
                EnglishProgress.serializer(), local.english), now))
            add(item("simulados", json.encodeToJsonElement(
                kotlinx.serialization.builtins.ListSerializer(SimuladoRecord.serializer()),
                local.simulados), now))
            // Frequency data syncs as its own items, like onboarding's
            // "preferences", but with real edit timestamps so the server's
            // last-write-wins never lets a stale device clobber newer data:
            // a device that never edited the goal pushes updatedAt 0 and
            // adopts the account's goal instead of overwriting it.
            add(item("activityDays", json.encodeToJsonElement(
                kotlinx.serialization.builtins.MapSerializer(
                    serializer<String>(),
                    DayActivity.serializer()), local.activityDays),
                local.activityUpdatedAtMillis))
            add(item("weeklyGoal", buildJsonObject {
                put("days", local.weeklyGoalDays)
            }, local.weeklyGoalUpdatedAtMillis))
            // Routines sync as one item with a real edit stamp; merging is
            // per plan id by updatedAt, so a stale device never clobbers a
            // newer plan and completions (separate items) are never erased.
            add(item("routines", buildJsonObject {
                put("plans", json.encodeToJsonElement(
                    kotlinx.serialization.builtins.ListSerializer(
                        RoutinePlan.serializer()), local.routines))
                put("dayGoals", json.encodeToJsonElement(
                    kotlinx.serialization.builtins.MapSerializer(
                        serializer<String>(),
                        RoutineDayGoal.serializer()), local.routineDayGoals))
            }, local.routinesUpdatedAtMillis))
            if (local.onboardingCompleted) {
                add(item("preferences", buildJsonObject {
                    put("themeMode", local.themeMode.name)
                    put("fontScale", local.fontScale)
                    put("onboardingCompleted", true)
                    put("studyPaths", json.encodeToJsonElement(
                        kotlinx.serialization.builtins.ListSerializer(
                            com.mss.mimesis.data.model.StudyPathChoice.serializer()),
                        local.studyPaths))
                    putJsonArray("skippedLessonIds") {
                        local.skippedLessonIds.forEach { add(JsonPrimitive(it)) }
                    }
                }, now))
            }
        }
        val response = post("/v1/progress/sync",
            buildJsonObject { put("items", items) }, token)
        applyServerItems(response["items"]?.jsonArray ?: JsonArray(emptyList()))
        val current = _state.value
        if (current is AuthState.SignedIn) {
            _state.value = current.copy(lastSyncAtMillis = System.currentTimeMillis())
        }
    }

    private fun item(key: String, value: JsonElement, updatedAt: Long) = buildJsonObject {
        put("key", key); put("value", value); put("updatedAt", updatedAt)
    }

    private suspend fun applyServerItems(items: JsonArray) {
        if (items.isEmpty()) return
        progressStore.applyExternal { local ->
            var next: UserProgress = local
            for (element in items) {
                val obj = element.jsonObject
                val key = obj["key"]?.jsonPrimitive?.content ?: continue
                val value = obj["value"] ?: continue
                val itemUpdatedAt = obj["updatedAt"]?.jsonPrimitive?.longOrNull ?: 0L
                runCatching {
                    when {
                        key.startsWith("lesson:") -> {
                            val lesson = json.decodeFromJsonElement(
                                LessonProgress.serializer(), value)
                            val existing = next.lessons[lesson.lessonId]
                            val merged = if (existing == null) lesson else lesson.copy(
                                manuallyCompleted = lesson.manuallyCompleted || existing.manuallyCompleted,
                                lastStudiedAtMillis = maxOf(
                                    lesson.lastStudiedAtMillis,
                                    existing.lastStudiedAtMillis),
                            )
                            next = next.copy(lessons = next.lessons +
                                (lesson.lessonId to merged))
                        }
                        key.startsWith("card:") -> {
                            val cardId = key.removePrefix("card:")
                            val rating = json.decodeFromJsonElement(
                                CardRating.serializer(), value)
                            if (cardId !in next.cardRatings) {
                                next = next.copy(cardRatings =
                                    next.cardRatings + (cardId to rating))
                            }
                        }
                        key == "preferences" && !next.onboardingCompleted -> {
                            val prefs = value.jsonObject
                            if (prefs["onboardingCompleted"]?.jsonPrimitive
                                    ?.booleanOrNull == true
                            ) {
                                val paths = prefs["studyPaths"]?.let { element ->
                                    json.decodeFromJsonElement(
                                        kotlinx.serialization.builtins.ListSerializer(
                                            com.mss.mimesis.data.model
                                                .StudyPathChoice.serializer()),
                                        element)
                                } ?: emptyList()
                                val skipped = prefs["skippedLessonIds"]
                                    ?.jsonArray
                                    ?.mapNotNull { it.jsonPrimitive.content }
                                    ?: emptyList()
                                next = next.copy(
                                    onboardingCompleted = true,
                                    studyPaths = paths,
                                    skippedLessonIds = skipped,
                                )
                            }
                        }
                        key == "english" && next.english.completedNodeIds.isEmpty() -> {
                            next = next.copy(english = json.decodeFromJsonElement(
                                EnglishProgress.serializer(), value))
                        }
                        key == "activityDays" -> {
                            // Union of both devices' days; per field the
                            // larger count wins, so re-syncing the same
                            // device never double-counts.
                            val remote = json.decodeFromJsonElement(
                                kotlinx.serialization.builtins.MapSerializer(
                                    serializer<String>(),
                                    DayActivity.serializer()),
                                value)
                            val merged = (next.activityDays.keys + remote.keys)
                                .associateWith { day ->
                                    val localDay = next.activityDays[day]
                                        ?: DayActivity()
                                    val remoteDay = remote[day] ?: DayActivity()
                                    DayActivity(
                                        lessonsOpened = maxOf(
                                            localDay.lessonsOpened,
                                            remoteDay.lessonsOpened),
                                        cardsReviewed = maxOf(
                                            localDay.cardsReviewed,
                                            remoteDay.cardsReviewed),
                                        questionsAnswered = maxOf(
                                            localDay.questionsAnswered,
                                            remoteDay.questionsAnswered),
                                        studySeconds = maxOf(
                                            localDay.studySeconds,
                                            remoteDay.studySeconds),
                                        lessonsCompleted = maxOf(
                                            localDay.lessonsCompleted,
                                            remoteDay.lessonsCompleted),
                                    )
                                }
                            if (merged != next.activityDays) {
                                next = next.copy(
                                    activityDays = merged,
                                    // The union is newer than either side;
                                    // stamp it so the next sync publishes it.
                                    activityUpdatedAtMillis =
                                        System.currentTimeMillis(),
                                )
                            }
                        }
                        key == "routines" -> {
                            val obj = value.jsonObject
                            val remotePlans = obj["plans"]?.let { element ->
                                json.decodeFromJsonElement(
                                    kotlinx.serialization.builtins
                                        .ListSerializer(
                                            RoutinePlan.serializer()),
                                    element)
                            } ?: emptyList()
                            val remoteGoals = obj["dayGoals"]
                                ?.let { element ->
                                    json.decodeFromJsonElement(
                                        kotlinx.serialization.builtins
                                            .MapSerializer(
                                                serializer<String>(),
                                                RoutineDayGoal.serializer()),
                                        element)
                                } ?: emptyMap()
                            val mergedPlans = (next.routines + remotePlans)
                                .groupBy { it.id }
                                .values
                                .map { versions ->
                                    versions.maxBy { it.updatedAtMillis }
                                }
                            val mergedGoals = (next.routineDayGoals.keys +
                                remoteGoals.keys).associateWith { day ->
                                val localGoal = next.routineDayGoals[day]
                                val remoteGoal = remoteGoals[day]
                                when {
                                    localGoal == null -> remoteGoal!!
                                    remoteGoal == null -> localGoal
                                    else -> if (
                                        localGoal.plannedLessons >=
                                        remoteGoal.plannedLessons
                                    ) {
                                        localGoal
                                    } else {
                                        remoteGoal
                                    }
                                }
                            }
                            if (mergedPlans != next.routines ||
                                mergedGoals != next.routineDayGoals
                            ) {
                                next = next.copy(
                                    routines = mergedPlans,
                                    routineDayGoals = mergedGoals,
                                    routinesUpdatedAtMillis = maxOf(
                                        next.routinesUpdatedAtMillis,
                                        itemUpdatedAt,
                                    ),
                                )
                            }
                        }
                        key == "weeklyGoal" &&
                            itemUpdatedAt > next.weeklyGoalUpdatedAtMillis -> {
                            val days = value.jsonObject["days"]
                                ?.jsonPrimitive?.intOrNull
                            if (days != null) {
                                next = next.copy(
                                    weeklyGoalDays = days.coerceIn(1, 7),
                                    weeklyGoalUpdatedAtMillis = itemUpdatedAt,
                                )
                            }
                        }
                    }
                }
            }
            next
        }
    }

    private suspend fun authenticate(path: String, provider: String, body: JsonObject) {
        val response = post(path, body)
        val userObj = response["user"]?.jsonObject
            ?: throw AuthException("Resposta inválida do servidor.")
        val user = AuthUser(
            id = userObj["id"]?.jsonPrimitive?.content.orEmpty(),
            email = userObj["email"]?.jsonPrimitive?.content.orEmpty(),
            name = userObj["name"]?.jsonPrimitive?.content.orEmpty(),
            provider = provider,
        )
        accessToken = response["accessToken"]?.jsonPrimitive?.content
        val refresh = response["refreshToken"]?.jsonPrimitive?.content
            ?: throw AuthException("Resposta inválida do servidor.")
        storeRefreshToken(refresh)
        prefs.edit()
            .putString(KEY_USER_ID, user.id)
            .putString(KEY_USER_EMAIL, user.email)
            .putString(KEY_USER_NAME, user.name)
            .putString(KEY_USER_PROVIDER, user.provider)
            .putBoolean(KEY_GUEST, false)
            .apply()
        _state.value = AuthState.SignedIn(user)
        // Guest progress migrates to the account on first sign-in.
        runCatching { syncProgress() }
    }

    private suspend fun ensureAccessToken(): String? {
        accessToken?.let { return it }
        val refresh = readRefreshToken() ?: return null
        val response = runCatching {
            post("/v1/auth/refresh", buildJsonObject { put("refreshToken", refresh) })
        }.getOrElse {
            clearSession()
            return null
        }
        accessToken = response["accessToken"]?.jsonPrimitive?.content
        response["refreshToken"]?.jsonPrimitive?.content?.let { storeRefreshToken(it) }
        return accessToken
    }

    private fun restoreState(): AuthState {
        val id = prefs.getString(KEY_USER_ID, null) ?: return AuthState.Guest
        if (readRefreshToken() == null) return AuthState.Guest
        return AuthState.SignedIn(AuthUser(
            id,
            prefs.getString(KEY_USER_EMAIL, "").orEmpty(),
            prefs.getString(KEY_USER_NAME, "").orEmpty(),
            prefs.getString(KEY_USER_PROVIDER, "email").orEmpty(),
        ))
    }

    private fun clearSession() {
        accessToken = null
        prefs.edit().remove(KEY_REFRESH).remove(KEY_USER_ID)
            .remove(KEY_USER_EMAIL).remove(KEY_USER_NAME).remove(KEY_USER_PROVIDER).apply()
        _state.value = AuthState.Guest
    }

    private suspend fun post(
        path: String, body: JsonObject, token: String? = null,
    ): JsonObject = request("POST", path, body, token)

    private suspend fun request(
        method: String, path: String, body: JsonObject?, token: String?,
    ): JsonObject = withContext(Dispatchers.IO) {
        val builder = Request.Builder()
            .url(BuildConfig.AUTH_BASE_URL + path)
            .header("Accept", "application/json")
        if (token != null) builder.header("Authorization", "Bearer $token")
        val requestBody = body?.toString()
            ?.toRequestBody("application/json; charset=utf-8".toMediaType())
        when (method) {
            "POST" -> builder.post(requestBody!!)
            "DELETE" -> builder.delete()
            else -> builder.get()
        }
        client.newCall(builder.build()).execute().use { response ->
            val text = response.body?.string().orEmpty()
            val parsed = runCatching { json.parseToJsonElement(text).jsonObject }
                .getOrElse { JsonObject(emptyMap()) }
            if (!response.isSuccessful) {
                throw AuthException(friendlyError(
                    parsed["error"]?.jsonPrimitive?.content, response.code))
            }
            parsed
        }
    }

    private fun friendlyError(code: String?, http: Int): String = when (code) {
        "invalid_credentials" -> "E-mail ou senha incorretos."
        "email_in_use" -> "Este e-mail já tem conta. Entre com ele."
        "weak_password" -> "A senha precisa de pelo menos 8 caracteres."
        "invalid_email" -> "Confira o e-mail digitado."
        "rate_limited" -> "Muitas tentativas. Aguarde um pouco e tente de novo."
        "google_not_configured" ->
            "O login com Google ainda está sendo configurado. Use e-mail por enquanto."
        "invalid_reset_token" -> "Código inválido ou expirado."
        else -> "Não foi possível concluir agora (erro $http). Tente de novo."
    }

    // Refresh token encrypted at rest with an Android Keystore AES-GCM key.
    private fun keystoreKey(): SecretKey {
        val keyStore = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
        (keyStore.getEntry(KEY_ALIAS, null) as? KeyStore.SecretKeyEntry)?.let {
            return it.secretKey
        }
        val generator = KeyGenerator.getInstance(
            KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore")
        generator.init(
            KeyGenParameterSpec.Builder(
                KEY_ALIAS,
                KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT,
            )
                .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                .build()
        )
        return generator.generateKey()
    }

    private fun storeRefreshToken(token: String) {
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.ENCRYPT_MODE, keystoreKey())
        val encrypted = cipher.doFinal(token.toByteArray(Charsets.UTF_8))
        prefs.edit()
            .putString(KEY_REFRESH, Base64.encodeToString(encrypted, Base64.NO_WRAP))
            .putString(KEY_REFRESH_IV, Base64.encodeToString(cipher.iv, Base64.NO_WRAP))
            .apply()
    }

    private fun readRefreshToken(): String? {
        val encrypted = prefs.getString(KEY_REFRESH, null) ?: return null
        val iv = prefs.getString(KEY_REFRESH_IV, null) ?: return null
        return runCatching {
            val cipher = Cipher.getInstance("AES/GCM/NoPadding")
            cipher.init(
                Cipher.DECRYPT_MODE, keystoreKey(),
                GCMParameterSpec(128, Base64.decode(iv, Base64.NO_WRAP)),
            )
            String(cipher.doFinal(Base64.decode(encrypted, Base64.NO_WRAP)),
                Charsets.UTF_8)
        }.getOrNull()
    }

    private companion object {
        const val KEY_ALIAS = "mentoria-auth-refresh"
        const val KEY_REFRESH = "refresh_encrypted"
        const val KEY_REFRESH_IV = "refresh_iv"
        const val KEY_USER_ID = "user_id"
        const val KEY_USER_EMAIL = "user_email"
        const val KEY_USER_NAME = "user_name"
        const val KEY_USER_PROVIDER = "user_provider"
        const val KEY_GUEST = "guest_chosen"
    }
}
