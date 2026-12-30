package com.mss.mimesis.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.mss.mimesis.data.model.QuestionItem
import com.mss.mimesis.data.model.StudyPathChoice
import com.mss.mimesis.data.model.StudyPathLevel
import com.mss.mimesis.data.model.SubjectItem
import com.mss.mimesis.ui.components.PhotoPathCard
import com.mss.mimesis.ui.components.SingleLinePill
import com.mss.mimesis.ui.components.StudyPath
import com.mss.mimesis.ui.components.StudyPaths
import com.mss.mimesis.ui.components.SubjectImageIds
import com.mss.mimesis.ui.components.plannedSubjectsForPath
import com.mss.mimesis.ui.components.subjectsForChoice
import com.mss.mimesis.ui.components.subjectsForPath
import com.mss.mimesis.ui.theme.MentorIaThemeDefaults
import com.mss.mimesis.ui.viewmodel.MainViewModel
import com.mss.mimesis.data.model.displayTitle

internal enum class OnboardingStep {
    WELCOME,
    LEVEL,
    ADVANCED,
    PLACEMENT,
    PICK_SUBJECTS,
    SUMMARY,
}

/**
 * Free "materias" selection skips difficulty/level questions and goes straight
 * to picking which individual subjects should appear in the student's trail.
 */
internal fun initialOnboardingStepForPath(pathId: String): OnboardingStep =
    if (pathId == "materias") OnboardingStep.PICK_SUBJECTS else OnboardingStep.LEVEL

/**
 * In personalization mode, regular paths keep their saved difficulty while
 * "materias" always enters subject selection so students can edit their list.
 */
internal fun shouldConfigurePathInOnboarding(
    pathId: String,
    personalize: Boolean,
    existingPathIds: Set<String>,
): Boolean = !personalize || pathId !in existingPathIds || pathId == "materias"

/**
 * First-run onboarding and path personalization: pick study paths, then for
 * each new regular path choose a starting level (beginner, mark what you
 * already know, or a short placement test built from real lesson questions),
 * or for "Matérias" pick the individual subjects directly without a difficulty
 * prompt. Personalization starts from saved choices and requires at least one.
 */
