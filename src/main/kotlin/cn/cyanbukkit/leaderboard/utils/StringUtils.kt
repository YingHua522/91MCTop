package cn.cyanbukkit.leaderboard.utils

import cn.cyanbukkit.leaderboard.cyanlib.launcher.CyanPluginLauncher.cyanPlugin

object StringUtils {

    fun padStringToLength(inputString: String): String {
        val currentLength = calculateLength(inputString)
        val targetLength = cyanPlugin.config.getInt("Holograms.targetLength")
        val intervalCount = targetLength - currentLength

        return if (intervalCount <= 0) {
            inputString
        } else {
            val padding = " ".repeat(intervalCount)
            inputString.replace("%interval%", padding)
        }
    }

    fun calculateLength(inputString: String): Int {
        var skipNextChar = false
        var length = 0

        for (c in inputString) {
            when {
                skipNextChar -> skipNextChar = false
                c == '§' -> skipNextChar = true
                else -> length++
            }
        }
        return length
    }

}