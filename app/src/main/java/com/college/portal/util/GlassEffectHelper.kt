package com.college.portal.util

import android.view.View
import android.graphics.drawable.GradientDrawable

object GlassEffectHelper {
    fun applyCard(view: View, radius: Float = 18f) { view.background = GradientDrawable().apply { setColor(0xFFFFFFFF.toInt()); cornerRadius = radius; setStroke(1, 0xFFDCE4EC.toInt()) } }
}
