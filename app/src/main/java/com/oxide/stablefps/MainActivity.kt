
package com.oxide.stablefps

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private lateinit var monitor: DeviceMonitor
    private lateinit var optimizer: PerformanceOptimizer
    private lateinit var info: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        monitor = DeviceMonitor(this)
        optimizer = PerformanceOptimizer(this)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(24, 30, 24, 30)
        layout.gravity = Gravity.CENTER
        layout.setBackgroundColor(Color.rgb(15, 18, 25))

        val title = TextView(this)
        title.text = "OXIDE STABLE FPS"
        title.textSize = 28f
        title.gravity = Gravity.CENTER
        title.setTextColor(Color.WHITE)

        info = TextView(this)
        info.textSize = 17f
        info.setTextColor(Color.WHITE)
        info.gravity = Gravity.CENTER

        val refresh = Button(this)
        refresh.text = "ОБНОВИТЬ МОНИТОРИНГ"
        refresh.setOnClickListener {
            updateInfo()
        }

        val optimize = Button(this)
        optimize.text = "РЕКОМЕНДАЦИИ"
        optimize.setOnClickListener {
            info.text = optimizer.getRecommendations()
                .joinToString("\n\n")
        }

        layout.addView(title)
        layout.addView(info)
        layout.addView(refresh)
        layout.addView(optimize)

        val scroll = ScrollView(this)
        scroll.addView(layout)
        setContentView(scroll)

        updateInfo()
    }

    private fun updateInfo() {
        info.text = """
            МОНИТОРИНГ УСТРОЙСТВА

            ${monitor.getRamInfo()}

            ${monitor.getBatteryTemperature()}

            Цель: стабильные 45 FPS

            Мониторинг готов.
        """.trimIndent()
    }
}
