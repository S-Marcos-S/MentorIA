package com.mss.mimesis.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.mss.mimesis.data.model.ContentManifest
import com.mss.mimesis.data.model.StudyPathChoice
import com.mss.mimesis.data.model.SubjectItem
import com.mss.mimesis.ui.theme.MentorIaThemeDefaults

/**
 * One study path shown on the home hub and in onboarding. The photo is a
 * bundled asset in assets/subjects/<imageId>.webp, shown on the right side
 * of the card, opposite to the title.
 */
data class StudyPath(
    val id: String,
    val title: String,
    val subtitle: String,
    val imageId: String,
)

val StudyPaths: List<StudyPath> = listOf(
    StudyPath("enem", "ENEM", "Trilha completa até a prova", "enem-interpretacao-redacao"),
    StudyPath("vestibular", "Vestibular", "Foco nas universidades que você quer", "enem-matematica"),
    StudyPath("conhecimentos", "Adquirir conhecimentos", "Aprender por curiosidade, no seu ritmo", "enem-literatura"),
    StudyPath("fundamental", "Ensino Fundamental", "Do 6º ao 9º ano", "ensino-fundamental"),
    StudyPath("medio", "Ensino Médio", "Do 1º ao 3º ano", "ensino-medio"),
    StudyPath("cnh", "CNH", "Prova teórica", "cnh"),
    StudyPath("concursos", "Concursos", "IBGE, Português e mais", "concursos-ibge-censo"),
    StudyPath("ingles", "Inglês", "Do zero à conversação", "enem-ingles"),
    StudyPath("materias", "Matérias", "Escolha suas matérias", "enem-matematica"),
)

fun studyPathById(pathId: String): StudyPath? = StudyPaths.firstOrNull { it.id == pathId }

/**
 * Subjects that already have content for a path. School tracks have no
 * lessons yet, so they return empty and the UI shows the planned subjects
 * in a coming-soon state instead of invented content. Deduplicated by id
 * so a subject never appears twice in a track list.
 */
fun subjectsForPath(manifest: ContentManifest, pathId: String): List<SubjectItem> =
    when (pathId) {
        "enem" -> manifest.subjects.filter { it.category.equals("ENEM", ignoreCase = true) }
        "cnh" -> manifest.subjects.filter { it.category.equals("CNH", ignoreCase = true) }
        "concursos" -> manifest.subjects.filter { it.category.equals("Concursos", ignoreCase = true) }
        "vestibular" -> manifest.subjects.filter { it.category.equals("Vestibular", ignoreCase = true) }
        "conhecimentos" -> manifest.subjects.filter {
            it.category.equals("Geral", ignoreCase = true) ||
                it.category.equals("Tecnologia", ignoreCase = true)
        }
        "fundamental" -> manifest.subjects.filter {
            it.category.equals("Ensino Fundamental", ignoreCase = true) ||
                it.category.equals("Fundamental", ignoreCase = true)
        }
        "medio" -> manifest.subjects.filter {
            it.category.equals("Ensino Médio", ignoreCase = true) ||
                it.category.equals("Médio", ignoreCase = true) ||
                it.category.equals("Medio", ignoreCase = true)
        }
        "materias" -> manifest.subjects
        else -> emptyList()
    }.distinctBy { it.id }

/**
 * Resolves the subjects belonging to a saved [StudyPathChoice]. When the
 * student picked individual subjects (free "materias", specific concursos),
 * returns only those; an empty selection falls back to the whole path.
 */
fun subjectsForChoice(manifest: ContentManifest, choice: StudyPathChoice): List<SubjectItem> {
    if (choice.selectedSubjectIds.isNotEmpty()) {
        val byId = manifest.subjects.associateBy { it.id }
        return choice.selectedSubjectIds.distinct().mapNotNull { byId[it] }
    }
    return subjectsForPath(manifest, choice.pathId)
}

/**
 * Resolves subjects for [pathId] taking the student's saved [choices] into
 * account (filtering "materias" to selected subjects when present).
 */
fun subjectsForPath(
    manifest: ContentManifest,
    pathId: String,
    choices: List<StudyPathChoice>,
): List<SubjectItem> {
    val choice = choices.firstOrNull { it.pathId == pathId }
    return if (choice != null) {
        subjectsForChoice(manifest, choice)
    } else {
        subjectsForPath(manifest, pathId)
    }
}

/**
 * Returns whether [choice] should be treated as an active practice/progress
 * track: every non-"materias" track is active, and "materias" is active once
 * at least one individual subject has been selected.
 */
fun StudyPathChoice.isActivePracticeTrack(): Boolean =
    pathId != "materias" || selectedSubjectIds.isNotEmpty()

/**
 * Planned subjects for tracks whose content does not exist yet. Content
 * reaches the app through the remote manifest before an app update, so a
 * planned subject that already exists as a real subject in the manifest
 * is dropped here — otherwise the track would list it twice, once with
 * lessons and once as "Em breve" (this happened with the CNH track).
 */
