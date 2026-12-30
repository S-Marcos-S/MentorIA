package com.mss.mimesis.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Route
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.TrendingUp
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.Work
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mss.mimesis.R
import com.mss.mimesis.data.model.QuestionItem
import com.mss.mimesis.data.model.StudyPathChoice
import com.mss.mimesis.data.model.StudyPathLevel
import com.mss.mimesis.data.model.SubjectItem
import com.mss.mimesis.data.model.displayTitle
import com.mss.mimesis.ui.components.parseHexColor
import com.mss.mimesis.ui.components.subjectsForChoice
import com.mss.mimesis.ui.components.subjectsForPath
import com.mss.mimesis.ui.screens.english.EnglishPlacementScreen
import com.mss.mimesis.ui.theme.MentorIaThemeDefaults
import com.mss.mimesis.ui.viewmodel.MainViewModel

// Approved welcome flow palette (Stitch screens, 30/12/2026), theme-aware:
// the light palette is exactly the approved one (gray-blue background, white
// rounded cards, single blue accent); the dark palette is the approved dark
// variant (near-black background, dark cards with a subtle border, button
// blue kept, lighter blue for selected borders and icons). Which one applies
// follows the app theme (Sistema/Claro/Escuro), resolved by MentorIaTheme and
// exposed through MentorIaThemeDefaults, like the other screens.
@Immutable
private data class OnboardingPalette(
    val background: Color,
    val card: Color,
    // Card outline: invisible in light (cards have no border there), the
    // subtle dark border in dark. Transparent keeps the light layout intact.
    val cardBorder: Color,
    // Solid button blue, same in both themes.
    val blue: Color,
    // Accent for icons, selected borders and text links: the button blue in
    // light, a lighter step in dark for contrast on near-black.
    val accent: Color,
    // Check drawn on the accent-filled selection circle.
    val onAccent: Color,
    val blueTint: Color,
    val iconChip: Color,
    val ink: Color,
    val muted: Color,
    val track: Color,
    val chipGray: Color,
    val checkboxUnchecked: Color,
    val cursor: Color,
    // "Começar por aqui" highlight card of the summary: solid blue in light,
    // selected-card tint with an accent border in dark.
    val highlightCard: Color,
    val highlightBorder: Color,
    val highlightChip: Color,
    val highlightChipText: Color,
    val highlightPlay: Color,
)

private val LightOnboardingPalette = OnboardingPalette(
    background = Color(0xFFE9ECF1),
    card = Color.White,
    cardBorder = Color.Transparent,
    blue = Color(0xFF2563EB),
    accent = Color(0xFF2563EB),
    onAccent = Color.White,
    blueTint = Color(0xFFEFF4FF),
    iconChip = Color(0xFFE3E9FB),
    ink = Color(0xFF111827),
    muted = Color(0xFF6B7280),
    track = Color(0xFFD8DDE6),
    chipGray = Color(0xFFE5E7EB),
    checkboxUnchecked = Color.White,
    cursor = Color.Black,
    highlightCard = Color(0xFF2563EB),
    highlightBorder = Color.Transparent,
    highlightChip = Color.White.copy(alpha = 0.22f),
    highlightChipText = Color.White,
    highlightPlay = Color.White.copy(alpha = 0.22f),
)

private val DarkOnboardingPalette = OnboardingPalette(
    background = Color(0xFF0A0A0C),
    card = Color(0xFF17181C),
    cardBorder = Color(0xFF26282E),
    blue = Color(0xFF2563EB),
    accent = Color(0xFF6EA8FF),
    onAccent = Color(0xFF0A0A0C),
    blueTint = Color(0xFF16233F),
    iconChip = Color(0xFF16233F),
    ink = Color(0xFFF2F3F5),
    muted = Color(0xFF9BA1AB),
    track = Color(0xFF26282E),
    chipGray = Color(0xFF26282E),
    checkboxUnchecked = Color(0xFF0A0A0C),
    cursor = Color(0xFF6EA8FF),
    highlightCard = Color(0xFF16233F),
    highlightBorder = Color(0xFF6EA8FF),
    highlightChip = Color(0xFF6EA8FF).copy(alpha = 0.18f),
    highlightChipText = Color(0xFF6EA8FF),
    highlightPlay = Color(0xFF2563EB),
)

private val obPalette: OnboardingPalette
    @Composable
    get() = if (MentorIaThemeDefaults.extended.isPureBlackDark) {
        DarkOnboardingPalette
    } else {
        LightOnboardingPalette
    }

internal enum class OnboardingStep {
    WELCOME,
    OBJECTIVE,
    CONFIGURE,
    PLACEMENT_ENEM,
    PLACEMENT_ENGLISH,
    CUSTOMIZE,
    CUSTOMIZE_SUBJECT,
    SUMMARY,
}

/** Objectives offered in the welcome flow, in the approved order. */
internal val OnboardingObjectiveIds: List<String> =
    listOf("enem", "vestibular", "concursos", "ingles", "conhecimentos")

/** Concursos whose edital is already open; every other one is "Previsto". */
internal val OpenEditalConcursoIds: Set<String> =
    setOf("concursos-ibge-censo", "concursos-seedf")

private data class ObjectiveOption(
    val id: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
)

private val ObjectiveOptions: List<ObjectiveOption> = listOf(
    ObjectiveOption(
        "enem", "ENEM", "Trilha completa até a prova", Icons.Rounded.School,
    ),
    ObjectiveOption(
        "vestibular", "Vestibular", "Foco nas universidades que você quer",
        Icons.Rounded.AccountBalance,
    ),
    ObjectiveOption(
        "concursos", "Concursos", "IBGE, Receita, INSS e outros", Icons.Rounded.Work,
    ),
    ObjectiveOption(
        "ingles", "Aprender inglês", "Do zero à fluência", Icons.Rounded.Translate,
    ),
    ObjectiveOption(
        "conhecimentos", "Adquirir conhecimentos",
        "Aprender por curiosidade, no seu ritmo", Icons.Rounded.AutoAwesome,
    ),
)

private data class LevelOption(
    val id: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
)

private val EnemLevelOptions: List<LevelOption> = listOf(
    LevelOption("beginner", "Iniciante", "Começando do zero", Icons.Rounded.Eco),
    LevelOption("intermediate", "Intermediário", "Já tenho uma base", Icons.Rounded.TrendingUp),
    LevelOption("advanced", "Avançado", "Quero lapidar e revisar", Icons.Rounded.EmojiEvents),
    LevelOption(
        "placement", "Testar meus conhecimentos",
        "Um teste rápido monta minha trilha", Icons.Rounded.Bolt,
    ),
)

private val EnglishLevelOptions: List<LevelOption> = listOf(
    LevelOption("zero", "Do zero", "Nunca estudei inglês", Icons.Rounded.Eco),
    LevelOption("basico", "Básico", "Sei palavras e frases simples", Icons.Rounded.MenuBook),
    LevelOption("intermediario", "Intermediário", "Me viro em conversas", Icons.Rounded.Forum),
    LevelOption(
        "placement", "Testar meu nível",
        "Um teste rápido descobre onde estou", Icons.Rounded.Bolt,
    ),
)

