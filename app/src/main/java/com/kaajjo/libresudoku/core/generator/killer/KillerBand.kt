package com.kaajjo.libresudoku.core.generator.killer

import com.kaajjo.libresudoku.core.qqwing.GameDifficulty
import com.kaajjo.libresudoku.core.qqwing.models.RatingMetadata

/**
 * "Our rating": a 1-5 band inside Extreme (Challenge) killer puzzles, from the stored effort score.
 *
 * The band is worked out when a game is shown, not stored, so a later score policy can bring its own
 * table and re-band old games without a migration. Cut points of [VERSION] are the quintiles of the
 * app's own 9x9 Extreme stock output, so each band holds about a fifth of puzzles.
 */
object KillerBand {
    const val VERSION = "killer-band-v1"

    /** Upper bounds of bands 1-4 for [KillerRatingPolicy.VERSION] scores; above the last is band 5. */
    private val CUTS_V1 = intArrayOf(3_925, 4_085, 4_460, 4_730)

    /**
     * Band from 1 to 5, or null when the puzzle has no rating to show: other levels, other grid sizes,
     * puzzles without a stored score, or scores from another policy.
     *
     * @param cells Number of cells in the grid.
     * @param difficulty Stored level of the puzzle.
     * @param metadata Stored rating, if any.
     */
    fun band(cells: Int, difficulty: GameDifficulty, metadata: RatingMetadata?): Int? {
        if (difficulty != GameDifficulty.Challenge || cells != 81) return null
        if (metadata?.scorePolicy != KillerRatingPolicy.VERSION) return null
        val score = metadata.effortScore ?: return null
        return 1 + CUTS_V1.count { score > it }
    }
}
