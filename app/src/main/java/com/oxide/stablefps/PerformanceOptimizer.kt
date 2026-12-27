package com.oxide.stablefps

import android.content.Context
import android.os.PowerManager

class PerformanceOptimizer(private val context: Context) {

    fun getRecommendations(): List<String> {
        val recommendations = mutableListOf<String>()

        val powerManager =
            context.getSystemService(Context.POWER_SERVICE) as PowerManager

        if (powerManager.isPowerSaveMode) {
            recommendations.add(
                "Отключи энергосбережение телефона."
            )
        }

        recommendations.add(
            "Закрой ненужные приложения в фоне."
        )

        recommendations.add(
            "Установи низкую графику в Oxide Survival Island."
        )

        recommendations.add(
            "Не играй во время зарядки, если телефон сильно нагревается."
        )

        recommendations.add(
            "Оставь свободное место во внутренней памяти."
        )

        return recommendations
    }
}