private val VestibularLevelOptions: List<LevelOption> = listOf(
    LevelOption("beginner", "Iniciante", "Começando do zero", Icons.Rounded.Eco),
    LevelOption("intermediate", "Intermediário", "Já tenho uma base", Icons.Rounded.TrendingUp),
    LevelOption("advanced", "Avançado", "Quero lapidar e revisar", Icons.Rounded.EmojiEvents),
)

private val KnowledgeIntentionOptions: List<LevelOption> = listOf(
    LevelOption(
        "curiosidade", "Aprender por curiosidade",
        "Sem prova, no meu ritmo", Icons.Rounded.AutoAwesome,
    ),
    LevelOption(
        "base", "Reforçar minha base",
        "Revisar o que a escola deixou para trás", Icons.Rounded.MenuBook,
    ),
    LevelOption(
        "novo", "Explorar um tema novo",
        "Começar algo que nunca estudei", Icons.Rounded.Eco,
    ),
)

/** Display name/subtitle for a concurso subject coming from the manifest. */
private fun concursoTitle(subject: SubjectItem): String =
    subject.name.substringBefore(" · ").trim()

private fun concursoSubtitle(subject: SubjectItem): String = when (subject.id) {
    "concursos-ibge-censo" -> "Recenseador · Censo Agro"
    "concursos-seedf" -> "Educação do DF"
    "concursos-receita-federal" -> "Analista e Auditor"
    "concursos-inss" -> "Técnico do Seguro Social"
    "concursos-banco-central" -> "Auditor e Técnico"
    "concursos-anpd" -> "Proteção de dados"
    "concursos-agu" -> "Advocacia-Geral da União"
    "concursos-ses-df" -> "Saúde do DF"
    "concursos-prf" -> "Polícia Rodoviária Federal"
    "concursos-pf" -> "Polícia Federal"
    "concursos-cnu" -> "Concurso Nacional Unificado"
    "concursos-sefaz-mg" -> "Fazenda de Minas Gerais"
    "concursos-pmmg" -> "Polícia Militar de Minas Gerais"
    "concursos-ebserh" -> "Hospitais universitários federais"
    else -> subject.name.substringAfter(" · ", "").trim()
}

/**
 * Concursos shown in onboarding: the real exam subjects of the manifest
 * (category "Concursos"), approved order first. Support subjects of the
 * category (voice lessons, question bank) are not concursos and stay out.
 */
private fun concursoSubjects(subjects: List<SubjectItem>): List<SubjectItem> {
    val priority = listOf(
        "concursos-ibge-censo", "concursos-seedf", "concursos-receita-federal",
        "concursos-inss", "concursos-banco-central", "concursos-anpd",
    )
    return subjects
        .filter { it.category.equals("Concursos", ignoreCase = true) }
        .filterNot { it.id in setOf("concursos-aulas-em-voz", "portugues-questoes") }
        .sortedWith(
            compareBy(
                { priority.indexOf(it.id).takeIf { index -> index >= 0 } ?: Int.MAX_VALUE },
                { it.order },
            ),
        )
}

private fun levelFromOption(optionId: String?): StudyPathLevel = when (optionId) {
    "beginner", "zero", "basico" -> StudyPathLevel.BEGINNER
    "intermediate", "intermediario" -> StudyPathLevel.INTERMEDIATE
    "advanced" -> StudyPathLevel.ADVANCED
    "placement" -> StudyPathLevel.PLACEMENT_TEST
    else -> StudyPathLevel.UNDECIDED
}

private fun optionFromLevel(level: StudyPathLevel): String? = when (level) {
    StudyPathLevel.BEGINNER -> "beginner"
    StudyPathLevel.INTERMEDIATE -> "intermediate"
    StudyPathLevel.ADVANCED -> "advanced"
    StudyPathLevel.PLACEMENT_TEST -> "placement"
    StudyPathLevel.UNDECIDED -> null
}

