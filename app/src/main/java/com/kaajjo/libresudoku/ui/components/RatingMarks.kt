package com.kaajjo.libresudoku.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.kaajjo.libresudoku.R

/**
 * "Our rating" as five printed dots, [band] of them filled. Drawn in the current content colour
 * (graphite on paper), never in ink, which stays for the player's own digits.
 */
@Composable
fun RatingMarks(
    band: Int,
    modifier: Modifier = Modifier,
    dot: Dp = 5.dp,
    gap: Dp = 3.dp
) {
    val color = LocalContentColor.current
    val description = stringResource(R.string.our_rating_description, band)
    Canvas(
        modifier = modifier
            .size(width = dot * 5 + gap * 4, height = dot)
            .semantics { contentDescription = description }
    ) {
        val r = dot.toPx() / 2
        val step = (dot + gap).toPx()
        val ring = 1.dp.toPx()
        repeat(5) { i ->
            val center = Offset(r + i * step, size.height / 2)
            if (i < band) {
                drawCircle(color, radius = r, center = center)
            } else {
                drawCircle(color.copy(alpha = 0.45f), radius = r - ring / 2, center = center, style = Stroke(ring))
            }
        }
    }
}

/** Body of the sheet the Extreme pill opens. */
@Composable
fun OurRatingSheetContent(band: Int, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(start = 24.dp, end = 24.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(stringResource(R.string.our_rating), style = MaterialTheme.typography.titleLarge)
            RatingMarks(band = band, dot = 10.dp, gap = 5.dp)
            Text(
                stringResource(R.string.our_rating_of_five, band),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Text(stringResource(R.string.our_rating_body), style = MaterialTheme.typography.bodyLarge)
        Text(
            stringResource(R.string.our_rating_note),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
