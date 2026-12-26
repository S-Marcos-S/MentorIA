package com.mentoria.app

import com.mentoria.app.data.model.ContentManifest
import com.mentoria.app.data.model.SubjectItem
import com.mentoria.app.ui.components.plannedSubjectsForPath
import com.mentoria.app.ui.components.subjectsForPath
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
}
