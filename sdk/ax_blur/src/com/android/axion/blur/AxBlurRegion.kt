// SPDX-License-Identifier: Apache-2.0
package com.android.axion.blur

import android.graphics.RectF
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.unit.IntSize
import com.android.internal.graphics.drawable.BackgroundBlurDrawable

class CornerRadii(val values: FloatArray) {
    constructor(radius: Float) : this(FloatArray(8) { radius })

    init {
        require(values.size == 8)
    }
}

data class AxBlurRegionCorners(val localPx: CornerRadii, val surfacePx: CornerRadii)

/**
 * One frame of a blur region. [material] is the glass SurfaceFlinger draws the region with, one of
 * the `BackgroundBlurDrawable.MATERIAL_*` values; the default is the plain blur.
 */
data class AxBlurRegionFrame(
    val rectPx: RectF,
    val corners: AxBlurRegionCorners,
    val alpha: Float,
    val material: Int = BackgroundBlurDrawable.MATERIAL_NONE,
)

class AxBlurRegion internal constructor(internal val provider: (IntSize) -> AxBlurRegionFrame)

@Composable
fun rememberAxBlurRegion(provider: (IntSize) -> AxBlurRegionFrame): AxBlurRegion {
    val current = rememberUpdatedState(provider)
    return remember { AxBlurRegion { current.value(it) } }
}
