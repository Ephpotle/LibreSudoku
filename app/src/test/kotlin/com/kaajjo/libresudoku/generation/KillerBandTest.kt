package com.kaajjo.libresudoku.generation

import com.kaajjo.libresudoku.core.generator.killer.KillerBand
import com.kaajjo.libresudoku.core.generator.killer.KillerRatingPolicy
import com.kaajjo.libresudoku.core.generator.rating.LogicTier
import com.kaajjo.libresudoku.core.qqwing.GameDifficulty
import com.kaajjo.libresudoku.core.qqwing.models.RatingMetadata
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class KillerBandTest {
    private fun rating(score: Int?, policy: String? = KillerRatingPolicy.VERSION) = RatingMetadata(
        version = "test", tier = LogicTier.SINGLES, techniqueCounts = emptyMap(),
        effortScore = score, scorePolicy = policy
    )

    private fun band(score: Int?, policy: String? = KillerRatingPolicy.VERSION) =
        KillerBand.band(81, GameDifficulty.Challenge, rating(score, policy))

    @Test
    fun cutPoints_GiveBandsOneToFive() {
        assertEquals(1, band(2_801))
        assertEquals(1, band(3_925))
        assertEquals(2, band(3_926))
        assertEquals(2, band(4_085))
        assertEquals(3, band(4_086))
        assertEquals(3, band(4_460))
        assertEquals(4, band(4_461))
        assertEquals(4, band(4_730))
        assertEquals(5, band(4_731))
        assertEquals(5, band(9_000))
    }

    @Test
    fun noBand_WithoutAnExtremeKillerScore() {
        assertNull(band(null))
        assertNull(band(4_200, policy = "classic"))
        assertNull(band(4_200, policy = null))
        assertNull(KillerBand.band(81, GameDifficulty.Hard, rating(4_200)))
        assertNull(KillerBand.band(36, GameDifficulty.Challenge, rating(4_200)))
        assertNull(KillerBand.band(81, GameDifficulty.Challenge, null))
    }
}
