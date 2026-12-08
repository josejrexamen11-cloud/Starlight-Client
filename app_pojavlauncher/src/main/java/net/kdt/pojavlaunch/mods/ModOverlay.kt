package net.kdt.pojavlaunch.mods

import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.util.TypedValue
import android.view.Choreographer
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.TextView
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Draws the enabled Mod Menu modules as a small HUD over the game.
 * FPS and frame time are measured with Choreographer, so they reflect how often
 * the window is presenting new frames.
 */
class ModOverlay(private val activity: Activity) {

    private val textView = TextView(activity).apply {
        setTextColor(Color.WHITE)
        setBackgroundColor(0x88000000.toInt())
        typeface = Typeface.MONOSPACE
        setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f)
        setPadding(16, 8, 16, 8)
        visibility = View.GONE
    }

    private val choreographer = Choreographer.getInstance()
    private val clockFormat = SimpleDateFormat("HH:mm:ss", Locale.US)

    private var running = false
    private var frameCount = 0
    private var windowStartNanos = 0L
    private var lastFrameNanos = 0L
    private var fps = 0.0
    private var frameTimeMs = 0.0
    private var lastRefreshMs = 0L

    private val frameCallback = object : Choreographer.FrameCallback {
        override fun doFrame(frameTimeNanos: Long) {
            if (!running) return

            frameCount++
            if (lastFrameNanos != 0L) {
                frameTimeMs = (frameTimeNanos - lastFrameNanos) / 1_000_000.0
            }
            lastFrameNanos = frameTimeNanos
            if (windowStartNanos == 0L) windowStartNanos = frameTimeNanos

            val elapsedNanos = frameTimeNanos - windowStartNanos
            if (elapsedNanos >= 1_000_000_000L) {
                fps = frameCount * 1_000_000_000.0 / elapsedNanos
                frameCount = 0
                windowStartNanos = frameTimeNanos
            }

            // Refresh the text roughly once a second, re-reading which modules are enabled.
            val nowMs = System.currentTimeMillis()
            if (nowMs - lastRefreshMs >= 1000L) {
                lastRefreshMs = nowMs
                refreshText()
            }

            choreographer.postFrameCallback(this)
        }
    }

    /** Adds the HUD to the activity's content view. Call once after the layout is set. */
    fun attach() {
        val content = activity.findViewById<ViewGroup>(android.R.id.content) ?: return
        if (textView.parent == null) {
            content.addView(
                textView,
                FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.WRAP_CONTENT,
                    FrameLayout.LayoutParams.WRAP_CONTENT,
                    Gravity.TOP or Gravity.START
                )
            )
        }
    }

    fun start() {
        if (running) return
        running = true
        lastFrameNanos = 0L
        windowStartNanos = 0L
        frameCount = 0
        refreshText()
        choreographer.postFrameCallback(frameCallback)
    }

    fun stop() {
        running = false
        choreographer.removeFrameCallback(frameCallback)
    }

    private fun refreshText() {
        val modules = ModMenu.enabledModules(activity)
        if (modules.isEmpty()) {
            textView.visibility = View.GONE
            return
        }

        val lines = modules.map { module ->
            when (module) {
                ModModule.FPS_COUNTER -> "FPS: ${"%.0f".format(fps)}"
                ModModule.FRAME_TIME -> "Frame: ${"%.1f".format(frameTimeMs)} ms"
                ModModule.MEMORY -> {
                    val runtime = Runtime.getRuntime()
                    val usedMb = (runtime.totalMemory() - runtime.freeMemory()) / (1024 * 1024)
                    val maxMb = runtime.maxMemory() / (1024 * 1024)
                    "RAM: $usedMb / $maxMb MB"
                }
                ModModule.CLOCK -> clockFormat.format(Date())
            }
        }

        textView.text = lines.joinToString("\n")
        textView.visibility = View.VISIBLE
    }
}
