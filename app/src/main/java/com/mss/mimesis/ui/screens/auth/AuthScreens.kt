package com.mss.mimesis.ui.screens.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialException
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.mss.mimesis.BuildConfig
import com.mss.mimesis.R
import com.mss.mimesis.data.auth.AuthRepository
import com.mss.mimesis.data.auth.AuthState
import kotlinx.coroutines.launch


/** Friendly Google sign-in error with the Credential Manager error type,
 * so configuration problems (signing SHA-1/package mismatch shows as
 * TYPE_NO_CREDENTIAL) are diagnosable from the screen. */
internal fun googleSignInErrorMessage(e: GetCredentialException): String =
    when (e.type) {
        "android.credentials.GetCredentialException.TYPE_NO_CREDENTIAL" ->
            "Nenhuma conta Google disponível para este app neste aparelho. " +
                "Confira se há uma conta Google no celular e tente de novo. " +
                "(código: ${e.type})"
        "android.credentials.GetCredentialException.TYPE_USER_CANCELED" ->
            "Login com Google cancelado."
        else ->
            "Não foi possível entrar com o Google. (código: ${e.type})"
    }

private enum class AuthStep { ENTRY, LOGIN, REGISTER, RESET, RESET_CODE }

private val BrandBlue = Color(0xFF2563EB)

/** Entry, email login, registration and password reset, following the
 * approved Stitch layout: black background, Origami M brand, white Google
 * button, blue email button and outlined guest button. */
