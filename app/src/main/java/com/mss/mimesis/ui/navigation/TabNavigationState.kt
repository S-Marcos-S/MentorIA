package com.mss.mimesis.ui.navigation

internal sealed interface InicioPage {
    data object Hub : InicioPage
    data class Track(val pathId: String) : InicioPage
    data class Subject(val subjectId: String) : InicioPage
    data object EnglishHome : InicioPage
    data class EnglishBand(val bandId: String) : InicioPage
    data class EnglishLevel(val levelNumber: Int) : InicioPage
    data object EnglishReview : InicioPage
    data object EnglishRoutine : InicioPage
    data object Routine : InicioPage
}

internal sealed interface PracticePage {
    data object Home : PracticePage
    data object AllSubjects : PracticePage
    data class Subject(val subjectId: String) : PracticePage
    data object Review : PracticePage
    data object Offline : PracticePage
}

internal sealed interface ProgressPage {
    data object Home : ProgressPage
    data object Review : ProgressPage
    data object Offline : ProgressPage
}

internal data class TabStackEntry<T>(
    val id: Long,
    val page: T,
)

/**
 * Immutable navigation stack for a bottom-bar tab hosted inside the top-level
 * HorizontalPager. Each pushed entry receives a monotonically increasing [id]
 * so AnimatedContent can determine forward vs. back transitions directly from
 * entry IDs and SaveableStateHolder can preserve ancestor scroll positions.
 */
internal data class TabBackStack<T>(
    val entries: List<TabStackEntry<T>>,
    val nextId: Long = 1L,
) {
    init {
        require(entries.isNotEmpty()) { "TabBackStack must contain at least one root entry." }
    }

    val current: TabStackEntry<T> get() = entries.last()
    val currentPage: T get() = current.page
    val canPop: Boolean get() = entries.size > 1

    fun push(page: T): TabBackStack<T> {
        if (current.page == page) return this
        return copy(
            entries = entries + TabStackEntry(id = nextId, page = page),
            nextId = nextId + 1L,
        )
    }

    fun pop(): Pair<TabBackStack<T>, TabStackEntry<T>?> {
        if (!canPop) return this to null
        val removed = entries.last()
        return copy(entries = entries.dropLast(1)) to removed
    }

    fun popToRoot(): Pair<TabBackStack<T>, List<TabStackEntry<T>>> {
        if (!canPop) return this to emptyList()
        val removed = entries.drop(1)
        return copy(entries = entries.take(1)) to removed
    }

    companion object {
        fun <T> root(page: T): TabBackStack<T> = TabBackStack(
            entries = listOf(TabStackEntry(id = 0L, page = page)),
            nextId = 1L,
        )
    }
}

internal enum class TabBackAction {
    EXIT_APP,
    POP_INICIO,
    POP_PRACTICE,
    POP_PROGRESS,
    SCROLL_TO_INICIO,
}

/**
 * Pure decision function for system back handling while the 4-tab pager is active.
 * Assumes in-screen sub-modes (such as PracticeScreen sessions) intercept back
 * first when their own tab is active.
 */
internal fun resolveTabBackAction(
    currentPage: Int,
    inicioCanPop: Boolean,
    practiceCanPop: Boolean,
    progressCanPop: Boolean,
): TabBackAction = when (currentPage) {
    0 -> if (inicioCanPop) TabBackAction.POP_INICIO else TabBackAction.EXIT_APP
    1 -> if (practiceCanPop) TabBackAction.POP_PRACTICE else TabBackAction.SCROLL_TO_INICIO
    2 -> if (progressCanPop) TabBackAction.POP_PROGRESS else TabBackAction.SCROLL_TO_INICIO
    else -> TabBackAction.SCROLL_TO_INICIO
}
