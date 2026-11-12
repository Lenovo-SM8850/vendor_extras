// SPDX-License-Identifier: Apache-2.0
package com.android.axion.blur

import android.graphics.RectF
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.unit.IntSize

class CornerRadii(val values: FloatArray) {
    constructor(radius: Float) : this(FloatArray(8) { radius })

    init {
        require(values.size == 8)
    }
}

data class AxBlurRegionCorners(val localPx: CornerRadii, val surfacePx: CornerRadii)

data class AxBlurRegionFrame(val rectPx: RectF, val corners: AxBlurRegionCorners, val alpha: Float)

class AxBlurRegion internal constructor(internal val provider: (IntSize) -> AxBlurRegionFrame)

@Composable
fun rememberAxBlurRegion(provider: (IntSize) -> AxBlurRegionFrame): AxBlurRegion {
    val current = rememberUpdatedState(provider)
    return remember { AxBlurRegion { current.value(it) } }
}
