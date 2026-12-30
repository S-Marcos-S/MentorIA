package com.mss.mimesis

import com.mss.mimesis.ui.navigation.InicioPage
import com.mss.mimesis.ui.navigation.PracticePage
import com.mss.mimesis.ui.navigation.ProgressPage
import com.mss.mimesis.ui.navigation.TabBackAction
import com.mss.mimesis.ui.navigation.TabBackStack
import com.mss.mimesis.ui.navigation.resolveTabBackAction
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class TabNavigationStateTest {

    @Test
    fun `root stack starts at root page with canPop false and id zero`() {
        val stack = TabBackStack.root<InicioPage>(InicioPage.Hub)

        assertEquals(InicioPage.Hub, stack.currentPage)
        assertEquals(0L, stack.current.id)
        assertFalse(stack.canPop)
        val (afterPop, removed) = stack.pop()
        assertEquals(stack, afterPop)
        assertNull(removed)
    }

    @Test
    fun `push assigns monotonic ids and ignores consecutive duplicate pages`() {
        val root = TabBackStack.root<InicioPage>(InicioPage.Hub)
        val track = root.push(InicioPage.Track("enem"))
        val dupTrack = track.push(InicioPage.Track("enem"))
        val subject = dupTrack.push(InicioPage.Subject("enem-biologia"))

        assertEquals(track, dupTrack)
        assertEquals(3, subject.entries.size)
        assertTrue(subject.canPop)
        assertTrue(track.current.id > root.current.id)
        assertTrue(subject.current.id > track.current.id)
        assertEquals(InicioPage.Subject("enem-biologia"), subject.currentPage)
    }

    @Test
    fun `pop returns previous entry with smaller id and reports removed entry`() {
        val stack = TabBackStack.root<InicioPage>(InicioPage.Hub)
            .push(InicioPage.EnglishHome)
            .push(InicioPage.EnglishBand("iniciantes"))
            .push(InicioPage.EnglishLevel(1))

        val (afterFirstPop, removedLevel) = stack.pop()
        assertEquals(InicioPage.EnglishLevel(1), removedLevel?.page)
        assertEquals(InicioPage.EnglishBand("iniciantes"), afterFirstPop.currentPage)
        assertTrue(afterFirstPop.current.id < stack.current.id)

        val (afterRootPop, removedRest) = afterFirstPop.popToRoot()
        assertEquals(InicioPage.Hub, afterRootPop.currentPage)
        assertFalse(afterRootPop.canPop)
        assertEquals(
            listOf(InicioPage.EnglishHome, InicioPage.EnglishBand("iniciantes")),
            removedRest.map { it.page },
        )
    }

    @Test
    fun `push after pop allocates fresh id so reopened screen starts clean`() {
        val pushed = TabBackStack.root<PracticePage>(PracticePage.Home)
            .push(PracticePage.AllSubjects)
        val firstId = pushed.current.id
        val (popped, _) = pushed.pop()
        val reopened = popped.push(PracticePage.AllSubjects)

        assertTrue(reopened.current.id > firstId)
        assertEquals(PracticePage.AllSubjects, reopened.currentPage)
    }

    @Test
    fun `resolveTabBackAction isolates each tab stack and exits only at Inicio root`() {
        assertEquals(
            TabBackAction.EXIT_APP,
            resolveTabBackAction(
                currentPage = 0,
                inicioCanPop = false,
                practiceCanPop = true,
                progressCanPop = true,
            ),
        )
        assertEquals(
            TabBackAction.POP_INICIO,
            resolveTabBackAction(
                currentPage = 0,
                inicioCanPop = true,
                practiceCanPop = false,
                progressCanPop = false,
            ),
        )
        assertEquals(
            TabBackAction.SCROLL_TO_INICIO,
            resolveTabBackAction(
                currentPage = 1,
                inicioCanPop = true,
                practiceCanPop = false,
                progressCanPop = true,
            ),
        )
        assertEquals(
            TabBackAction.POP_PRACTICE,
            resolveTabBackAction(
                currentPage = 1,
                inicioCanPop = true,
                practiceCanPop = true,
                progressCanPop = false,
            ),
        )
        assertEquals(
            TabBackAction.POP_PROGRESS,
            resolveTabBackAction(
                currentPage = 2,
                inicioCanPop = true,
                practiceCanPop = true,
                progressCanPop = true,
            ),
        )
        assertEquals(
            TabBackAction.SCROLL_TO_INICIO,
            resolveTabBackAction(
                currentPage = 2,
                inicioCanPop = false,
                practiceCanPop = true,
                progressCanPop = false,
            ),
        )
        assertEquals(
            TabBackAction.SCROLL_TO_INICIO,
            resolveTabBackAction(
                currentPage = 3,
                inicioCanPop = true,
                practiceCanPop = true,
                progressCanPop = true,
            ),
        )
    }

    @Test
    fun `progress stack pushes and pops review and offline cleanly`() {
        val stack = TabBackStack.root<ProgressPage>(ProgressPage.Home)
            .push(ProgressPage.Review)
            .push(ProgressPage.Offline)
        assertTrue(stack.canPop)
        assertEquals(ProgressPage.Offline, stack.currentPage)
        val (popped, removed) = stack.pop()
        assertEquals(ProgressPage.Offline, removed?.page)
        assertEquals(ProgressPage.Review, popped.currentPage)
    }
}