@Composable
fun OnboardingScreen(
    viewModel: MainViewModel,
    onFinish: () -> Unit,
    modifier: Modifier = Modifier,
    personalize: Boolean = false,
) {
    val manifest by viewModel.manifest.collectAsState()
    val progress by viewModel.progress.collectAsState()
    var step by remember { mutableStateOf(OnboardingStep.WELCOME) }
    val existingChoices = remember {
        if (personalize) {
            progress.studyPaths
                .filter { choice -> StudyPaths.any { it.id == choice.pathId } }
                .associateBy { it.pathId }
        } else {
            emptyMap()
        }
    }
    val selectedPathIds = remember {
        mutableStateMapOf<String, Boolean>().apply {
            existingChoices.keys.forEach { put(it, true) }
        }
    }
    var pathIndex by remember { mutableStateOf(0) }
    val choices = remember {
        mutableStateMapOf<String, StudyPathChoice>().apply {
            putAll(existingChoices)
        }
    }

    val selectedPaths: List<StudyPath> =
        StudyPaths.filter { selectedPathIds[it.id] == true }
    val pathsToConfigure: List<StudyPath> = selectedPaths.filter { path ->
        shouldConfigurePathInOnboarding(
            pathId = path.id,
            personalize = personalize,
            existingPathIds = existingChoices.keys,
        )
    }
    val currentPath: StudyPath? = pathsToConfigure.getOrNull(pathIndex)

    fun finish() {
        val finalChoices = selectedPaths.map { path ->
            choices[path.id] ?: StudyPathChoice(pathId = path.id)
        }
        viewModel.saveOnboarding(finalChoices)
        onFinish()
    }

    fun advancePath() {
        if (pathIndex + 1 < pathsToConfigure.size) {
            pathIndex += 1
            step = initialOnboardingStepForPath(pathsToConfigure[pathIndex].id)
        } else {
            step = OnboardingStep.SUMMARY
        }
    }

    fun goBackFromCurrentPath() {
        if (pathIndex > 0) {
            pathIndex -= 1
            step = initialOnboardingStepForPath(pathsToConfigure[pathIndex].id)
        } else {
            step = OnboardingStep.WELCOME
        }
    }

    BackHandler(enabled = personalize || step != OnboardingStep.WELCOME) {
        when (step) {
            OnboardingStep.WELCOME -> if (personalize) onFinish()
            OnboardingStep.LEVEL, OnboardingStep.PICK_SUBJECTS -> goBackFromCurrentPath()
            OnboardingStep.ADVANCED, OnboardingStep.PLACEMENT ->
                step = OnboardingStep.LEVEL
            OnboardingStep.SUMMARY -> {
                step = if (pathsToConfigure.isEmpty()) {
                    OnboardingStep.WELCOME
                } else {
                    pathIndex = pathsToConfigure.lastIndex
                    initialOnboardingStepForPath(pathsToConfigure[pathIndex].id)
                }
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .navigationBarsPadding(),
    ) {
        when (step) {
            OnboardingStep.WELCOME -> {
                OnboardingHeader(
                    title = if (personalize) {
                        "Personalizar trilhas"
                    } else {
                        "O que você quer aprender?"
                    },
                    subtitle = if (personalize) {
                        "Escolha ao menos uma trilha para mostrar no início."
                    } else {
                        "Escolha um ou mais caminhos. Dá para mudar depois."
                    },
                    onBack = if (personalize) onFinish else null,
                )
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    items(StudyPaths, key = { it.id }) { path ->
                        val selected = selectedPathIds[path.id] == true
                        val savedSubjectCount = if (path.id == "materias") {
                            choices["materias"]?.selectedSubjectIds?.size ?: 0
                        } else {
                            0
                        }
                        val cardSubtitle = if (selected && savedSubjectCount > 0) {
                            "$savedSubjectCount matéria${if (savedSubjectCount == 1) "" else "s"} escolhida${if (savedSubjectCount == 1) "" else "s"}"
                        } else {
                            path.subtitle
                        }
                        PhotoPathCard(
                            title = path.title,
                            subtitle = cardSubtitle,
                            imageId = path.imageId,
                            selected = selected,
                            trailingBadge = if (selected) {
                                {
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = "Selecionado",
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(22.dp),
                                    )
                                }
                            } else {
                                null
                            },
                            onClick = { selectedPathIds[path.id] = !selected },
                        )
                    }
                }
                OnboardingFooter(
                    primaryLabel = "Continuar",
                    primaryEnabled = selectedPaths.isNotEmpty(),
                    onPrimary = {
                        pathIndex = 0
                        step = if (pathsToConfigure.isEmpty()) {
                            OnboardingStep.SUMMARY
                        } else {
                            initialOnboardingStepForPath(pathsToConfigure[0].id)
                        }
                    },
                    secondaryLabel = if (personalize) "Cancelar" else "Pular por agora",
                    onSecondary = {
                        if (!personalize) viewModel.skipOnboarding()
                        onFinish()
                    },
                )
            }

            OnboardingStep.LEVEL -> {
                val path = currentPath
                if (path == null) {
                    step = OnboardingStep.SUMMARY
                } else {
                    var level by remember(path.id) {
                        mutableStateOf(
                            choices[path.id]?.level ?: StudyPathLevel.BEGINNER,
                        )
                    }
                    OnboardingHeader(
                        title = "Qual é o seu nível em ${path.title}?",
                        subtitle = "${pathIndex + 1} de ${pathsToConfigure.size}",
                        progress = (pathIndex + 1).toFloat() / pathsToConfigure.size,
                        onBack = { goBackFromCurrentPath() },
                    )
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        item(key = "beginner") {
                            LevelOptionCard(
                                title = "Iniciante",
                                subtitle = "Começa do zero",
                                selected = level == StudyPathLevel.BEGINNER,
                                onClick = { level = StudyPathLevel.BEGINNER },
                            )
                        }
                        item(key = "advanced") {
                            LevelOptionCard(
                                title = "Avançado",
                                subtitle = "Marque o que você já sabe",
                                selected = level == StudyPathLevel.ADVANCED,
                                onClick = { level = StudyPathLevel.ADVANCED },
                            )
                        }
                        item(key = "placement") {
                            LevelOptionCard(
                                title = "Testar conhecimentos",
                                subtitle = "Provinha rápida para montar sua trilha",
                                selected = level == StudyPathLevel.PLACEMENT_TEST,
                                onClick = { level = StudyPathLevel.PLACEMENT_TEST },
                            )
                        }
                    }
                    OnboardingFooter(
                        primaryLabel = "Continuar",
                        primaryEnabled = true,
                        onPrimary = {
                            choices[path.id] = StudyPathChoice(
                                pathId = path.id,
                                level = level,
                                knownSubjectIds = choices[path.id]?.knownSubjectIds
                                    ?: emptyList(),
                            )
                            when (level) {
                                StudyPathLevel.BEGINNER,
                                StudyPathLevel.UNDECIDED -> advancePath()
                                StudyPathLevel.ADVANCED -> step = OnboardingStep.ADVANCED
                                StudyPathLevel.PLACEMENT_TEST ->
                                    step = OnboardingStep.PLACEMENT
                            }
                        },
                        secondaryLabel = "Deixar para depois",
                        onSecondary = {
                            val materiasIdx = pathsToConfigure.indexOfFirst { it.id == "materias" }
                            if (materiasIdx > pathIndex) {
                                pathIndex = materiasIdx
                                step = OnboardingStep.PICK_SUBJECTS
                            } else {
                                step = OnboardingStep.SUMMARY
                            }
                        },
                    )
                }
            }

            OnboardingStep.ADVANCED -> {
                val path = currentPath
                if (path == null) {
                    step = OnboardingStep.SUMMARY
                } else {
                    val realSubjects = remember(manifest, path.id) {
                        subjectsForPath(manifest, path.id)
                    }
                    val planned = remember(manifest, path.id) { plannedSubjectsForPath(manifest, path.id) }
                    val known = remember(path.id) {
                        mutableStateMapOf<String, Boolean>().apply {
                            choices[path.id]?.knownSubjectIds?.forEach { put(it, true) }
                        }
                    }
                    OnboardingHeader(
                        title = "O que você já sabe?",
                        subtitle = "${path.title} · marque as matérias que já domina",
                        onBack = { step = OnboardingStep.LEVEL },
                    )
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        if (realSubjects.isNotEmpty()) {
                            items(realSubjects, key = { it.id }) { subject ->
                                val checked = known[subject.id] == true
                                PhotoPathCard(
                                    title = subject.name,
                                    subtitle = "${subject.lessonCount} aulas",
                                    imageId = null,
                                    selected = checked,
                                    trailingBadge = if (checked) {
                                        {
                                            Icon(
                                                imageVector = Icons.Rounded.Check,
                                                contentDescription = "Já sei",
                                                tint = MaterialTheme.colorScheme.primary,
                                                modifier = Modifier.size(20.dp),
                                            )
                                        }
                                    } else {
                                        null
                                    },
                                    onClick = { known[subject.id] = !checked },
                                )
                            }
                        } else {
                            items(planned, key = { it }) { subjectName ->
                                val checked = known[subjectName] == true
                                PhotoPathCard(
                                    title = subjectName,
                                    subtitle = "Em breve",
                                    imageId = null,
                                    selected = checked,
                                    trailingBadge = if (checked) {
                                        {
                                            Icon(
                                                imageVector = Icons.Rounded.Check,
                                                contentDescription = "Já sei",
                                                tint = MaterialTheme.colorScheme.primary,
                                                modifier = Modifier.size(20.dp),
                                            )
                                        }
                                    } else {
                                        null
                                    },
                                    onClick = { known[subjectName] = !checked },
                                )
                            }
                        }
                    }
                    OnboardingFooter(
                        primaryLabel = "Continuar",
                        primaryEnabled = true,
                        onPrimary = {
                            choices[path.id] = StudyPathChoice(
                                pathId = path.id,
                                level = StudyPathLevel.ADVANCED,
                                knownSubjectIds = known.filterValues { it }.keys.toList(),
                            )
                            advancePath()
                        },
                        secondaryLabel = "Pular",
                        onSecondary = { advancePath() },
                    )
                }
            }

            OnboardingStep.PLACEMENT -> {
                val path = currentPath
                if (path == null) {
                    step = OnboardingStep.SUMMARY
                } else {
                    PlacementTestStep(
                        path = path,
                        viewModel = viewModel,
                        onBack = { step = OnboardingStep.LEVEL },
                        onDone = { knownSubjectIds ->
                            choices[path.id] = StudyPathChoice(
                                pathId = path.id,
                                level = StudyPathLevel.PLACEMENT_TEST,
                                knownSubjectIds = knownSubjectIds,
                            )
                            advancePath()
                        },
                        onSkip = { advancePath() },
                    )
                }
            }

            OnboardingStep.PICK_SUBJECTS -> {
                val path = currentPath
                if (path == null) {
                    step = OnboardingStep.SUMMARY
                } else {
                    val allSubjects = remember(manifest.subjects) {
                        manifest.subjects.distinctBy { it.id }
                    }
                    val categories = remember(allSubjects) {
                        listOf("Todas") + allSubjects.map { it.category }.distinct()
                    }
                    var selectedCategory by remember(path.id) { mutableStateOf("Todas") }
                    val picked = remember(path.id) {
                        mutableStateMapOf<String, Boolean>().apply {
                            choices[path.id]?.selectedSubjectIds?.forEach { put(it, true) }
                        }
                    }
                    val visibleSubjects = remember(allSubjects, selectedCategory) {
                        if (selectedCategory == "Todas") {
                            allSubjects
                        } else {
                            allSubjects.filter {
                                it.category.equals(selectedCategory, ignoreCase = true)
                            }
                        }
                    }
                    val pickedCount = picked.values.count { it }
                    val headerSubtitle = if (pathsToConfigure.size > 1) {
                        "${pathIndex + 1} de ${pathsToConfigure.size} · Escolha uma ou mais matérias"
                    } else {
                        "Escolha uma ou mais matérias para sua trilha."
                    }

                    OnboardingHeader(
                        title = "Quais matérias você quer estudar?",
                        subtitle = headerSubtitle,
                        progress = if (pathsToConfigure.size > 1) {
                            (pathIndex + 1).toFloat() / pathsToConfigure.size
                        } else {
                            null
                        },
                        onBack = { goBackFromCurrentPath() },
                    )
                    if (categories.size > 2) {
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 6.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            items(categories, key = { it }) { cat ->
                                SingleLinePill(
                                    label = cat,
                                    selected = selectedCategory == cat,
                                    onClick = { selectedCategory = cat },
                                )
                            }
                        }
                    }
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        if (visibleSubjects.isEmpty()) {
                            item(key = "loading_subjects") {
                                Text(
                                    text = "Nenhuma matéria disponível neste filtro.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        } else {
                            items(visibleSubjects, key = { it.id }) { subject ->
                                val checked = picked[subject.id] == true
                                PhotoPathCard(
                                    title = subject.name,
                                    subtitle = "${subject.category} · ${subject.lessonCount} aulas",
                                    imageId = subject.id.takeIf { it in SubjectImageIds },
                                    selected = checked,
                                    trailingBadge = if (checked) {
                                        {
                                            Icon(
                                                imageVector = Icons.Rounded.CheckCircle,
                                                contentDescription = "Selecionada",
                                                tint = MaterialTheme.colorScheme.primary,
                                                modifier = Modifier.size(22.dp),
                                            )
                                        }
                                    } else {
                                        null
                                    },
                                    onClick = { picked[subject.id] = !checked },
                                )
                            }
                        }
                    }
                    OnboardingFooter(
                        primaryLabel = if (pickedCount > 0) {
                            "Continuar ($pickedCount)"
                        } else {
                            "Continuar"
                        },
                        primaryEnabled = pickedCount > 0,
                        onPrimary = {
                            val orderedIds = allSubjects
                                .filter { picked[it.id] == true }
                                .map { it.id }
                            choices[path.id] = StudyPathChoice(
                                pathId = path.id,
                                level = StudyPathLevel.UNDECIDED,
                                knownSubjectIds = emptyList(),
                                selectedSubjectIds = orderedIds,
                            )
                            advancePath()
                        },
                        secondaryLabel = null,
                        onSecondary = null,
                    )
                }
            }

            OnboardingStep.SUMMARY -> {
                OnboardingHeader(
                    title = if (personalize) {
                        "Confira suas trilhas"
                    } else {
                        "Sua trilha está pronta"
                    },
                    subtitle = if (personalize) {
                        "Só estas trilhas vão aparecer na tela de início."
                    } else {
                        "Você pode ajustar tudo depois no Perfil."
                    },
                    onBack = {
                        step = if (pathsToConfigure.isEmpty()) {
                            OnboardingStep.WELCOME
                        } else {
                            pathIndex = pathsToConfigure.lastIndex
                            initialOnboardingStepForPath(pathsToConfigure[pathIndex].id)
                        }
                    },
                )
                val summaryItems = remember(selectedPaths, choices.toMap(), manifest) {
                    buildList {
                        for (path in selectedPaths) {
                            val choice = choices[path.id]
                            if (path.id == "materias" &&
                                choice != null &&
                                choice.selectedSubjectIds.isNotEmpty()
                            ) {
                                subjectsForChoice(manifest, choice).forEach { subject ->
                                    val firstLesson = subject.lessons.firstOrNull()
                                    val subtitle = if (firstLesson != null) {
                                        "Começa em ${subject.displayTitle(firstLesson)}"
                                    } else {
                                        "${subject.category} · ${subject.lessonCount} aulas"
                                    }
                                    add(
                                        Triple(
                                            "subj_${subject.id}",
                                            subject.name to subtitle,
                                            subject.id.takeIf { it in SubjectImageIds },
                                        ),
                                    )
                                }
                            } else {
                                val subjects = subjectsForPath(manifest, path.id)
                                    .filterNot { it.id in (choice?.knownSubjectIds ?: emptyList()) }
                                val startSubject = subjects.firstOrNull { it.lessons.isNotEmpty() }
                                val subtitle = when {
                                    startSubject != null ->
                                        "Começa em ${startSubject.name} · " +
                                            startSubject.displayTitle(startSubject.lessons.first())
                                    choice?.level == StudyPathLevel.BEGINNER ||
                                        choice == null -> "Começa do zero · ${path.subtitle}"
                                    else -> path.subtitle
                                }
                                add(
                                    Triple(
                                        "path_${path.id}",
                                        path.title to subtitle,
                                        path.imageId,
                                    ),
                                )
                            }
                        }
                    }
                }
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    item(key = "check") {
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(56.dp),
                            )
                        }
                    }
                    items(summaryItems, key = { it.first }) { (_, titleAndSub, imageId) ->
                        PhotoPathCard(
                            title = titleAndSub.first,
                            subtitle = titleAndSub.second,
                            imageId = imageId,
                        )
                    }
                }
                OnboardingFooter(
                    primaryLabel = if (personalize) {
                        "Salvar trilhas"
                    } else {
                        "Começar a estudar"
                    },
                    primaryEnabled = selectedPaths.isNotEmpty(),
                    onPrimary = { finish() },
                    secondaryLabel = if (personalize) "Cancelar" else null,
                    onSecondary = if (personalize) onFinish else null,
                )
            }
        }
    }
}