/**
 * Approved welcome flow (Stitch, 30/12/2026): welcome, objectives
 * (multi-select), one personalization screen per chosen objective in order,
 * optional "Monte do seu jeito" lesson skipping, and the ready-trail summary.
 * Visitor-first: no login anywhere in the flow. "Pular por enquanto" leaves
 * to the hub from every step; redoing it lives in the profile
 * ([personalize] mode, prefilled from the saved choices).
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
    val palette = obPalette

    val savedChoices = remember {
        progress.studyPaths.associateBy { it.pathId }
    }
    var step by remember { mutableStateOf(OnboardingStep.WELCOME) }
    val selectedObjectives = remember {
        mutableStateMapOf<String, Boolean>().apply {
            if (personalize) {
                OnboardingObjectiveIds.forEach { id ->
                    if (id in savedChoices) put(id, true)
                }
            }
        }
    }
    var configIndex by remember { mutableStateOf(0) }

    // Per-objective answers, prefilled when redoing the flow.
    var enemYear by remember {
        mutableStateOf(
            savedChoices["enem"]?.examYear?.toString()
                ?: if (personalize && "enem" in savedChoices) "unknown" else null,
        )
    }
    var enemLevel by remember {
        mutableStateOf(savedChoices["enem"]?.level?.let { optionFromLevel(it) })
    }
    var vestibularLevel by remember {
        mutableStateOf(savedChoices["vestibular"]?.level?.let { optionFromLevel(it) })
    }
    val selectedConcursos = remember {
        mutableStateMapOf<String, Boolean>().apply {
            savedChoices["concursos"]?.selectedSubjectIds?.forEach { put(it, true) }
        }
    }
    var englishLevel by remember {
        mutableStateOf(savedChoices["ingles"]?.detail?.takeIf { it.isNotBlank() })
    }
    var knowledgeIntention by remember {
        mutableStateOf(savedChoices["conhecimentos"]?.detail?.takeIf { it.isNotBlank() })
    }
    val skippedLessonIds = remember {
        mutableStateMapOf<String, Boolean>().apply {
            progress.skippedLessonIds.forEach { put(it, true) }
        }
    }
    var knownSubjectIds by remember {
        mutableStateOf(savedChoices["enem"]?.knownSubjectIds ?: emptyList())
    }
    var customizeSubjectId by remember { mutableStateOf<String?>(null) }

    val chosenObjectives: List<String> =
        OnboardingObjectiveIds.filter { selectedObjectives[it] == true }
    val currentObjective: String? = chosenObjectives.getOrNull(configIndex)
    val skippedIds: List<String> = skippedLessonIds.filterValues { it }.keys.toList()

    fun buildChoices(): List<StudyPathChoice> {
        val built = chosenObjectives.map { objective ->
            when (objective) {
                "enem" -> StudyPathChoice(
                    pathId = "enem",
                    level = levelFromOption(enemLevel),
                    knownSubjectIds = knownSubjectIds,
                    examYear = enemYear?.toIntOrNull(),
                )
                "vestibular" -> StudyPathChoice(
                    pathId = "vestibular",
                    level = levelFromOption(vestibularLevel),
                )
                "concursos" -> StudyPathChoice(
                    pathId = "concursos",
                    selectedSubjectIds = concursoSubjects(manifest.subjects)
                        .filter { selectedConcursos[it.id] == true }
                        .map { it.id },
                )
                "ingles" -> StudyPathChoice(
                    pathId = "ingles",
                    level = levelFromOption(englishLevel),
                    detail = englishLevel.orEmpty(),
                )
                else -> StudyPathChoice(
                    pathId = "conhecimentos",
                    detail = knowledgeIntention.orEmpty(),
                )
            }
        }
        // Trails outside the welcome objectives (CNH, school tracks, free
        // subjects) are never dropped by redoing this flow.
        val preserved = progress.studyPaths.filter {
            it.pathId !in OnboardingObjectiveIds
        }
        return built + preserved
    }

    fun finishSaving() {
        viewModel.saveOnboarding(buildChoices(), skippedIds)
        onFinish()
    }

    fun skipFlow() {
        if (!personalize) viewModel.skipOnboarding()
        onFinish()
    }

    fun advanceFromConfig() {
        if (configIndex + 1 < chosenObjectives.size) {
            configIndex += 1
            step = OnboardingStep.CONFIGURE
        } else {
            step = OnboardingStep.SUMMARY
        }
    }

    fun backFromConfig() {
        if (configIndex > 0) {
            configIndex -= 1
            step = OnboardingStep.CONFIGURE
        } else {
            step = OnboardingStep.OBJECTIVE
        }
    }

    BackHandler(enabled = personalize || step != OnboardingStep.WELCOME) {
        when (step) {
            OnboardingStep.WELCOME -> if (personalize) onFinish()
            OnboardingStep.OBJECTIVE -> step = OnboardingStep.WELCOME
            OnboardingStep.CONFIGURE -> backFromConfig()
            OnboardingStep.PLACEMENT_ENEM,
            OnboardingStep.PLACEMENT_ENGLISH,
            OnboardingStep.CUSTOMIZE -> step = OnboardingStep.CONFIGURE
            OnboardingStep.CUSTOMIZE_SUBJECT -> step = OnboardingStep.CUSTOMIZE
            OnboardingStep.SUMMARY -> {
                configIndex = (chosenObjectives.size - 1).coerceAtLeast(0)
                step = OnboardingStep.CONFIGURE
            }
        }
    }

    // Subjects offered in "Monte do seu jeito": every subject of the chosen
    // objectives that already has lessons. English contributes its subject
    // lessons; the English course level itself is set in its own screen.
    val customizeSubjects: List<SubjectItem> = remember(manifest, chosenObjectives) {
        val subjects = mutableListOf<SubjectItem>()
        for (objective in chosenObjectives) {
            val objectiveSubjects = when (objective) {
                "ingles" -> manifest.subjects.filter { it.id == "enem-ingles" }
                "concursos" -> subjectsForPath(manifest, "concursos")
                else -> subjectsForPath(manifest, objective)
            }
            subjects += objectiveSubjects
        }
        subjects.distinctBy { it.id }.filter { it.lessons.isNotEmpty() }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(palette.background)
            .navigationBarsPadding(),
    ) {
        when (step) {
            OnboardingStep.WELCOME -> WelcomeStep(
                onStart = { step = OnboardingStep.OBJECTIVE },
                onSkip = if (personalize) ::skipFlow else null,
            )

            OnboardingStep.OBJECTIVE -> ObjectiveStep(
                selected = selectedObjectives,
                onToggle = { id ->
                    selectedObjectives[id] = selectedObjectives[id] != true
                },
                onBack = { step = OnboardingStep.WELCOME },
                onContinue = {
                    configIndex = 0
                    step = OnboardingStep.CONFIGURE
                },
                onSkip = ::skipFlow,
            )

            OnboardingStep.CONFIGURE -> {
                when (currentObjective) {
                    "enem" -> EnemConfigStep(
                        year = enemYear,
                        onYear = { enemYear = it },
                        level = enemLevel,
                        onLevel = { enemLevel = it },
                        onCustomize = { step = OnboardingStep.CUSTOMIZE },
                        onBack = ::backFromConfig,
                        onContinue = {
                            if (enemLevel == "placement") {
                                step = OnboardingStep.PLACEMENT_ENEM
                            } else {
                                advanceFromConfig()
                            }
                        },
                        onSkip = ::skipFlow,
                    )
                    "vestibular" -> LevelConfigStep(
                        title = "Seu vestibular, do seu jeito",
                        subtitle = "Como está seu nível hoje?",
                        options = VestibularLevelOptions,
                        selected = vestibularLevel,
                        onSelect = { vestibularLevel = it },
                        customizeSubtitle = "Escolha aula por aula o que você não precisa ver",
                        onCustomize = { step = OnboardingStep.CUSTOMIZE },
                        onBack = ::backFromConfig,
                        onContinue = ::advanceFromConfig,
                        onSkip = ::skipFlow,
                    )
                    "concursos" -> ConcursosConfigStep(
                        subjects = concursoSubjects(manifest.subjects),
                        selected = selectedConcursos,
                        onToggle = { id ->
                            selectedConcursos[id] = selectedConcursos[id] != true
                        },
                        onOther = { step = OnboardingStep.CUSTOMIZE },
                        onBack = ::backFromConfig,
                        onContinue = ::advanceFromConfig,
                        onSkip = ::skipFlow,
                    )
                    "ingles" -> LevelConfigStep(
                        title = "Seu inglês, do seu jeito",
                        subtitle = "Como está seu inglês hoje?",
                        options = EnglishLevelOptions,
                        selected = englishLevel,
                        onSelect = { englishLevel = it },
                        customizeSubtitle = "Pule as aulas que você já domina",
                        onCustomize = { step = OnboardingStep.CUSTOMIZE },
                        onBack = ::backFromConfig,
                        onContinue = {
                            if (englishLevel == "placement") {
                                step = OnboardingStep.PLACEMENT_ENGLISH
                            } else {
                                advanceFromConfig()
                            }
                        },
                        onSkip = ::skipFlow,
                    )
                    "conhecimentos" -> LevelConfigStep(
                        title = "Conhecimentos, do seu jeito",
                        subtitle = "O que você procura?",
                        options = KnowledgeIntentionOptions,
                        selected = knowledgeIntention,
                        onSelect = { knowledgeIntention = it },
                        customizeSubtitle = "Escolha aula por aula o que você não precisa ver",
                        onCustomize = { step = OnboardingStep.CUSTOMIZE },
                        onBack = ::backFromConfig,
                        onContinue = ::advanceFromConfig,
                        onSkip = ::skipFlow,
                    )
                    else -> {
                        // No objective configured (should not happen: the
                        // objective step requires at least one selection).
                        LaunchedEffect(Unit) { step = OnboardingStep.SUMMARY }
                    }
                }
            }

            OnboardingStep.PLACEMENT_ENEM -> EnemPlacementStep(
                viewModel = viewModel,
                onBack = { step = OnboardingStep.CONFIGURE },
                onDone = { known ->
                    knownSubjectIds = known
                    advanceFromConfig()
                },
                onSkip = ::skipFlow,
            )

            OnboardingStep.PLACEMENT_ENGLISH -> EnglishPlacementScreen(
                viewModel = viewModel,
                onBack = { step = OnboardingStep.CONFIGURE },
                modifier = Modifier.fillMaxSize(),
                onDone = { advanceFromConfig() },
            )

            OnboardingStep.CUSTOMIZE -> CustomizeStep(
                subjects = customizeSubjects,
                skipped = skippedLessonIds,
                onOpenSubject = { subjectId ->
                    customizeSubjectId = subjectId
                    step = OnboardingStep.CUSTOMIZE_SUBJECT
                },
                onBack = { step = OnboardingStep.CONFIGURE },
                onContinue = ::advanceFromConfig,
                onSkipNothing = {
                    customizeSubjects.forEach { subject ->
                        subject.lessons.forEach { skippedLessonIds[it.id] = false }
                    }
                    advanceFromConfig()
                },
            )

            OnboardingStep.CUSTOMIZE_SUBJECT -> {
                val subject = customizeSubjects.firstOrNull {
                    it.id == customizeSubjectId
                }
                if (subject == null) {
                    LaunchedEffect(Unit) { step = OnboardingStep.CUSTOMIZE }
                } else {
                    CustomizeSubjectStep(
                        subject = subject,
                        skipped = skippedLessonIds,
                        onToggleLesson = { lessonId ->
                            skippedLessonIds[lessonId] =
                                skippedLessonIds[lessonId] != true
                        },
                        onToggleWholeSubject = { skipAll ->
                            subject.lessons.forEach {
                                skippedLessonIds[it.id] = skipAll
                            }
                        },
                        onBack = { step = OnboardingStep.CUSTOMIZE },
                        onDone = { step = OnboardingStep.CUSTOMIZE },
                    )
                }
            }

            OnboardingStep.SUMMARY -> SummaryStep(
                choices = buildChoices(),
                manifestSubjects = manifest.subjects,
                skippedCount = skippedIds.size,
                skippedLessonIds = skippedIds.toSet(),
                englishLevel = englishLevel,
                onBack = {
                    configIndex = (chosenObjectives.size - 1).coerceAtLeast(0)
                    step = OnboardingStep.CONFIGURE
                },
                onFinish = ::finishSaving,
                onSkip = ::skipFlow,
            )
        }
    }
}

@Composable
private fun WelcomeStep(onStart: () -> Unit, onSkip: (() -> Unit)?) {
    val palette = obPalette
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(modifier = Modifier.height(72.dp))
        // Official Origami M brand, same vectors as the launcher/login.
        Box(
            modifier = Modifier
                .size(96.dp)
                .clip(RoundedCornerShape(24.dp)),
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
        Spacer(modifier = Modifier.height(28.dp))
        Text(
            text = "Bem-vindo ao Mimesis",
            color = palette.ink,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Aprenda imitando quem já sabe.",
            color = palette.muted,
            fontSize = 15.sp,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(36.dp))
        WelcomeFeatureCard(Icons.Rounded.GraphicEq, "Aulas em voz")
        Spacer(modifier = Modifier.height(12.dp))
        WelcomeFeatureCard(Icons.Rounded.Route, "Trilhas personalizadas")
        Spacer(modifier = Modifier.height(12.dp))
        WelcomeFeatureCard(Icons.Rounded.Quiz, "Questões e simulados")
        Spacer(modifier = Modifier.weight(1f))
        PrimaryButton(label = "Começar", enabled = true, onClick = onStart)
        Spacer(modifier = Modifier.height(14.dp))
        Text(
            text = "Sem cadastro para começar",
            color = palette.muted,
            fontSize = 13.sp,
            textAlign = TextAlign.Center,
        )
        if (onSkip != null) {
            TextButton(onClick = onSkip) {
                Text(
                    text = "Pular por enquanto",
                    color = palette.accent,
                    fontSize = 14.sp,
                    maxLines = 1,
                    softWrap = false,
                )
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
private fun WelcomeFeatureCard(icon: ImageVector, label: String) {
    val palette = obPalette
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(palette.card)
            .border(1.dp, palette.cardBorder, RoundedCornerShape(16.dp))
            .padding(horizontal = 16.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconChip(icon)
        Spacer(modifier = Modifier.width(14.dp))
        Text(
            text = label,
            color = palette.ink,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            maxLines = 1,
            softWrap = false,
        )
    }
}

@Composable
private fun ColumnScope.ObjectiveStep(
    selected: Map<String, Boolean>,
    onToggle: (String) -> Unit,
    onBack: () -> Unit,
    onContinue: () -> Unit,
    onSkip: () -> Unit,
) {
    StepHeader(step = 1, onBack = onBack)
    StepTitle(title = "Qual é o seu objetivo?", subtitle = "Pode marcar mais de um.")
    LazyColumn(
        modifier = Modifier.weight(1f),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        items(ObjectiveOptions, key = { it.id }) { option ->
            SelectCard(
                icon = option.icon,
                title = option.title,
                subtitle = option.subtitle,
                selected = selected[option.id] == true,
                onClick = { onToggle(option.id) },
            )
        }
    }
    StepFooter(
        primaryLabel = "Continuar",
        primaryEnabled = ObjectiveOptions.any { selected[it.id] == true },
        onPrimary = onContinue,
        onSkip = onSkip,
    )
}

@Composable
private fun ColumnScope.EnemConfigStep(
    year: String?,
    onYear: (String) -> Unit,
    level: String?,
    onLevel: (String) -> Unit,
    onCustomize: () -> Unit,
    onBack: () -> Unit,
    onContinue: () -> Unit,
    onSkip: () -> Unit,
) {
    val palette = obPalette
    StepHeader(step = 2, onBack = onBack)
    StepTitle(title = "Seu ENEM, do seu jeito", subtitle = null)
    LazyColumn(
        modifier = Modifier.weight(1f),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item(key = "year_label") {
            Text(
                text = "Quando é a sua prova?",
                color = palette.ink,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
            )
        }
        item(key = "year_chips") {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                YearChip("2026", year == "2026") { onYear("2026") }
                YearChip("2027", year == "2027") { onYear("2027") }
                YearChip("Ainda não sei", year == "unknown") { onYear("unknown") }
            }
        }
        item(key = "level_label") {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Como está seu nível hoje?",
                color = palette.ink,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
            )
        }
        items(EnemLevelOptions, key = { it.id }) { option ->
            SelectCard(
                icon = option.icon,
                title = option.title,
                subtitle = option.subtitle,
                selected = level == option.id,
                onClick = { onLevel(option.id) },
            )
        }
        item(key = "customize") {
            DashedCard(
                title = "Montar do meu jeito",
                subtitle = "Escolha aula por aula o que você não precisa ver",
                onClick = onCustomize,
            )
        }
    }
    StepFooter(
        primaryLabel = "Continuar",
        primaryEnabled = year != null && level != null,
        onPrimary = onContinue,
        onSkip = onSkip,
    )
}

@Composable
private fun ColumnScope.LevelConfigStep(
    title: String,
    subtitle: String,
    options: List<LevelOption>,
    selected: String?,
    onSelect: (String) -> Unit,
    customizeSubtitle: String,
    onCustomize: () -> Unit,
    onBack: () -> Unit,
    onContinue: () -> Unit,
    onSkip: () -> Unit,
) {
    StepHeader(step = 2, onBack = onBack)
    StepTitle(title = title, subtitle = subtitle)
    LazyColumn(
        modifier = Modifier.weight(1f),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        items(options, key = { it.id }) { option ->
            SelectCard(
                icon = option.icon,
                title = option.title,
                subtitle = option.subtitle,
                selected = selected == option.id,
                onClick = { onSelect(option.id) },
            )
        }
        item(key = "customize") {
            DashedCard(
                title = "Montar do meu jeito",
                subtitle = customizeSubtitle,
                onClick = onCustomize,
            )
        }
    }
    StepFooter(
        primaryLabel = "Continuar",
        primaryEnabled = selected != null,
        onPrimary = onContinue,
        onSkip = onSkip,
    )
}

@Composable
private fun ColumnScope.ConcursosConfigStep(
    subjects: List<SubjectItem>,
    selected: Map<String, Boolean>,
    onToggle: (String) -> Unit,
    onOther: () -> Unit,
    onBack: () -> Unit,
    onContinue: () -> Unit,
    onSkip: () -> Unit,
) {
    val palette = obPalette
    var query by remember { mutableStateOf("") }
    val visible = remember(subjects, query) {
        val normalized = query.trim().lowercase()
        if (normalized.isEmpty()) {
            subjects
        } else {
            subjects.filter {
                concursoTitle(it).lowercase().contains(normalized) ||
                    concursoSubtitle(it).lowercase().contains(normalized)
            }
        }
    }
    StepHeader(step = 2, onBack = onBack)
    StepTitle(title = "Qual concurso você quer?", subtitle = null)
    Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)) {
        SearchField(
            value = query,
            onValueChange = { query = it },
            placeholder = "Buscar concurso...",
        )
    }
    LazyColumn(
        modifier = Modifier.weight(1f),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        if (visible.isEmpty()) {
            item(key = "empty") {
                Text(
                    text = "Nenhum concurso encontrado.",
                    color = palette.muted,
                    fontSize = 14.sp,
                )
            }
        }
        items(visible, key = { it.id }) { subject ->
            val isOpen = subject.id in OpenEditalConcursoIds
            SelectCard(
                icon = null,
                title = concursoTitle(subject),
                subtitle = concursoSubtitle(subject),
                selected = selected[subject.id] == true,
                statusChip = if (isOpen) "Edital aberto" else "Previsto",
                statusChipBlue = isOpen,
                onClick = { onToggle(subject.id) },
            )
        }
        item(key = "other") {
            DashedCard(
                title = "Outro concurso",
                subtitle = "Monte sua trilha do seu jeito",
                onClick = onOther,
                showIcon = false,
            )
        }
    }
    StepFooter(
        primaryLabel = "Continuar",
        primaryEnabled = subjects.any { selected[it.id] == true },
        onPrimary = onContinue,
        onSkip = onSkip,
    )
}

@Composable
private fun ColumnScope.CustomizeStep(
    subjects: List<SubjectItem>,
    skipped: Map<String, Boolean>,
    onOpenSubject: (String) -> Unit,
    onBack: () -> Unit,
    onContinue: () -> Unit,
    onSkipNothing: () -> Unit,
) {
    val palette = obPalette
    var query by remember { mutableStateOf("") }
    val visible = remember(subjects, query) {
        val normalized = query.trim().lowercase()
        if (normalized.isEmpty()) {
            subjects
        } else {
            subjects.filter { subject ->
                subject.name.lowercase().contains(normalized) ||
                    subject.lessons.any { it.title.lowercase().contains(normalized) }
            }
        }
    }
    val totalSkipped = subjects.sumOf { subject ->
        subject.lessons.count { skipped[it.id] == true }
    }
    StepHeader(step = 3, onBack = onBack)
    StepTitle(
        title = "Monte do seu jeito",
        subtitle = "Marque o que você já sabe e não precisa ver.",
    )
    Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)) {
        SearchField(
            value = query,
            onValueChange = { query = it },
            placeholder = "Buscar matéria ou aula...",
        )
    }
    LazyColumn(
        modifier = Modifier.weight(1f),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        if (visible.isEmpty()) {
            item(key = "empty") {
                Text(
                    text = "Nenhuma matéria encontrada.",
                    color = palette.muted,
                    fontSize = 14.sp,
                )
            }
        }
        items(visible, key = { it.id }) { subject ->
            val subjectSkipped = subject.lessons.count { skipped[it.id] == true }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(palette.card)
                    .border(1.dp, palette.cardBorder, RoundedCornerShape(16.dp))
                    .clickable { onOpenSubject(subject.id) }
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .width(4.dp)
                        .height(40.dp)
                        .clip(RoundedCornerShape(2.dp))
                        .background(parseHexColor(subject.accentColor)),
                )
                Spacer(modifier = Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = subject.name,
                        color = palette.ink,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = "${subject.lessons.size} aulas",
                        color = palette.muted,
                        fontSize = 13.sp,
                        maxLines = 1,
                        softWrap = false,
                    )
                }
                if (subjectSkipped > 0) {
                    StatusChip(text = "$subjectSkipped puladas", blue = false)
                    Spacer(modifier = Modifier.width(6.dp))
                }
                Icon(
                    imageVector = Icons.Rounded.ChevronRight,
                    contentDescription = null,
                    tint = palette.muted,
                    modifier = Modifier.size(22.dp),
                )
            }
        }
    }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(palette.card)
            .drawBehind {
                drawLine(
                    color = palette.cardBorder,
                    start = Offset.Zero,
                    end = Offset(size.width, 0f),
                    strokeWidth = 1.dp.toPx(),
                )
            }
            .padding(horizontal = 20.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "$totalSkipped aulas puladas · sua trilha fica mais curta",
            color = palette.muted,
            fontSize = 13.sp,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(10.dp))
        PrimaryButton(label = "Continuar", enabled = true, onClick = onContinue)
        TextButton(onClick = onSkipNothing) {
            Text(
                text = "Não pular nada",
                color = palette.accent,
                fontSize = 14.sp,
                maxLines = 1,
                softWrap = false,
            )
        }
    }
}

@Composable
private fun ColumnScope.CustomizeSubjectStep(
    subject: SubjectItem,
    skipped: Map<String, Boolean>,
    onToggleLesson: (String) -> Unit,
    onToggleWholeSubject: (Boolean) -> Unit,
    onBack: () -> Unit,
    onDone: () -> Unit,
) {
    val palette = obPalette
    val lessons = remember(subject) { subject.lessons.sortedBy { it.order } }
    val skippedCount = lessons.count { skipped[it.id] == true }
    val allSkipped = lessons.isNotEmpty() && skippedCount == lessons.size
    StepHeader(step = 3, onBack = onBack)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 6.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(palette.card)
            .border(1.dp, palette.cardBorder, RoundedCornerShape(16.dp))
            .padding(18.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .width(18.dp)
                    .height(4.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(parseHexColor(subject.accentColor)),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = subject.name,
                color = parseHexColor(subject.accentColor),
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = subject.name,
            color = palette.ink,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
        )
        Text(
            text = "${lessons.size} aulas · marque o que você já sabe",
            color = palette.muted,
            fontSize = 13.sp,
        )
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onToggleWholeSubject(!allSkipped) }
            .padding(horizontal = 20.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        SquareCheckbox(checked = allSkipped)
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = "Marcar matéria inteira como já sei",
            color = palette.ink,
            fontSize = 14.sp,
            modifier = Modifier.weight(1f),
        )
        if (skippedCount > 0) {
            StatusChip(text = "$skippedCount puladas", blue = false)
        }
    }
    LazyColumn(
        modifier = Modifier.weight(1f),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        items(lessons, key = { it.id }) { lesson ->
            val isSkipped = skipped[lesson.id] == true
            val display = subject.displayTitle(lesson)
            val number = display.substringBefore(" · ").trim()
            val theme = display.substringAfter(" · ", display).trim()
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(palette.card)
                    .border(1.dp, palette.cardBorder, RoundedCornerShape(14.dp))
                    .clickable { onToggleLesson(lesson.id) }
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                SquareCheckbox(checked = isSkipped)
                Spacer(modifier = Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = number,
                        color = palette.accent,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        maxLines = 1,
                        softWrap = false,
                    )
                    Text(
                        text = theme,
                        color = if (isSkipped) palette.muted else palette.ink,
                        fontSize = 15.sp,
                        textDecoration = if (isSkipped) {
                            TextDecoration.LineThrough
                        } else {
                            TextDecoration.None
                        },
                    )
                }
                if (isSkipped) {
                    Spacer(modifier = Modifier.width(10.dp))
                    StatusChip(text = "Pulada", blue = true)
                }
            }
        }
    }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(palette.card)
            .drawBehind {
                drawLine(
                    color = palette.cardBorder,
                    start = Offset.Zero,
                    end = Offset(size.width, 0f),
                    strokeWidth = 1.dp.toPx(),
                )
            }
            .padding(horizontal = 20.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "$skippedCount de ${lessons.size} aulas puladas",
            color = palette.muted,
            fontSize = 13.sp,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(10.dp))
        PrimaryButton(label = "Pronto", enabled = true, onClick = onDone)
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "Dá para desfazer depois, na trilha.",
            color = palette.muted,
            fontSize = 13.sp,
            textAlign = TextAlign.Center,
        )
    }
}

private data class SummaryRow(val icon: ImageVector, val text: String)

@Composable
private fun ColumnScope.SummaryStep(
    choices: List<StudyPathChoice>,
    manifestSubjects: List<SubjectItem>,
    skippedCount: Int,
    skippedLessonIds: Set<String>,
    englishLevel: String?,
    onBack: () -> Unit,
    onFinish: () -> Unit,
    onSkip: () -> Unit,
) {
    val palette = obPalette
    val manifest = remember(manifestSubjects) {
        com.mss.mimesis.data.model.ContentManifest(subjects = manifestSubjects)
    }
    // First suggested lesson per chosen objective, honoring skipped lessons
    // and subjects the placement test marked as already known.
    val previews: List<Pair<String, String>> = remember(choices, manifest, skippedLessonIds) {
        buildList {
            for (choice in choices) {
                if (choice.pathId !in OnboardingObjectiveIds) continue
                if (choice.pathId == "ingles") {
                    add("Inglês" to "Aula 1")
                    continue
                }
                val subjects = subjectsForChoice(manifest, choice)
                    .filterNot { it.id in choice.knownSubjectIds }
                var added = false
                for (subject in subjects) {
                    val lesson = subject.lessons.sortedBy { it.order }
                        .firstOrNull { it.id !in skippedLessonIds } ?: continue
                    val number = subject.displayTitle(lesson)
                        .substringBefore(" · ").trim()
                    add(subject.name to number)
                    added = true
                    break
                }
                if (!added && subjects.isNotEmpty()) {
                    add(subjects.first().name to "Aula 1")
                }
            }
        }
    }
    val rows: List<SummaryRow> = remember(choices, skippedCount, englishLevel, previews) {
        buildList {
            for (choice in choices) {
                when (choice.pathId) {
                    "enem" -> {
                        val year = choice.examYear?.let { " $it" }.orEmpty()
                        val level = when (choice.level) {
                            StudyPathLevel.BEGINNER -> "nível iniciante"
                            StudyPathLevel.INTERMEDIATE -> "nível intermediário"
                            StudyPathLevel.ADVANCED -> "nível avançado"
                            StudyPathLevel.PLACEMENT_TEST -> "nível pelo teste rápido"
                            StudyPathLevel.UNDECIDED -> "trilha completa"
                        }
                        add(SummaryRow(Icons.Rounded.School, "ENEM$year · $level"))
                    }
                    "vestibular" -> {
                        val level = when (choice.level) {
                            StudyPathLevel.BEGINNER -> "nível iniciante"
                            StudyPathLevel.INTERMEDIATE -> "nível intermediário"
                            StudyPathLevel.ADVANCED -> "nível avançado"
                            else -> "trilha completa"
                        }
                        add(
                            SummaryRow(
                                Icons.Rounded.AccountBalance,
                                "Vestibular · $level",
                            ),
                        )
                    }
                    "concursos" -> {
                        val names = concursoSubjects(manifestSubjects)
                            .filter { it.id in choice.selectedSubjectIds }
                            .joinToString(", ") { concursoTitle(it) }
                        add(
                            SummaryRow(
                                Icons.Rounded.Work,
                                if (names.isBlank()) {
                                    "Concursos · trilha do seu jeito"
                                } else {
                                    "Concursos · $names"
                                },
                            ),
                        )
                    }
                    "ingles" -> {
                        val start = when (englishLevel) {
                            "zero" -> "começando do zero"
                            "basico" -> "começando do básico"
                            "intermediario" -> "começando do intermediário"
                            "placement" -> "nível pelo teste rápido"
                            else -> "do zero à fluência"
                        }
                        add(SummaryRow(Icons.Rounded.Translate, "Inglês · $start"))
                    }
                    "conhecimentos" -> {
                        val intention = KnowledgeIntentionOptions
                            .firstOrNull { it.id == choice.detail }?.title
                            ?: "Aprender por curiosidade"
                        add(SummaryRow(Icons.Rounded.AutoAwesome, intention))
                    }
                }
            }
            if (skippedCount > 0) {
                add(
                    SummaryRow(
                        Icons.Rounded.Bolt,
                        "$skippedCount aulas puladas por você",
                    ),
                )
            }
            previews.firstOrNull()?.let { (subjectName, number) ->
                add(
                    SummaryRow(
                        Icons.Rounded.AutoAwesome,
                        "Primeira aula sugerida: $subjectName · $number",
                    ),
                )
            }
        }
    }

    StepHeader(step = 5, onBack = onBack)
    LazyColumn(
        modifier = Modifier.weight(1f),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item(key = "check") {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Box(
                    modifier = Modifier
                        .size(76.dp)
                        .clip(CircleShape)
                        .background(palette.iconChip),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Check,
                        contentDescription = null,
                        tint = palette.accent,
                        modifier = Modifier.size(36.dp),
                    )
                }
                Spacer(modifier = Modifier.height(18.dp))
                Text(
                    text = "Sua trilha está pronta!",
                    color = palette.ink,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Montamos tudo do seu jeito.",
                    color = palette.muted,
                    fontSize = 15.sp,
                    textAlign = TextAlign.Center,
                )
            }
        }
        item(key = "rows") {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(palette.card)
                    .border(1.dp, palette.cardBorder, RoundedCornerShape(16.dp))
                    .padding(horizontal = 16.dp, vertical = 8.dp),
            ) {
                rows.forEach { row ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        IconChip(row.icon, small = true)
                        Spacer(modifier = Modifier.width(14.dp))
                        Text(
                            text = row.text,
                            color = palette.ink,
                            fontSize = 15.sp,
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }
        }
        if (previews.isNotEmpty()) {
            item(key = "preview_label") {
                Text(
                    text = "Prévia da sua trilha",
                    color = palette.muted,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                )
            }
            item(key = "preview_first") {
                val (subjectName, number) = previews.first()
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(palette.highlightCard)
                        .border(1.5.dp, palette.highlightBorder, RoundedCornerShape(16.dp))
                        .padding(horizontal = 18.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Começar por aqui",
                            color = palette.highlightChipText,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            maxLines = 1,
                            softWrap = false,
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(palette.highlightChip)
                                .padding(horizontal = 10.dp, vertical = 3.dp),
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "$subjectName · $number",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .background(palette.highlightPlay),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.PlayArrow,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(24.dp),
                        )
                    }
                }
            }
            items(previews.drop(1).take(2), key = { it.first + it.second }) { preview ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(palette.card)
                        .border(1.dp, palette.cardBorder, RoundedCornerShape(14.dp))
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        modifier = Modifier
                            .size(7.dp)
                            .clip(CircleShape)
                            .background(palette.track),
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "${preview.first} · ${preview.second}",
                        color = palette.ink,
                        fontSize = 14.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f),
                    )
                    Icon(
                        imageVector = Icons.Rounded.ChevronRight,
                        contentDescription = null,
                        tint = palette.muted,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
        }
    }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        PrimaryButton(label = "Entrar no Mimesis", enabled = true, onClick = onFinish)
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Você pode mudar tudo depois, no seu perfil.",
            color = palette.muted,
            fontSize = 13.sp,
            textAlign = TextAlign.Center,
        )
        TextButton(onClick = onSkip) {
            Text(
                text = "Pular por enquanto",
                color = palette.accent,
                fontSize = 14.sp,
                maxLines = 1,
                softWrap = false,
            )
        }
    }
}

/**
 * ENEM placement: one real question per subject (existing loader). Subjects
 * answered correctly are recorded as already known, so the trail starts
 * after them; the choice itself is saved either way.
 */
