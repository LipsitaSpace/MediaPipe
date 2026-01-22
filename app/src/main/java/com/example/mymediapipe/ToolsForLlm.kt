package com.example.mymediapipe

object ToolsForLlm {

    fun getWeather(location: String): String {
        return "Cloudy, 56°F in $location"
    }

    fun getTime(timezone: String): String {
        return "7:00 PM $timezone"
    }
}