@Composable
private fun ColumnScope.PlacementTestStep(
    path: StudyPath,
    viewModel: MainViewModel,
    onBack: () -> Unit,
    onDone: (knownSubjectIds: List<String>) -> Unit,
    onSkip: () -> Unit,
) {
    val manifest by viewModel.manifest.collectAsState()
    var questions by remember(path.id) {
        mutableStateOf<List<Pair<SubjectItem, QuestionItem>>?>(null)
    }
    var questionIndex by remember(path.id) { mutableStateOf(0) }
    var selectedOption by remember(path.id) { mutableStateOf<Int?>(null) }
    val knownSubjectIds = remember(path.id) { mutableListOf<String>() }

    LaunchedEffect(path.id, manifest.subjects.size) {
        if (questions == null && manifest.subjects.isNotEmpty()) {
            questions = viewModel.loadPlacementQuestions(
                subjectsForPath(manifest, path.id),
            )
        }
    }

    val loaded = questions
    when {
        loaded == null -> {
            OnboardingHeader(
                title = "${path.title} · Testar conhecimentos",
                subtitle = "Preparando a provinha...",
                onBack = onBack,
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center,
            ) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            }
        }
        loaded.isEmpty() -> {
            OnboardingHeader(
                title = "${path.title} · Testar conhecimentos",
                subtitle = "As aulas desta trilha ainda estão sendo preparadas.",
                onBack = onBack,
            )
            Spacer(modifier = Modifier.weight(1f))
            OnboardingFooter(
                primaryLabel = "Continuar",
                primaryEnabled = true,
                onPrimary = { onDone(emptyList()) },
                secondaryLabel = "Pular",
                onSecondary = onSkip,
            )
        }
        else -> {
            val (subject, question) = loaded[questionIndex]
            OnboardingHeader(
                title = "${path.title} · Testar conhecimentos",
                subtitle = "Questão ${questionIndex + 1} de ${loaded.size} · ${subject.name}",
                progress = (questionIndex + 1).toFloat() / loaded.size,
                onBack = onBack,
            )
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                item(key = "question") {
                    Text(
                        text = question.question,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                }
                items(question.options.indices.toList(), key = { it }) { optionIndex ->
                    val letter = ('A' + optionIndex).toString()
                    PhotoPathCard(
                        title = "$letter) ${question.options[optionIndex]}",
                        subtitle = "",
                        imageId = null,
                        selected = selectedOption == optionIndex,
                        onClick = { selectedOption = optionIndex },
                    )
                }
            }
            OnboardingFooter(
                primaryLabel = if (questionIndex + 1 < loaded.size) {
                    "Continuar"
                } else {
                    "Ver minha trilha"
                },
                primaryEnabled = selectedOption != null,
                onPrimary = {
                    if (selectedOption == question.answerIndex) {
                        knownSubjectIds.add(subject.id)
                    }
                    selectedOption = null
                    if (questionIndex + 1 < loaded.size) {
                        questionIndex += 1
                    } else {
                        onDone(knownSubjectIds.toList())
                    }
                },
                secondaryLabel = "Pular provinha",
                onSecondary = onSkip,
            )
        }
    }
}

