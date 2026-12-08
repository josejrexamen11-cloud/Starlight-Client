package net.kdt.pojavlaunch.mods

import android.content.Context
import androidx.core.content.edit

/** Modules that can be toggled from the Mod Menu and shown over the game. */
enum class ModModule(val key: String, val title: String, val summary: String) {
    FPS_COUNTER("fps_counter", "FPS Counter", "Shows the current frames per second"),
    FRAME_TIME("frame_time", "Frame Time", "Shows the average time spent per frame"),
    MEMORY("memory", "Memory Usage", "Shows Java heap usage and limit"),
    CLOCK("clock", "Clock", "Shows the current time")
}

/** Stores which Mod Menu modules are enabled. */
object ModMenu {
    private const val PREFS_NAME = "starlight_mod_menu"

    private fun prefs(context: Context) =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun isEnabled(context: Context, module: ModModule): Boolean =
        prefs(context).getBoolean(module.key, false)

    fun setEnabled(context: Context, module: ModModule, enabled: Boolean) {
        prefs(context).edit { putBoolean(module.key, enabled) }
    }

    fun enabledModules(context: Context): List<ModModule> =
        ModModule.values().filter { isEnabled(context, it) }
}
