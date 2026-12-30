package com.mss.mimesis

import com.mss.mimesis.data.model.ContentManifest
import com.mss.mimesis.data.model.StudyPathChoice
import com.mss.mimesis.data.model.SubjectItem
import com.mss.mimesis.ui.components.isActivePracticeTrack
import com.mss.mimesis.ui.components.plannedSubjectsForPath
import com.mss.mimesis.ui.components.subjectsForChoice
import com.mss.mimesis.ui.components.subjectsForPath
import com.mss.mimesis.ui.screens.OnboardingObjectiveIds
import com.mss.mimesis.ui.screens.OpenEditalConcursoIds
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PathCardsTest {

    private fun subject(id: String, name: String, category: String) =
        SubjectItem(id = id, name = name, category = category)

    @Test
    fun subjectsForPathDeduplicatesById() {
        val manifest = ContentManifest(
            subjects = listOf(
                subject("cnh-mecanica-basica", "Mecânica Básica", "CNH"),
                subject("cnh-mecanica-basica", "Mecânica Básica", "CNH"),
                subject("cnh-legislacao-transito", "Legislação de Trânsito", "CNH"),
            ),
        )
        val subjects = subjectsForPath(manifest, "cnh")
        assertEquals(2, subjects.size)
        assertEquals(subjects.map { it.id }.toSet().size, subjects.size)
    }

    @Test
    fun plannedSubjectsDropOnesAlreadyInManifest() {
        // Content arrives via the remote manifest before an app update:
        // a planned subject that already exists for real must not be
        // listed again as coming soon.
        val manifest = ContentManifest(
            subjects = listOf(
                subject("medio-matematica", "Matemática", "Ensino Médio"),
                subject("medio-portugues", "Portugues", "Ensino Médio"),
            ),
        )
        val planned = plannedSubjectsForPath(manifest, "medio")
        assertFalse(planned.contains("Matemática"))
        assertFalse(planned.contains("Português"))
        assertTrue(planned.contains("Biologia"))
        assertEquals(planned.toSet().size, planned.size)
    }

    @Test
    fun plannedSubjectsEmptyForCompleteTrack() {
        val manifest = ContentManifest(
            subjects = listOf(
                subject("cnh-legislacao-transito", "Legislação de Trânsito", "CNH"),
                subject("cnh-direcao-defensiva", "Direção Defensiva", "CNH"),
                subject("cnh-primeiros-socorros", "Primeiros Socorros", "CNH"),
                subject("cnh-meio-ambiente-cidadania", "Meio Ambiente e Cidadania", "CNH"),
                subject("cnh-mecanica-basica", "Mecânica Básica", "CNH"),
            ),
        )
        assertEquals(5, subjectsForPath(manifest, "cnh").size)
        assertTrue(plannedSubjectsForPath(manifest, "cnh").isEmpty())
        assertFalse(plannedSubjectsForPath(manifest, "fundamental").isEmpty())
    }

    @Test
    fun materiasChoiceReturnsOnlySelectedIndividualSubjects() {
        val manifest = ContentManifest(
            subjects = listOf(
                subject("enem-matematica", "Matemática", "ENEM"),
                subject("enem-fisica", "Física", "ENEM"),
                subject("enem-biologia", "Biologia", "ENEM"),
                subject("cnh-legislacao-transito", "Legislação de Trânsito", "CNH"),
            ),
        )
        val choice = StudyPathChoice(
            pathId = "materias",
            selectedSubjectIds = listOf("enem-fisica", "cnh-legislacao-transito", "enem-fisica", "missing-id"),
        )
        val resolved = subjectsForChoice(manifest, choice)
        assertEquals(listOf("enem-fisica", "cnh-legislacao-transito"), resolved.map { it.id })
        assertEquals(
            listOf("enem-fisica", "cnh-legislacao-transito"),
            subjectsForPath(manifest, "materias", listOf(choice)).map { it.id },
        )
        assertTrue(choice.isActivePracticeTrack())
    }

    @Test
    fun legacyMateriasChoiceWithoutSelectionsFallsBackToAllSubjects() {
        val manifest = ContentManifest(
            subjects = listOf(
                subject("enem-matematica", "Matemática", "ENEM"),
                subject("cnh-legislacao-transito", "Legislação de Trânsito", "CNH"),
            ),
        )
        val legacyChoice = StudyPathChoice(pathId = "materias")
        assertEquals(2, subjectsForChoice(manifest, legacyChoice).size)
        assertFalse(legacyChoice.isActivePracticeTrack())
    }

    @Test
    fun onboardingObjectivesFollowApprovedOrder() {
        assertEquals(
            listOf("enem", "vestibular", "concursos", "ingles", "conhecimentos"),
            OnboardingObjectiveIds,
        )
        assertEquals(
            setOf("concursos-ibge-censo", "concursos-seedf"),
            OpenEditalConcursoIds,
        )
    }

    @Test
    fun concursosChoiceKeepsOnlySelectedConcursos() {
        val manifest = ContentManifest(
            subjects = listOf(
                subject("concursos-ibge-censo", "IBGE · Censo Agro", "Concursos"),
                subject("concursos-inss", "INSS", "Concursos"),
            ),
        )
        val choice = StudyPathChoice(
            pathId = "concursos",
            selectedSubjectIds = listOf("concursos-ibge-censo"),
        )
        assertEquals(
            listOf("concursos-ibge-censo"),
            subjectsForChoice(manifest, choice).map { it.id },
        )
    }
}