@Composable
private fun ColumnScope.EnemPlacementStep(
    viewModel: MainViewModel,
    onBack: () -> Unit,
    onDone: (knownSubjectIds: List<String>) -> Unit,
    onSkip: () -> Unit,
) {
    val palette = obPalette
    val manifest by viewModel.manifest.collectAsState()
    var questions by remember {
        mutableStateOf<List<Pair<SubjectItem, QuestionItem>>?>(null)
    }
    var questionIndex by remember { mutableStateOf(0) }
    var selectedOption by remember { mutableStateOf<Int?>(null) }
    val knownSubjectIds = remember { mutableListOf<String>() }

    LaunchedEffect(manifest.subjects.size) {
        if (questions == null && manifest.subjects.isNotEmpty()) {
            questions = viewModel.loadPlacementQuestions(
                subjectsForPath(manifest, "enem"),
            )
        }
    }

    val loaded = questions
    StepHeader(step = 2, onBack = onBack)
    when {
        loaded == null -> {
            StepTitle(
                title = "Testar meus conhecimentos",
                subtitle = "Preparando o teste rápido...",
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center,
            ) {
                CircularProgressIndicator(color = palette.accent)
            }
            StepFooter(
                primaryLabel = "Continuar",
                primaryEnabled = false,
                onPrimary = {},
                onSkip = onSkip,
            )
        }
        loaded.isEmpty() -> {
            StepTitle(
                title = "Testar meus conhecimentos",
                subtitle = "As questões ainda estão sendo preparadas. " +
                    "Sua trilha começa do início e você pode testar depois, " +
                    "na prática e nos simulados.",
            )
            Spacer(modifier = Modifier.weight(1f))
            StepFooter(
                primaryLabel = "Continuar",
                primaryEnabled = true,
                onPrimary = { onDone(emptyList()) },
                onSkip = onSkip,
            )
        }
        else -> {
            val (subject, question) = loaded[questionIndex]
            StepTitle(
                title = "Testar meus conhecimentos",
                subtitle = "Questão ${questionIndex + 1} de ${loaded.size} · ${subject.name}",
            )
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                item(key = "question") {
                    Text(
                        text = question.question,
                        color = palette.ink,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.SemiBold,
                    )
                }
                items(question.options.indices.toList(), key = { it }) { optionIndex ->
                    val letter = ('A' + optionIndex).toString()
                    SelectCard(
                        icon = null,
                        title = "$letter) ${question.options[optionIndex]}",
                        subtitle = "",
                        selected = selectedOption == optionIndex,
                        onClick = { selectedOption = optionIndex },
                    )
                }
            }
            StepFooter(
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
                onSkip = onSkip,
            )
        }
    }
}

