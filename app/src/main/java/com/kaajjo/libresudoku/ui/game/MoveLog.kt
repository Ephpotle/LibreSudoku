package com.kaajjo.libresudoku.ui.game

import com.kaajjo.libresudoku.core.Cell
import com.kaajjo.libresudoku.core.Note
import kotlin.time.Duration

/**
 * Move-by-move record of a game, kept on the phone and included in backups, so the player can replay their own
 * games afterwards. Nothing here is shown or used during play.
 *
 * Format version 1: the header `1;`, then one entry per action that changed digits or notes, each ended by `;`:
 * `<active tenths> <timer tenths> <source> <change> <change> ...`
 * - active tenths: tenths of a second of active time (see SavedGame.activeSeconds), empty when unknown
 * - timer tenths: tenths of a second on the game timer
 * - source: one of [Source]
 * - change: `v<cell>=<digit>` digit set (0 = cleared), `+<cell>=<digit>` note added, `-<cell>=<digit>` note removed,
 *   where cell = row * size + column
 */
object MoveLog {
    const val VERSION = 1
    const val START = "$VERSION;"

    /** What caused an entry. */
    object Source {
        const val PLAYER = 'p'
        const val UNDO = 'u'
        const val REDO = 'r'
        const val HINT = 'h'
        const val ADVANCED_HINT = 'a'
        const val COMPUTED_NOTES = 'c'
        const val CLEAR_NOTES = 'x'
        const val RESTART = 'R'
        const val TRY_AGAIN = 't'
        const val OTHER = 'o'
    }

    /** One log entry for the change from the previous board and notes to the new ones, or null when nothing changed. */
    fun entry(
        active: Duration?,
        timer: Duration,
        source: Char,
        previousBoard: List<List<Cell>>,
        previousNotes: List<Note>,
        board: List<List<Cell>>,
        notes: List<Note>
    ): String? {
        val size = board.size
        val changes = mutableListOf<String>()
        board.forEachIndexed { row, cells ->
            cells.forEachIndexed { col, cell ->
                val before = previousBoard.getOrNull(row)?.getOrNull(col)?.value ?: 0
                if (before != cell.value) changes += "v${row * size + col}=${cell.value}"
            }
        }
        val before = previousNotes.toSet()
        val after = notes.toSet()
        val order = compareBy<Note>({ it.row }, { it.col }, { it.value })
        (after - before).sortedWith(order).forEach { changes += "+${it.row * size + it.col}=${it.value}" }
        (before - after).sortedWith(order).forEach { changes += "-${it.row * size + it.col}=${it.value}" }
        if (changes.isEmpty()) return null
        val activeText = active?.inWholeMilliseconds?.div(100)?.toString() ?: ""
        return "$activeText ${timer.inWholeMilliseconds / 100} $source ${changes.joinToString(" ")};"
    }
}
