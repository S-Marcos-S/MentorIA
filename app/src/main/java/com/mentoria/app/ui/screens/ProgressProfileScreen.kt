package com.mentoria.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.mentoria.app.ui.components.EditorialCard
import com.mentoria.app.ui.components.studyPathById
import com.mentoria.app.data.auth.AuthRepository
import com.mentoria.app.ui.screens.auth.AccountCard
import com.mentoria.app.ui.viewmodel.MainViewModel

/**
 * Profile tab: chosen paths summary, redo onboarding, and the existing
 * settings screen embedded below.
 */
@Composable
fun ProfileScreen(
    viewModel: MainViewModel,
    auth: AuthRepository,
    onOpenAuth: () -> Unit,
    onRedoOnboarding: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val progress by viewModel.progress.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp, top = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Icon(
                imageVector = Icons.Rounded.Person,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
            )
            Text(
                text = "Perfil",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                softWrap = false,
            )
        }
        if (progress.studyPaths.isNotEmpty()) {
            Text(
                text = "Estudando: " + progress.studyPaths
                    .mapNotNull { studyPathById(it.pathId)?.title }
                    .joinToString(", "),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 6.dp),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
        AccountCard(
            auth = auth,
            onOpenAuth = onOpenAuth,
            modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 14.dp),
        )
        EditorialCard(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp, top = 14.dp),
            onClick = onRedoOnboarding,
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "Refazer escolha de trilhas",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Text(
                    text = "Escolher de novo o que quer aprender e o seu nível",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        SettingsScreen(
            viewModel = viewModel,
            onBack = {},
            embedded = true,
        )
    }
}