// ---- Shared approved-flow components ----

@Composable
private fun StepHeader(step: Int, onBack: () -> Unit) {
    val palette = obPalette
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 8.dp, end = 20.dp, top = 10.dp, bottom = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(onClick = onBack) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                contentDescription = "Voltar",
                tint = palette.ink,
            )
        }
        Box(
            modifier = Modifier
                .weight(1f)
                .height(5.dp)
                .clip(CircleShape)
                .background(palette.track),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(step / 5f)
                    .height(5.dp)
                    .clip(CircleShape)
                    .background(palette.accent),
            )
        }
        Spacer(modifier = Modifier.width(14.dp))
        Text(
            text = "Passo $step de 5",
            color = palette.muted,
            fontSize = 12.sp,
            maxLines = 1,
            softWrap = false,
        )
    }
}

@Composable
private fun StepTitle(title: String, subtitle: String?) {
    val palette = obPalette
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 10.dp),
    ) {
        Text(
            text = title,
            color = palette.ink,
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold,
        )
        if (!subtitle.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(5.dp))
            Text(
                text = subtitle,
                color = palette.muted,
                fontSize = 14.sp,
            )
        }
    }
}

@Composable
private fun StepFooter(
    primaryLabel: String,
    primaryEnabled: Boolean,
    onPrimary: () -> Unit,
    onSkip: () -> Unit,
) {
    val palette = obPalette
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        PrimaryButton(label = primaryLabel, enabled = primaryEnabled, onClick = onPrimary)
        TextButton(onClick = onSkip) {
            Text(
                text = "Pular por enquanto",
                color = palette.accent,
                fontSize = 14.sp,
                maxLines = 1,
                softWrap = false,
            )
        }
    }
}

