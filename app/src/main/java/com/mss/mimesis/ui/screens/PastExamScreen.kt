package com.mss.mimesis.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.mss.mimesis.data.model.ExamDay
import com.mss.mimesis.data.model.ExamEdition
import com.mss.mimesis.data.model.ExamEssay
import com.mss.mimesis.data.model.ExamIndex
import com.mss.mimesis.data.model.ExamQuestion
import com.mss.mimesis.data.model.SimuladoRecord
import com.mss.mimesis.data.model.SubjectScore
import com.mss.mimesis.ui.components.EditorialCard
import com.mss.mimesis.ui.theme.MentorIaThemeDefaults
import com.mss.mimesis.ui.viewmodel.MainViewModel
import com.mss.mimesis.ui.components.MathText
import kotlinx.coroutines.delay
import java.util.UUID

/**
 * Official past ENEM exams: pick the edition and the day (1st day
 * Linguagens/Humanas/Redação, 2nd day Natureza/Matemática), then answer the
 * real booklet questions in order with the official answer key.
 */
@Composable
fun PastExamFlow(viewModel: MainViewModel, onExit: () -> Unit) {
    var index by remember { mutableStateOf<ExamIndex?>(null) }
    var loadFailed by remember { mutableStateOf(false) }
    var chosen by remember { mutableStateOf<Pair<ExamEdition, ExamDay>?>(null) }
    var language by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        index = viewModel.loadExamIndex()
        loadFailed = index == null || index!!.exams.isEmpty()
    }

    val current = chosen
    when {
        current == null -> {
            Column(modifier = Modifier.fillMaxSize()) {
                ExamHeader("Provas anteriores", "Questões oficiais do INEP", onExit)
                when {
                    loadFailed -> Box(
                        modifier = Modifier.fillMaxSize().padding(24.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            "Não foi possível carregar as provas. Verifique a conexão.",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    index == null -> Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center,
                    ) {
                        CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                    }
                    else -> LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(
                            start = 20.dp, end = 20.dp, top = 8.dp,
                            bottom = GlassBarBottomPadding,
                        ),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        items(index!!.exams, key = { it.year }) { edition ->
                            Text(
                                edition.label,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                            edition.days.forEach { day ->
                                ExamChoiceCard(
                                    title = day.label,
                                    subtitle = "${day.areas} · ${day.questionCount} questões · " +
                                        "${day.suggestedMinutes / 60}h" +
                                        if (day.suggestedMinutes % 60 > 0) {
                                            "${day.suggestedMinutes % 60}min"
                                        } else {
                                            ""
                                        },
                                    onClick = { chosen = edition to day },
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                            }
                        }
                        item(key = "source") {
                            Text(
                                "Fonte: ${index!!.source}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }
        }
        current.second.day == 1 && language == null -> {
            Column(modifier = Modifier.fillMaxSize()) {
                ExamHeader(
                    "${current.first.label} · ${current.second.label}",
                    "Língua estrangeira",
                    onExit = { chosen = null },
                )
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(
                        start = 20.dp, end = 20.dp, top = 8.dp,
                        bottom = GlassBarBottomPadding,
                    ),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    item(key = "ingles") {
                        ExamChoiceCard("Inglês", "Questões 1 a 5 em inglês") {
                            language = "ingles"
                        }
                    }
                    item(key = "espanhol") {
                        ExamChoiceCard("Espanhol", "Questões 1 a 5 em espanhol") {
                            language = "espanhol"
                        }
                    }
                }
            }
        }
        else -> PastExamSession(
            viewModel = viewModel,
            edition = current.first,
            day = current.second,
            language = language,
            onExit = onExit,
        )
    }
}

@Composable
private fun ExamHeader(title: String, subtitle: String, onExit: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(start = 8.dp, end = 20.dp, top = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(onClick = onExit) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                contentDescription = "Voltar",
                tint = MaterialTheme.colorScheme.onBackground,
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            if (subtitle.isNotBlank()) {
                Text(
                    subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Composable
private fun ExamChoiceCard(title: String, subtitle: String, onClick: () -> Unit) {
    EditorialCard(modifier = Modifier.fillMaxWidth(), onClick = onClick) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Icon(
                imageVector = Icons.Rounded.Quiz,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(22.dp),
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Text(
                    subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Icon(
                imageVector = Icons.Rounded.PlayArrow,
                contentDescription = "Começar",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(22.dp),
            )
        }
    }
}

@Composable
private fun PastExamSession(
    viewModel: MainViewModel,
    edition: ExamEdition,
    day: ExamDay,
    language: String?,
    onExit: () -> Unit,
) {
    var questions by remember { mutableStateOf<List<ExamQuestion>?>(null) }
    var essay by remember { mutableStateOf<ExamEssay?>(null) }
    var showEssay by remember { mutableStateOf(false) }
    var index by remember { mutableIntStateOf(0) }
    val answers = remember { mutableStateMapOf<Int, Int>() }
    var finished by remember { mutableStateOf(false) }
    var recorded by remember { mutableStateOf(false) }
    var elapsedSeconds by remember { mutableLongStateOf(0L) }

    LaunchedEffect(day.file, language) {
        val all = viewModel.loadExamQuestions(day.file)
        questions = all.filter { it.language == null || it.language == language }
            .sortedBy { it.number }
        day.essayFile?.let { essay = viewModel.loadExamEssay(it) }
    }
    LaunchedEffect(questions, finished) {
        while (questions != null && !finished) {
            delay(1000)
            elapsedSeconds++
        }
    }

    val loaded = questions
    val title = "${edition.label} · ${day.label}"
    when {
        loaded == null -> Column(modifier = Modifier.fillMaxSize()) {
            ExamHeader(title, "Carregando a prova…", onExit)
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            }
        }
        loaded.isEmpty() -> Column(modifier = Modifier.fillMaxSize()) {
            ExamHeader(title, "", onExit)
            Box(modifier = Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
                Text(
                    "Não foi possível carregar esta prova. Verifique a conexão.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        showEssay && essay != null -> Column(modifier = Modifier.fillMaxSize()) {
            ExamHeader("Redação", essay!!.theme, onExit = { showEssay = false })
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(start = 20.dp, end = 20.dp, bottom = GlassBarBottomPadding),
            ) {
                MathText(
                    essay!!.prompt,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    "A redação não tem correção automática: escreva no papel, como no dia da prova.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        finished -> {
            val scored = loaded.filter { !it.annulled }
            val correct = scored.count { q ->
                answers[q.number] == q.answerIndex
            }
            val areaScores = scored.groupBy { it.area }.map { (area, qs) ->
                SubjectScore(
                    subjectId = area,
                    subjectName = area,
                    total = qs.size,
                    correct = qs.count { answers[it.number] == it.answerIndex },
                )
            }.sortedBy { if (it.total > 0) it.correct.toFloat() / it.total else 0f }
            LaunchedEffect(Unit) {
                if (!recorded) {
                    recorded = true
                    viewModel.recordSimulado(
                        SimuladoRecord(
                            id = UUID.randomUUID().toString(),
                            pathId = "enem",
                            pathTitle = "ENEM",
                            takenAtMillis = System.currentTimeMillis(),
                            totalQuestions = scored.size,
                            correctCount = correct,
                            durationSeconds = elapsedSeconds.toInt(),
                            subjectScores = areaScores,
                            difficulty = "Prova anterior ${edition.year} · ${day.label}",
                        ),
                    )
                }
            }
            Column(modifier = Modifier.fillMaxSize()) {
                ExamHeader("Resultado", title, onExit)
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(
                        start = 20.dp, end = 20.dp, top = 8.dp,
                        bottom = GlassBarBottomPadding,
                    ),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    item(key = "score") {
                        EditorialCard(modifier = Modifier.fillMaxWidth()) {
                            Column(
                                modifier = Modifier.fillMaxWidth().padding(22.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                            ) {
                                Text(
                                    "${if (scored.isNotEmpty()) correct * 100 / scored.size else 0}%",
                                    style = MaterialTheme.typography.displayMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                )
                                Text(
                                    "$correct de ${scored.size} questões · " +
                                        formatExamDuration(elapsedSeconds),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                                val annulled = loaded.filter { it.annulled }
                                if (annulled.isNotEmpty()) {
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        "Questão ${annulled.joinToString { it.number.toString() }} " +
                                            "anulada pelo INEP: não contou contra você.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                            }
                        }
                    }
                    item(key = "areas") {
                        Text(
                            "Acertos por área",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                    }
                    items(areaScores, key = { it.subjectId }) { score ->
                        EditorialCard(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Text(
                                    score.subjectName,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    modifier = Modifier.weight(1f),
                                )
                                Text(
                                    "${score.correct}/${score.total}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                )
                            }
                        }
                    }
                    if (essay != null) {
                        item(key = "essay") {
                            OutlinedButton(
                                onClick = { showEssay = true },
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Text("Ver proposta de redação", maxLines = 1, softWrap = false)
                            }
                        }
                    }
                    item(key = "back") {
                        Button(onClick = onExit, modifier = Modifier.fillMaxWidth()) {
                            Text("Voltar")
                        }
                    }
                }
            }
        }
        else -> {
            val current = loaded[index]
            Column(modifier = Modifier.fillMaxSize()) {
                ExamHeader(title, "Questão ${current.number} de ${loaded.size}", onExit)
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 20.dp, end = 20.dp, bottom = GlassBarBottomPadding),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            current.area,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f),
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Timer,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp),
                            )
                            Text(
                                formatExamDuration(elapsedSeconds),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                                maxLines = 1,
                                softWrap = false,
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { (index + 1).toFloat() / loaded.size },
                        modifier = Modifier.fillMaxWidth().height(4.dp).clip(CircleShape),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MentorIaThemeDefaults.extended.cardBorder,
                        strokeCap = StrokeCap.Round,
                    )
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .verticalScroll(rememberScrollState())
                            .padding(vertical = 16.dp),
                    ) {
                        if (current.annulled) {
                            Text(
                                "Questão anulada pelo INEP no gabarito oficial.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary,
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                        }
                        if (current.statement.isNotBlank()) {
                            MathText(
                                current.statement,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                            Spacer(modifier = Modifier.height(14.dp))
                        }
                        current.image?.let { path ->
                            val (primary, fallback) = remember(path) {
                                viewModel.examImageUrls(path)
                            }
                            var model by remember(primary) { mutableStateOf(primary) }
                            EditorialCard(
                                modifier = Modifier.fillMaxWidth(),
                                cornerRadius = 14.dp,
                            ) {
                                AsyncImage(
                                    model = model,
                                    onError = {
                                        if (fallback != null && model != fallback) {
                                            model = fallback
                                        }
                                    },
                                    contentDescription = "Questão ${current.number}",
                                    contentScale = ContentScale.FillWidth,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .heightIn(min = 120.dp, max = 560.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(Color.White),
                                )
                            }
                            Spacer(modifier = Modifier.height(16.dp))
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            current.options.forEachIndexed { optionIndex, option ->
                                val selected = answers[current.number] == optionIndex
                                EditorialCard(
                                    modifier = Modifier.fillMaxWidth(),
                                    borderColor = if (selected) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MentorIaThemeDefaults.extended.cardBorder
                                    },
                                    onClick = { answers[current.number] = optionIndex },
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                                    ) {
                                        Text(
                                            ('A' + optionIndex).toString(),
                                            style = MaterialTheme.typography.titleSmall,
                                            color = MaterialTheme.colorScheme.primary,
                                        )
                                        MathText(
                                            option.ifBlank { "Alternativa ${'A' + optionIndex} na imagem" },
                                            style = MaterialTheme.typography.bodyLarge,
                                            color = MaterialTheme.colorScheme.onBackground,
                                            modifier = Modifier.weight(1f),
                                        )
                                    }
                                }
                            }
                        }
                        if (essay != null && index == 0) {
                            Spacer(modifier = Modifier.height(16.dp))
                            OutlinedButton(
                                onClick = { showEssay = true },
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Text("Proposta de redação", maxLines = 1, softWrap = false)
                            }
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        if (index > 0) {
                            OutlinedButton(
                                onClick = { index-- },
                                modifier = Modifier.weight(1f),
                            ) { Text("Anterior", maxLines = 1, softWrap = false) }
                        }
                        Button(
                            onClick = {
                                if (index < loaded.lastIndex) index++ else finished = true
                            },
                            modifier = Modifier.weight(1f),
                        ) {
                            Text(
                                if (index < loaded.lastIndex) "Próxima" else "Finalizar",
                                maxLines = 1,
                                softWrap = false,
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun formatExamDuration(totalSeconds: Long): String {
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60
    return if (minutes >= 60) {
        "%d:%02d:%02d".format(minutes / 60, minutes % 60, seconds)
    } else {
        "%d:%02d".format(minutes, seconds)
    }
}