fun plannedSubjectsForPath(manifest: ContentManifest, pathId: String): List<String> {
    val realNames = subjectsForPath(manifest, pathId)
        .map { normalizeSubjectName(it.name) }
        .toSet()
    return plannedSubjectNames(pathId)
        .filter { normalizeSubjectName(it) !in realNames }
}

private fun normalizeSubjectName(name: String): String =
    java.text.Normalizer.normalize(name.trim().lowercase(), java.text.Normalizer.Form.NFD)
        .replace(Regex("\\p{Mn}+"), "")

private fun plannedSubjectNames(pathId: String): List<String> = when (pathId) {
    "fundamental" -> listOf(
        "Português", "Matemática", "Ciências", "História",
        "Geografia", "Inglês", "Arte", "Educação Física",
    )
    "medio" -> listOf(
        "Matemática", "Português", "Biologia", "Física", "Química", "História",
        "Geografia", "Inglês", "Filosofia", "Sociologia", "Literatura", "Redação",
    )
    else -> emptyList()
}

/** School grades for the by-grade view of the school tracks. */
fun gradesForPath(pathId: String): List<String> = when (pathId) {
    "fundamental" -> listOf("6º ano", "7º ano", "8º ano", "9º ano")
    "medio" -> listOf("1º ano", "2º ano", "3º ano")
    else -> emptyList()
}

// Subjects with a realistic cover photo bundled in assets/subjects/<id>.webp.
val SubjectImageIds: Set<String> = setOf(
    "cnh-direcao-defensiva",
    "cnh-legislacao-transito",
    "cnh-mecanica-basica",
    "cnh-meio-ambiente-cidadania",
    "cnh-primeiros-socorros",
    "concursos-aulas-em-voz",
    "concursos-ibge-censo",
    "enem-biologia",
    "enem-filosofia",
    "enem-fisica",
    "enem-geografia",
    "enem-gramatica",
    "enem-historia-brasil",
    "enem-historia-geral",
    "enem-ingles",
    "enem-interpretacao-redacao",
    "enem-literatura",
    "enem-matematica",
    "enem-quimica",
    "enem-sociologia",
    "portugues-questoes",
)

/**
 * Uniform card with title and subtitle on the left and a realistic photo
 * strip on the right, fading into the card background. Used by the hub,
 * track screens, and onboarding so every path looks the same size.
 */
@Composable
fun PhotoPathCard(
    title: String,
    subtitle: String,
    imageId: String?,
    modifier: Modifier = Modifier,
    selected: Boolean = false,
    trailingBadge: @Composable (() -> Unit)? = null,
    progressFraction: Float? = null,
    progressLabel: String? = null,
    nextLessonLabel: String? = null,
    onClick: (() -> Unit)? = null,
) {
    val extended = MentorIaThemeDefaults.extended
    EditorialCard(
        modifier = modifier.fillMaxWidth(),
        borderColor = if (selected) MaterialTheme.colorScheme.primary else extended.cardBorder,
        borderWidth = if (selected) 1.5.dp else 1.dp,
        onClick = onClick,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 18.dp, top = 16.dp, bottom = 16.dp, end = 14.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f, fill = false),
                    )
                    trailingBadge?.invoke()
                }
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (progressFraction != null || progressLabel != null ||
                    nextLessonLabel != null
                ) {
                    Spacer(modifier = Modifier.height(10.dp))
                    if (progressLabel != null) {
                        Text(
                            text = progressLabel,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                    }
                    if (progressFraction != null) {
                        LinearProgressIndicator(
                            progress = { progressFraction.coerceIn(0f, 1f) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(4.dp)
                                .clip(CircleShape),
                            color = MaterialTheme.colorScheme.primary,
                            trackColor = extended.cardBorder,
                            strokeCap = StrokeCap.Round,
                        )
                    }
                    if (nextLessonLabel != null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = nextLessonLabel,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
            if (imageId != null) {
                Box(
                    modifier = Modifier
                        .width(88.dp)
                        .fillMaxHeight(),
                ) {
                    AsyncImage(
                        model = "file:///android_asset/subjects/$imageId.webp",
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize(),
                    )
                    // Fade the photo into the card background on its left edge.
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.horizontalGradient(
                                    colorStops = arrayOf(
                                        0f to extended.cardBackground,
                                        0.55f to Color.Transparent,
                                    ),
                                ),
                            ),
                    )
                }
            }
        }
    }
}

/** Subject card with the same photo treatment, used in subject lists. */
@Composable
fun SubjectPhotoCard(
    subject: SubjectItem,
    hasNew: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val statsLine = buildString {
        append("${subject.lessonCount} aulas")
        if (subject.flashcardCount > 0) {
            append(" · ${formatCompactCount(subject.flashcardCount)} cards")
        } else if (subject.questionCount > 0) {
            append(" · ${subject.questionCount} questões")
        }
    }
    PhotoPathCard(
        title = subject.name,
        subtitle = statsLine,
        imageId = subject.id.takeIf { it in SubjectImageIds },
        modifier = modifier,
        trailingBadge = if (hasNew) ({ NovaBadge() }) else null,
        onClick = onClick,
    )
}