@Composable
private fun PrimaryButton(label: String, enabled: Boolean, onClick: () -> Unit) {
    val palette = obPalette
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = palette.blue,
            contentColor = Color.White,
            disabledContainerColor = palette.blue.copy(alpha = 0.35f),
            disabledContentColor = Color.White,
        ),
    ) {
        Text(
            text = label,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1,
            softWrap = false,
        )
    }
}

@Composable
private fun IconChip(icon: ImageVector, small: Boolean = false) {
    val palette = obPalette
    Box(
        modifier = Modifier
            .size(if (small) 36.dp else 44.dp)
            .clip(RoundedCornerShape(if (small) 10.dp else 12.dp))
            .background(palette.iconChip),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = palette.accent,
            modifier = Modifier.size(if (small) 19.dp else 22.dp),
        )
    }
}

@Composable
private fun SelectionCircle(selected: Boolean) {
    val palette = obPalette
    if (selected) {
        Box(
            modifier = Modifier
                .size(26.dp)
                .clip(CircleShape)
                .background(palette.accent),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.Rounded.Check,
                contentDescription = "Selecionado",
                tint = palette.onAccent,
                modifier = Modifier.size(16.dp),
            )
        }
    } else {
        Box(
            modifier = Modifier
                .size(26.dp)
                .clip(CircleShape)
                .border(1.5.dp, palette.track, CircleShape),
        )
    }
}

