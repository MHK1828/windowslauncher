package rocks.gorjan.gokixp.theme

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.GradientDrawable

/**
 * Optional Vista-inspired translucent surface palette.
 *
 * This is a styling foundation only: existing themes are unchanged until
 * their window, menu, and taskbar views explicitly opt in to these drawables.
 * Android view alpha provides translucency, not background blur.
 */
object AeroGlassStyle {
    enum class Surface { WINDOW, MENU, TASKBAR }

    fun background(context: Context, surface: Surface, dark: Boolean = false): GradientDrawable {
        val density = context.resources.displayMetrics.density
        val radiusDp = when (surface) {
            Surface.WINDOW -> 10f
            Surface.MENU -> 8f
            Surface.TASKBAR -> 0f
        }
        val top = if (dark) Color.argb(228, 31, 45, 64) else Color.argb(210, 145, 193, 229)
        val bottom = if (dark) Color.argb(238, 13, 24, 42) else Color.argb(222, 48, 105, 160)
        return GradientDrawable(
            GradientDrawable.Orientation.TOP_BOTTOM,
            intArrayOf(top, bottom)
        ).apply {
            cornerRadius = radiusDp * density
            setStroke((1f * density).toInt().coerceAtLeast(1),
                if (dark) Color.argb(150, 183, 211, 235)
                else Color.argb(190, 245, 251, 255))
        }
    }

    fun textColor(dark: Boolean): Int = if (dark) Color.WHITE else Color.rgb(12, 30, 51)
}
