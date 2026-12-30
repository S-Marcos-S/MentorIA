package com.mss.mimesis.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.InstallMobile
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Route
import androidx.compose.material.icons.rounded.Smartphone
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Sync
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mss.mimesis.BuildConfig
import com.mss.mimesis.ui.screens.auth.googleSignInErrorMessage
import com.mss.mimesis.R
import com.mss.mimesis.data.auth.AuthRepository
import com.mss.mimesis.data.auth.AuthState
import com.mss.mimesis.data.model.ThemeMode
import com.mss.mimesis.data.update.UpdateUiState
import com.mss.mimesis.ui.components.EditorialCard
import com.mss.mimesis.ui.components.SingleLinePill
import com.mss.mimesis.ui.components.formatByteSize
import com.mss.mimesis.ui.theme.MentorIaThemeDefaults
import com.mss.mimesis.ui.components.studyPathById
import com.mss.mimesis.ui.components.subjectsForChoice
import com.mss.mimesis.ui.viewmodel.MainViewModel
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialException
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import kotlinx.coroutines.launch

private val BrandBlue = Color(0xFF2563EB)
private val AvatarNavy = Color(0xFF1D2A4A)
private val DeleteRed = Color(0xFFFF8A80)

/**
 * Profile tab, following the approved Stitch screen "Mimesis — Perfil"
 * (node 447fbbd667ad48a9805e5e2f9da70b59): account card with avatar, name,
 * provider chip and email; progress-saved card with sync; ESTUDOS /
 * APLICATIVO / CONTA E PRIVACIDADE grouped rows; sign out and delete.
 */