@Composable
private fun SelectCard(
    icon: ImageVector?,
    title: String,
    subtitle: String,
    selected: Boolean,
    onClick: () -> Unit,
    statusChip: String? = null,
    statusChipBlue: Boolean = false,
) {
    val palette = obPalette
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(if (selected) palette.blueTint else palette.card)
            .border(
                width = if (selected) 1.5.dp else 1.dp,
                color = if (selected) palette.accent else palette.cardBorder,
                shape = RoundedCornerShape(16.dp),
            )
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (icon != null) {
            IconChip(icon)
            Spacer(modifier = Modifier.width(14.dp))
        }
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = title,
                    color = palette.ink,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.weight(1f, fill = false),
                )
                if (statusChip != null) {
                    Spacer(modifier = Modifier.width(10.dp))
                    StatusChip(text = statusChip, blue = statusChipBlue)
                }
            }
            if (subtitle.isNotBlank()) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    color = palette.muted,
                    fontSize = 13.sp,
                )
            }
        }
        Spacer(modifier = Modifier.width(12.dp))
        SelectionCircle(selected)
    }
}

@Composable
private fun DashedCard(
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    showIcon: Boolean = true,
) {
    val palette = obPalette
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(palette.card.copy(alpha = 0.55f))
            .drawBehind {
                drawRoundRect(
                    color = palette.accent,
                    cornerRadius = CornerRadius(16.dp.toPx(), 16.dp.toPx()),
                    style = Stroke(
                        width = 1.5.dp.toPx(),
                        pathEffect = PathEffect.dashPathEffect(
                            floatArrayOf(10f, 8f),
                            0f,
                        ),
                    ),
                )
            }
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (showIcon) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(palette.card),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Rounded.Tune,
                    contentDescription = null,
                    tint = palette.accent,
                    modifier = Modifier.size(22.dp),
                )
            }
            Spacer(modifier = Modifier.width(14.dp))
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                color = palette.accent,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                color = palette.muted,
                fontSize = 13.sp,
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Icon(
            imageVector = Icons.Rounded.ChevronRight,
            contentDescription = null,
            tint = palette.accent,
            modifier = Modifier.size(22.dp),
        )
    }
}