@Composable
private fun LevelOptionCard(
    title: String,
    subtitle: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    PhotoPathCard(
        title = title,
        subtitle = subtitle,
        imageId = null,
        selected = selected,
        trailingBadge = if (selected) {
            {
                Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = "Selecionado",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(22.dp),
                )
            }
        } else {
            null
        },
        onClick = onClick,
    )
}

@Composable
private fun OnboardingHeader(
    title: String,
    subtitle: String,
    progress: Float? = null,
    onBack: (() -> Unit)? = null,
) {
    val extended = MentorIaThemeDefaults.extended
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 8.dp),
    ) {
        if (onBack != null) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Voltar",
                    tint = MaterialTheme.colorScheme.onBackground,
                )
            }
        }
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )
        if (progress != null) {
            Spacer(modifier = Modifier.height(12.dp))
            LinearProgressIndicator(
                progress = { progress.coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .clip(CircleShape),
                color = MaterialTheme.colorScheme.primary,
                trackColor = extended.cardBorder,
                strokeCap = StrokeCap.Round,
            )
        }
    }
}

@Composable
private fun OnboardingFooter(
    primaryLabel: String,
    primaryEnabled: Boolean,
    onPrimary: () -> Unit,
    secondaryLabel: String?,
    onSecondary: (() -> Unit)?,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Button(
            onClick = onPrimary,
            enabled = primaryEnabled,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
            ),
        ) {
            Text(
                text = primaryLabel,
                style = MaterialTheme.typography.titleSmall,
                maxLines = 1,
                softWrap = false,
            )
        }
        if (secondaryLabel != null && onSecondary != null) {
            TextButton(onClick = onSecondary) {
                Text(
                    text = secondaryLabel,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    softWrap = false,
                )
            }
        }
    }
}