@Composable
fun ProfileScreen(
    viewModel: MainViewModel,
    auth: AuthRepository,
    onOpenAuth: () -> Unit,
    onRedoOnboarding: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val manifest by viewModel.manifest.collectAsState()
    val progress by viewModel.progress.collectAsState()
    val updateState by viewModel.updateState.collectAsState()
    val isSyncingContent by viewModel.isSyncing.collectAsState()
    val offlineIndex by viewModel.offlineIndex.collectAsState()
    val authState by auth.state.collectAsState()
    val extended = MentorIaThemeDefaults.extended
    val scope = rememberCoroutineScope()

    var busy by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }
    var confirmDelete by remember { mutableStateOf(false) }
    var showThemeOptions by remember { mutableStateOf(false) }
    var showAbout by remember { mutableStateOf(false) }
    var showEditProfile by remember { mutableStateOf(false) }
    var showTerms by remember { mutableStateOf(false) }
    var showPrivacy by remember { mutableStateOf(false) }
    var showMyPaths by remember { mutableStateOf(false) }

    val signedIn = authState as? AuthState.SignedIn
    val totalOfflineBytes = offlineIndex.lessons.values.sumOf { it.bytes }
    val themeLabel = when (progress.themeMode) {
        ThemeMode.SYSTEM -> "Sistema"
        ThemeMode.LIGHT -> "Claro"
        ThemeMode.DARK_AMOLED -> "Escuro"
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 116.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item(key = "title") {
            Text(
                text = "Perfil",
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                softWrap = false,
            )
        }

        // Account card: signed-in (avatar, name + provider chip, email) or
        // guest variant conforme Stitch "Mimesis — Perfil (Visitante)".
        item(key = "account") {
            if (signedIn == null) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .background(
                            Brush.linearGradient(
                                listOf(AvatarNavy, extended.cardBackground),
                            ),
                        )
                        .border(1.dp, extended.cardBorder, RoundedCornerShape(20.dp))
                        .padding(20.dp),
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(64.dp)
                                    .clip(CircleShape)
                                    .background(AvatarNavy)
                                    .border(
                                        1.dp,
                                        BrandBlue.copy(alpha = 0.55f),
                                        CircleShape,
                                    ),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Person,
                                    contentDescription = null,
                                    tint = Color(0xFFB8C4FF),
                                    modifier = Modifier.size(32.dp),
                                )
                            }
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(3.dp),
                            ) {
                                Text(
                                    text = "Você está como visitante",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text(
                                    text = "Seu progresso fica só neste aparelho.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                        Button(
                            onClick = onOpenAuth,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF6B89FF),
                                contentColor = Color(0xFF0A1B4D),
                            ),
                        ) {
                            Text(
                                "Entrar ou criar conta",
                                style = MaterialTheme.typography.titleMedium,
                                maxLines = 1,
                                softWrap = false,
                            )
                        }
                        OutlinedButton(
                            onClick = {
                                if (!busy) {
                                    if (BuildConfig.GOOGLE_WEB_CLIENT_ID.isBlank()) {
                                        message = "O login com Google ainda está " +
                                            "sendo configurado. Use e-mail por enquanto."
                                    } else {
                                        busy = true
                                        scope.launch {
                                            runCatching {
                                                val option = GetGoogleIdOption.Builder()
                                                    .setServerClientId(
                                                        BuildConfig.GOOGLE_WEB_CLIENT_ID,
                                                    )
                                                    .setFilterByAuthorizedAccounts(false)
                                                    .build()
                                                val request = GetCredentialRequest.Builder()
                                                    .addCredentialOption(option).build()
                                                val result = CredentialManager
                                                    .create(context)
                                                    .getCredential(context, request)
                                                val credential = result.credential
                                                if (credential is CustomCredential &&
                                                    credential.type ==
                                                    GoogleIdTokenCredential
                                                        .TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
                                                ) {
                                                    val token = GoogleIdTokenCredential
                                                        .createFrom(credential.data).idToken
                                                    auth.loginWithGoogle(token)
                                                } else {
                                                    throw IllegalStateException(
                                                        "Não foi possível entrar com o Google.",
                                                    )
                                                }
                                            }.onFailure {
                                                message = if (it is GetCredentialException) {
                                                    googleSignInErrorMessage(it)
                                                } else {
                                                    it.message
                                                        ?: "Não foi possível entrar com o Google."
                                                }
                                            }
                                            busy = false
                                        }
                                    }
                                }
                            },
                            enabled = !busy,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp),
                            shape = RoundedCornerShape(14.dp),
                        ) {
                            Text(
                                "G",
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp,
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                            Spacer(modifier = Modifier.size(10.dp))
                            Text(
                                "Continuar com Google",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                                maxLines = 1,
                                softWrap = false,
                            )
                        }
                    }
                }
            } else {
            EditorialCard(modifier = Modifier.fillMaxWidth(), cornerRadius = 20.dp) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(CircleShape)
                                .background(AvatarNavy)
                                .border(1.dp, BrandBlue.copy(alpha = 0.55f), CircleShape),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = signedIn.user.name.trim().firstOrNull()
                                    ?.uppercase() ?: "M",
                                fontSize = 26.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                            )
                        }
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(3.dp),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text(
                                text = signedIn.user.name.ifBlank { "Minha conta" },
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onBackground,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f, fill = false),
                            )
                            ProviderChip(
                                label = if (signedIn.user.provider == "google") {
                                    "Google"
                                } else {
                                    "E-mail"
                                },
                            )
                        }
                        Text(
                            text = signedIn.user.email,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
                    }
        }

        // Progress saved card with sync action.
        item(key = "sync") {
            EditorialCard(modifier = Modifier.fillMaxWidth(), cornerRadius = 20.dp) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(extended.subtleSurface),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = if (signedIn != null) {
                                Icons.Rounded.CloudDone
                            } else {
                                Icons.Rounded.Smartphone
                            },
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(26.dp),
                        )
                    }
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(3.dp),
                    ) {
                        Text(
                            text = if (signedIn != null) {
                                "Progresso salvo"
                            } else {
                                "Progresso neste aparelho"
                            },
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            maxLines = 2,
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            if (signedIn != null) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(extended.tealAccent),
                                )
                            }
                            Text(
                                text = when {
                                    signedIn == null ->
                                        "Será mantido ao criar a conta"
                                    signedIn.lastSyncAtMillis > 0 -> "Atualizado agora"
                                    else -> "Sincroniza ao abrir o app"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2,
                            )
                        }
                    }
                    if (signedIn == null) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.onSurfaceVariant),
                        )
                    }
                    if (signedIn != null) {
                        SingleLinePill(
                            label = if (busy) "Sincronizando" else "Sincronizar agora",
                            selected = false,
                            paddingValues = PaddingValues(
                                horizontal = 10.dp,
                                vertical = 8.dp,
                            ),
                            onClick = {
                                if (!busy) {
                                    busy = true
                                    scope.launch {
                                        runCatching { auth.syncProgress() }
                                            .onSuccess { message = "Progresso sincronizado." }
                                            .onFailure {
                                                message = it.message ?: "Falha ao sincronizar."
                                            }
                                        busy = false
                                    }
                                }
                            },
                        )
                    }
                }
            }
            message?.let {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 4.dp),
                )
            }
        }

        // ESTUDOS
        item(key = "studies") {
            SectionLabel("ESTUDOS")
            Spacer(modifier = Modifier.height(8.dp))
            EditorialCard(modifier = Modifier.fillMaxWidth(), cornerRadius = 20.dp) {
                Column {
                    ProfileRow(
                        icon = Icons.Rounded.Tune,
                        label = "Personalizar trilhas",
                        onClick = onRedoOnboarding,
                    )
                    if (signedIn == null) {
                        RowDivider()
                        ProfileRow(
                            icon = Icons.Rounded.Route,
                            label = "Minhas trilhas",
                            onClick = { showMyPaths = true },
                        )
                    }
                }
            }
        }

        // APLICATIVO
        item(key = "app") {
            SectionLabel("APLICATIVO")
            Spacer(modifier = Modifier.height(8.dp))
            EditorialCard(modifier = Modifier.fillMaxWidth(), cornerRadius = 20.dp) {
                Column {
                    ProfileRow(
                        icon = Icons.Rounded.Palette,
                        label = "Tema",
                        trailingText = themeLabel,
                        onClick = { showThemeOptions = !showThemeOptions },
                    )
                    AnimatedVisibility(visible = showThemeOptions) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 18.dp, end = 18.dp, bottom = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            SingleLinePill(
                                label = "Sistema",
                                selected = progress.themeMode == ThemeMode.SYSTEM,
                                onClick = { viewModel.setThemeMode(ThemeMode.SYSTEM) },
                                modifier = Modifier.weight(1f),
                            )
                            SingleLinePill(
                                label = "Claro",
                                selected = progress.themeMode == ThemeMode.LIGHT,
                                onClick = { viewModel.setThemeMode(ThemeMode.LIGHT) },
                                modifier = Modifier.weight(1f),
                            )
                            SingleLinePill(
                                label = "Escuro",
                                selected = progress.themeMode == ThemeMode.DARK_AMOLED,
                                onClick = { viewModel.setThemeMode(ThemeMode.DARK_AMOLED) },
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }
                    RowDivider()
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Science,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(24.dp),
                        )
                        Text(
                            text = "Atualizações beta",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f),
                        )
                        Switch(
                            checked = progress.receiveBetaUpdates,
                            onCheckedChange = { viewModel.setReceiveBetaUpdates(it) },
                            colors = SwitchDefaults.colors(
                                checkedTrackColor = MaterialTheme.colorScheme.primary,
                                checkedThumbColor = MaterialTheme.colorScheme.onPrimary,
                            ),
                        )
                    }
                    RowDivider()
                    ProfileRow(
                        icon = Icons.Rounded.Info,
                        label = "Sobre o Mimesis",
                        trailingText = "v${BuildConfig.VERSION_NAME}",
                        showChevron = signedIn == null,
                        onClick = { showAbout = !showAbout },
                    )
                    AnimatedVisibility(visible = showAbout) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 18.dp, end = 18.dp, bottom = 16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Text(
                                text = "Aprender imitando quem já sabe — aulas, " +
                                    "prática e revisão no seu ritmo.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "Catálogo de aulas",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onBackground,
                                        maxLines = 1,
                                        softWrap = false,
                                    )
                                    Text(
                                        text = "${offlineIndex.lessons.size} aulas offline · " +
                                            formatByteSize(totalOfflineBytes),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                }
                                SingleLinePill(
                                    label = if (isSyncingContent) "Sincronizando" else "Sincronizar",
                                    selected = false,
                                    icon = Icons.Rounded.Sync,
                                    onClick = { viewModel.syncNow() },
                                )
                            }
                            SingleLinePill(
                                label = if (updateState is UpdateUiState.Checking) {
                                    "Buscando..."
                                } else {
                                    "Verificar atualizações"
                                },
                                selected = false,
                                icon = Icons.Rounded.Refresh,
                                onClick = { viewModel.checkForAppUpdates() },
                            )
                            UpdateStatus(
                                state = updateState,
                                onDownload = { viewModel.downloadUpdate(it, context) },
                                onInstall = { viewModel.installDownloadedApk(context, it) },
                            )
                        }
                    }
                }
            }
        }

        // CONTA E PRIVACIDADE
        item(key = "account-privacy") {
            SectionLabel(if (signedIn != null) "CONTA E PRIVACIDADE" else "PRIVACIDADE")
            Spacer(modifier = Modifier.height(8.dp))
            EditorialCard(modifier = Modifier.fillMaxWidth(), cornerRadius = 20.dp) {
                Column {
                    if (signedIn != null) {
                        ProfileRow(
                            icon = Icons.Rounded.Edit,
                            label = "Editar perfil",
                            onClick = {
                                if (signedIn != null) showEditProfile = true else onOpenAuth()
                            },
                        )
                        RowDivider()
                        ProfileRow(
                            icon = Icons.Rounded.Lock,
                            label = "Alterar senha",
                            onClick = {
                                if (signedIn != null) {
                                    busy = true
                                    scope.launch {
                                        runCatching {
                                            auth.requestPasswordReset(signedIn.user.email)
                                        }.onSuccess {
                                            message = "Enviamos as instruções de " +
                                                "redefinição para o seu e-mail."
                                        }.onFailure {
                                            message = it.message
                                                ?: "Não foi possível enviar agora."
                                        }
                                        busy = false
                                    }
                                } else {
                                    onOpenAuth()
                                }
                            },
                        )
                        RowDivider()
                    }
                    ProfileRow(
                        icon = Icons.Rounded.Description,
                        label = "Termos de Uso",
                        onClick = { showTerms = true },
                    )
                    RowDivider()
                    ProfileRow(
                        icon = Icons.Rounded.Shield,
                        label = "Política de Privacidade",
                        onClick = { showPrivacy = true },
                    )
                }
            }
        }

        if (signedIn != null) {
            item(key = "sign-out") {
                EditorialCard(
                    modifier = Modifier.fillMaxWidth(),
                    cornerRadius = 20.dp,
                    onClick = {
                        if (!busy) {
                            busy = true
                            scope.launch { auth.logout(); busy = false }
                        }
                    },
                ) {
                    Text(
                        text = "Sair da conta",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        softWrap = false,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 18.dp),
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                TextButton(
                    onClick = { confirmDelete = true },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = "Excluir conta",
                        style = MaterialTheme.typography.titleSmall,
                        color = DeleteRed,
                        maxLines = 1,
                        softWrap = false,
                    )
                }
            }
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
                }) { Text("Excluir", color = DeleteRed) }
            },
            dismissButton = {
                TextButton(onClick = { confirmDelete = false }) { Text("Cancelar") }
            },
        )
    }

    if (showEditProfile && signedIn != null) {
        var name by remember(signedIn.user.name) { mutableStateOf(signedIn.user.name) }
        AlertDialog(
            onDismissRequest = { showEditProfile = false },
            title = { Text("Editar perfil") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Nome") },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Text(
                        text = signedIn.user.email,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        auth.updateDisplayName(name.trim())
                        showEditProfile = false
                        message = "Perfil atualizado."
                    },
                    enabled = name.isNotBlank(),
                ) { Text("Salvar") }
            },
            dismissButton = {
                TextButton(onClick = { showEditProfile = false }) { Text("Cancelar") }
            },
        )
    }

    if (showMyPaths) {
        val titles = progress.studyPaths.flatMap { choice ->
            if (choice.pathId == "materias" && choice.selectedSubjectIds.isNotEmpty()) {
                val chosen = subjectsForChoice(manifest, choice).map { it.name }
                chosen.ifEmpty { listOfNotNull(studyPathById(choice.pathId)?.title) }
            } else {
                listOfNotNull(studyPathById(choice.pathId)?.title)
            }
        }
        AlertDialog(
            onDismissRequest = { showMyPaths = false },
            title = { Text("Minhas trilhas") },
            text = {
                Text(
                    if (titles.isEmpty()) {
                        "Você ainda não escolheu trilhas."
                    } else {
                        titles.joinToString("\n") { "• $it" }
                    },
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    showMyPaths = false
                    onRedoOnboarding()
                }) { Text("Personalizar") }
            },
            dismissButton = {
                TextButton(onClick = { showMyPaths = false }) { Text("Fechar") }
            },
        )
    }

    if (showTerms) {
        InfoDialog(
            title = "Termos de Uso",
            body = "O Mimesis é um aplicativo de estudos. O conteúdo é para " +
                "aprendizado pessoal; vídeos de terceiros são exibidos pelo " +
                "player oficial do YouTube. Você pode usar como visitante ou " +
                "com conta, e excluir a conta a qualquer momento no Perfil.",
            onDismiss = { showTerms = false },
        )
    }

    if (showPrivacy) {
        InfoDialog(
            title = "Política de Privacidade",
            body = "Coletamos o mínimo: nome, e-mail e progresso de estudo, " +
                "apenas para sincronizar entre aparelhos. Sem rastreamento " +
                "publicitário. A exclusão da conta apaga usuário, sessões e " +
                "progresso do servidor, no app e pela página web de exclusão.",
            onDismiss = { showPrivacy = false },
        )
    }
}