@Composable
private fun YearChip(label: String, selected: Boolean, onClick: () -> Unit) {
    val palette = obPalette
    Text(
        text = label,
        color = if (selected) Color.White else palette.ink,
        fontSize = 14.sp,
        fontWeight = FontWeight.Medium,
        maxLines = 1,
        softWrap = false,
        modifier = Modifier
            .clip(CircleShape)
            .background(if (selected) palette.blue else palette.card)
            .border(
                width = 1.dp,
                color = if (selected) Color.Transparent else palette.cardBorder,
                shape = CircleShape,
            )
            .clickable { onClick() }
            .padding(horizontal = 18.dp, vertical = 10.dp),
    )
}

@Composable
private fun StatusChip(text: String, blue: Boolean) {
    val palette = obPalette
    Text(
        text = text,
        color = if (blue) palette.accent else palette.muted,
        fontSize = 11.sp,
        fontWeight = FontWeight.Medium,
        maxLines = 1,
        softWrap = false,
        modifier = Modifier
            .clip(CircleShape)
            .background(if (blue) palette.iconChip else palette.chipGray)
            .padding(horizontal = 10.dp, vertical = 4.dp),
    )
}

@Composable
private fun SquareCheckbox(checked: Boolean) {
    val palette = obPalette
    Box(
        modifier = Modifier
            .size(24.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(if (checked) palette.blue else palette.checkboxUnchecked)
            .border(
                width = 1.5.dp,
                color = if (checked) palette.blue else palette.track,
                shape = RoundedCornerShape(6.dp),
            ),
        contentAlignment = Alignment.Center,
    ) {
        if (checked) {
            Icon(
                imageVector = Icons.Rounded.Check,
                contentDescription = "Pulada",
                tint = Color.White,
                modifier = Modifier.size(16.dp),
            )
        }
    }
}

@Composable
private fun SearchField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
) {
    val palette = obPalette
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(palette.card)
            .border(1.dp, palette.cardBorder, RoundedCornerShape(12.dp))
            .padding(horizontal = 14.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = Icons.Rounded.Search,
            contentDescription = null,
            tint = palette.muted,
            modifier = Modifier.size(20.dp),
        )
        Spacer(modifier = Modifier.width(10.dp))
        Box(modifier = Modifier.weight(1f)) {
            if (value.isEmpty()) {
                Text(
                    text = placeholder,
                    color = palette.muted,
                    fontSize = 14.sp,
                    maxLines = 1,
                    softWrap = false,
                )
            }
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                singleLine = true,
                textStyle = TextStyle(color = palette.ink, fontSize = 14.sp),
                cursorBrush = SolidColor(palette.cursor),
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}