@Composable
fun AuthScreen(
    auth: AuthRepository,
    onDone: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var step by remember { mutableStateOf(AuthStep.ENTRY) }
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var code by remember { mutableStateOf("") }
    var busy by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    var notice by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    fun run(block: suspend () -> Unit) {
        busy = true; error = null
        scope.launch {
            runCatching { block() }
                .onFailure { error = it.message ?: "Algo deu errado. Tente de novo." }
            busy = false
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(Modifier.height(72.dp))
        // Official Origami M brand, same vectors as the launcher icon.
        Box(
            modifier = Modifier
                .size(112.dp)
                .clip(RoundedCornerShape(26.dp)),
        ) {
            Image(
                painter = painterResource(R.drawable.ic_launcher_background),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
            )
            Image(
                painter = painterResource(R.drawable.ic_launcher_foreground),
                contentDescription = "Mimesis",
                modifier = Modifier.fillMaxSize(),
            )
        }
        Spacer(Modifier.height(28.dp))
        Text("Mimesis", color = Color.White, fontSize = 38.sp,
            fontWeight = FontWeight.Bold, maxLines = 1, softWrap = false)
        Text("Estude no seu ritmo", color = Color(0xFFB8C0CC), fontSize = 17.sp)
        Spacer(Modifier.height(56.dp))

        when (step) {
            AuthStep.ENTRY -> {
                Button(
                    onClick = {
                        if (BuildConfig.GOOGLE_WEB_CLIENT_ID.isBlank()) {
                            error = "O login com Google ainda está sendo " +
                                "configurado. Use e-mail por enquanto."
                        } else {
                            run {
                                val option = GetGoogleIdOption.Builder()
                                    .setServerClientId(BuildConfig.GOOGLE_WEB_CLIENT_ID)
                                    .setFilterByAuthorizedAccounts(false)
                                    .build()
                                val request = GetCredentialRequest.Builder()
                                    .addCredentialOption(option).build()
                                val result = try {
                                    CredentialManager.create(context)
                                        .getCredential(context, request)
                                } catch (e: GetCredentialException) {
                                    throw IllegalStateException(
                                        googleSignInErrorMessage(e),
                                    )
                                }
                                val credential = result.credential
                                if (credential is CustomCredential &&
                                    credential.type ==
                                    GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
                                ) {
                                    val token = GoogleIdTokenCredential
                                        .createFrom(credential.data).idToken
                                    auth.loginWithGoogle(token)
                                    onDone()
                                } else {
                                    error = "Não foi possível entrar com o Google."
                                }
                            }
                        }
                    },
                    enabled = !busy,
                    modifier = Modifier.fillMaxWidth().height(58.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White, contentColor = Color.Black),
                ) {
                    Text("Continuar com Google", fontSize = 17.sp, maxLines = 1,
                        softWrap = false)
                }
                Spacer(Modifier.height(14.dp))
                Button(
                    onClick = { step = AuthStep.LOGIN },
                    modifier = Modifier.fillMaxWidth().height(58.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BrandBlue),
                ) {
                    Text("Entrar com e-mail", fontSize = 17.sp, maxLines = 1,
                        softWrap = false)
                }
                Spacer(Modifier.height(14.dp))
                OutlinedButton(
                    onClick = { auth.chooseGuest(); onDone() },
                    modifier = Modifier.fillMaxWidth().height(58.dp),
                    shape = RoundedCornerShape(16.dp),
                ) {
                    Text("Continuar como visitante", color = Color.White,
                        fontSize = 17.sp, maxLines = 1, softWrap = false)
                }
                Spacer(Modifier.height(26.dp))
                TextButton(onClick = { step = AuthStep.REGISTER }) {
                    Text("Ainda não tem conta? Criar conta",
                        color = Color(0xFF9DB8FF), fontSize = 16.sp)
                }
            }
            AuthStep.LOGIN, AuthStep.REGISTER -> {
                if (step == AuthStep.REGISTER) {
                    AuthField(name, { name = it }, "Nome")
                    Spacer(Modifier.height(12.dp))
                }
                AuthField(email, { email = it }, "E-mail", KeyboardType.Email)
                Spacer(Modifier.height(12.dp))
                AuthField(password, { password = it }, "Senha",
                    KeyboardType.Password, passwordField = true)
                if (step == AuthStep.REGISTER) {
                    Spacer(Modifier.height(10.dp))
                    Text(
                        "Seu progresso de visitante será mantido e sincronizado.",
                        color = Color(0xFFB8C0CC), fontSize = 14.sp,
                        textAlign = TextAlign.Center,
                    )
                }
                Spacer(Modifier.height(20.dp))
                Button(
                    onClick = {
                        run {
                            if (step == AuthStep.REGISTER) {
                                auth.register(name.trim(), email.trim(), password)
                            } else {
                                auth.login(email.trim(), password)
                            }
                            onDone()
                        }
                    },
                    enabled = !busy,
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BrandBlue),
                ) {
                    Text(if (step == AuthStep.REGISTER) "Criar conta" else "Entrar",
                        fontSize = 17.sp, maxLines = 1, softWrap = false)
                }
                if (step == AuthStep.LOGIN) {
                    TextButton(onClick = { step = AuthStep.RESET }) {
                        Text("Esqueci minha senha", color = Color(0xFF9DB8FF))
                    }
                }
                TextButton(onClick = { step = AuthStep.ENTRY }) {
                    Text("Voltar", color = Color(0xFFB8C0CC))
                }
            }
            AuthStep.RESET -> {
                Text("Recuperar senha", color = Color.White, fontSize = 22.sp,
                    fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(16.dp))
                AuthField(email, { email = it }, "E-mail", KeyboardType.Email)
                Spacer(Modifier.height(20.dp))
                Button(
                    onClick = {
                        run {
                            auth.requestPasswordReset(email.trim())
                            notice = "Se o e-mail tiver conta, o código foi enviado."
                            step = AuthStep.RESET_CODE
                        }
                    },
                    enabled = !busy,
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BrandBlue),
                ) { Text("Enviar código", fontSize = 17.sp) }
                TextButton(onClick = { step = AuthStep.LOGIN }) {
                    Text("Voltar", color = Color(0xFFB8C0CC))
                }
            }
            AuthStep.RESET_CODE -> {
                Text("Nova senha", color = Color.White, fontSize = 22.sp,
                    fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(16.dp))
                AuthField(code, { code = it }, "Código recebido")
                Spacer(Modifier.height(12.dp))
                AuthField(password, { password = it }, "Nova senha",
                    KeyboardType.Password, passwordField = true)
                Spacer(Modifier.height(20.dp))
                Button(
                    onClick = {
                        run {
                            auth.confirmPasswordReset(code.trim(), password)
                            notice = "Senha alterada. Entre com a nova senha."
                            step = AuthStep.LOGIN
                        }
                    },
                    enabled = !busy,
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BrandBlue),
                ) { Text("Salvar nova senha", fontSize = 17.sp) }
            }
        }

        if (busy) {
            Spacer(Modifier.height(20.dp))
            CircularProgressIndicator(color = BrandBlue)
        }
        error?.let {
            Spacer(Modifier.height(16.dp))
            Text(it, color = Color(0xFFFF8A80), textAlign = TextAlign.Center)
        }
        notice?.let {
            Spacer(Modifier.height(16.dp))
            Text(it, color = Color(0xFF9DB8FF), textAlign = TextAlign.Center)
        }
        Spacer(Modifier.height(40.dp))
        Text(
            "Ao continuar, você aceita os Termos de Uso e a Política de Privacidade.",
            color = Color(0xFF8A94A6), fontSize = 13.sp,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(32.dp))
    }
}