@Composable
private fun ProviderChip(label: String) {
    val extended = MentorIaThemeDefaults.extended
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(extended.subtleSurface)
            .border(1.dp, extended.cardBorder, RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 3.dp),
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            softWrap = false,
        )
    }
}

@Composable
private fun SectionLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        letterSpacing = 1.sp,
        maxLines = 1,
        softWrap = false,
        modifier = Modifier.padding(horizontal = 4.dp),
    )
}

@Composable
private fun RowDivider() {
    HorizontalDivider(
        thickness = 1.dp,
        color = MentorIaThemeDefaults.extended.cardBorder,
        modifier = Modifier.padding(horizontal = 18.dp),
    )
}

@Composable
private fun ProfileRow(
    icon: ImageVector,
    label: String,
    trailingText: String? = null,
    showChevron: Boolean = true,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 18.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(24.dp),
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onBackground,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f),
        )
        trailingText?.let {
            Text(
                text = it,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                softWrap = false,
            )
        }
        if (showChevron) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(22.dp),
            )
        }
    }
}

@Composable
private fun UpdateStatus(
    state: UpdateUiState,
    onDownload: (com.mss.mimesis.data.update.UpdateInfo) -> Unit,
    onInstall: (java.io.File) -> Unit,
) {
    val extended = MentorIaThemeDefaults.extended
    when (state) {
        is UpdateUiState.Checking -> Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            CircularProgressIndicator(
                modifier = Modifier.size(16.dp),
                strokeWidth = 2.dp,
                color = MaterialTheme.colorScheme.primary,
            )
            Text(
                text = "Verificando novas versões...",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        is UpdateUiState.UpToDate -> Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Icon(
                imageVector = Icons.Rounded.CheckCircle,
                contentDescription = null,
                tint = extended.success,
                modifier = Modifier.size(18.dp),
            )
            Text(
                text = "Aplicativo atualizado.",
                style = MaterialTheme.typography.bodySmall,
                color = extended.success,
            )
        }
        is UpdateUiState.Available -> Column(
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                text = if (state.info.isBeta) {
                    "Nova versão beta · v${state.info.versionName}"
                } else {
                    "Nova versão · v${state.info.versionName}"
                },
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary,
                maxLines = 1,
                softWrap = false,
            )
            Text(
                text = state.info.changelog,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            SingleLinePill(
                label = "Baixar atualização (${formatByteSize(state.info.apkSizeBytes)})",
                selected = true,
                icon = Icons.Rounded.Download,
                onClick = { onDownload(state.info) },
            )
        }
        is UpdateUiState.Downloading -> Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = "Baixando v${state.info.versionName} " +
                    "(${(state.progress * 100).toInt()}%)",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
                maxLines = 1,
                softWrap = false,
            )
            LinearProgressIndicator(
                progress = { state.progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(5.dp)
                    .clip(CircleShape),
                color = MaterialTheme.colorScheme.primary,
                trackColor = extended.cardBorder,
                strokeCap = StrokeCap.Round,
            )
        }
        is UpdateUiState.ReadyToInstall -> Column(
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                text = "v${state.info.versionName} pronta para instalar.",
                style = MaterialTheme.typography.labelMedium,
                color = extended.success,
            )
            SingleLinePill(
                label = "Instalar agora",
                selected = true,
                icon = Icons.Rounded.InstallMobile,
                onClick = { onInstall(state.apkFile) },
            )
        }
        is UpdateUiState.Error -> Text(
            text = state.message,
            style = MaterialTheme.typography.bodySmall,
            color = extended.danger,
        )
        UpdateUiState.Idle -> Unit
    }
}

@Composable
private fun InfoDialog(title: String, body: String, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = { Text(body) },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Fechar") }
        },
    )
}