@Composable
private fun AuthField(
    value: String,
    onChange: (String) -> Unit,
    label: String,
    keyboardType: KeyboardType = KeyboardType.Text,
    passwordField: Boolean = false,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        label = { Text(label) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        visualTransformation = if (passwordField) {
            PasswordVisualTransformation()
        } else {
            androidx.compose.ui.text.input.VisualTransformation.None
        },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
    )
}

/** Account area shown in the Profile tab. */
@Composable
fun AccountCard(
    auth: AuthRepository,
    onOpenAuth: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val state by auth.state.collectAsState()
    var busy by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }
    var confirmDelete by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(20.dp))
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        when (val current = state) {
            AuthState.Guest -> {
                Text("Conta", style = MaterialTheme.typography.titleMedium)
                Text(
                    "Você está como visitante. Crie uma conta para sincronizar " +
                        "seu progresso entre aparelhos.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Button(
                    onClick = onOpenAuth,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = BrandBlue),
                ) { Text("Entrar ou criar conta", maxLines = 1, softWrap = false) }
            }
            is AuthState.SignedIn -> {
                Text(
                    current.user.name.ifBlank { "Minha conta" },
                    style = MaterialTheme.typography.titleMedium,
                )
                Text(
                    current.user.email,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    if (current.lastSyncAtMillis > 0) {
                        "Progresso sincronizado"
                    } else {
                        "Progresso sincroniza ao entrar e ao abrir o app"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Button(
                    onClick = {
                        busy = true
                        scope.launch {
                            runCatching { auth.syncProgress() }
                                .onSuccess { message = "Progresso sincronizado." }
                                .onFailure {
                                    message = it.message ?: "Falha ao sincronizar."
                                }
                            busy = false
                        }
                    },
                    enabled = !busy,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = BrandBlue),
                ) { Text("Sincronizar agora", maxLines = 1, softWrap = false) }
                OutlinedButton(
                    onClick = {
                        busy = true
                        scope.launch { auth.logout(); busy = false }
                    },
                    enabled = !busy,
                    modifier = Modifier.fillMaxWidth(),
                ) { Text("Sair da conta", maxLines = 1, softWrap = false) }
                TextButton(onClick = { confirmDelete = true }) {
                    Text("Excluir conta", color = Color(0xFFFF8A80))
                }
            }
        }
        message?.let {
            Text(it, style = MaterialTheme.typography.bodySmall)
        }
    }

    if (confirmDelete) {
        AlertDialog(
            onDismissRequest = { confirmDelete = false },
            title = { Text("Excluir conta?") },
            text = {
                Text(
                    "Sua conta, sessões e progresso sincronizado serão apagados " +
                        "do servidor. O progresso deste aparelho continua."
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    confirmDelete = false
                    busy = true
                    scope.launch {
                        runCatching { auth.deleteAccount() }
                            .onSuccess { message = "Conta excluída." }
                            .onFailure {
                                message = it.message ?: "Falha ao excluir."
                            }
                        busy = false
                    }
                }) { Text("Excluir", color = Color(0xFFFF8A80)) }
            },
            dismissButton = {
                TextButton(onClick = { confirmDelete = false }) {
                    Text("Cancelar")
                }
            },
        )
    }
}
