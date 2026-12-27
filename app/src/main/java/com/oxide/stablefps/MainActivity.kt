
package com.oxide.stablefps

import android.app.Activity
import android.os.Bundle
import android.graphics.*
import android.view.*
import android.widget.*
import android.content.Context
import kotlin.random.Random

class MainActivity : Activity() {

    private lateinit var monitor: DeviceMonitor
    private lateinit var optimizer: PerformanceOptimizer
    private lateinit var info: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        monitor = DeviceMonitor(this)
        optimizer = PerformanceOptimizer(this)

        val root = FrameLayout(this)
        root.setBackgroundColor(Color.rgb(5, 15, 38))

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(24, 40, 24, 40)

        val title = TextView(this)
        title.text = "❄ OXIDE STABLE FPS ❄"
        title.textSize = 27f
        title.gravity = Gravity.CENTER
        title.setTextColor(Color.CYAN)

        val subtitle = TextView(this)
        subtitle.text = "🎄 NEW YEAR EDITION 🎄"
        subtitle.textSize = 18f
        subtitle.gravity = Gravity.CENTER
        subtitle.setTextColor(Color.WHITE)

        info = TextView(this)
        info.textSize = 17f
        info.setTextColor(Color.WHITE)
        info.gravity = Gravity.CENTER
        info.setPadding(10, 35, 10, 35)

        val refresh = Button(this)
        refresh.text = "❄ ОБНОВИТЬ МОНИТОРИНГ"
        refresh.setOnClickListener { updateInfo() }

        val optimize = Button(this)
        optimize.text = "🎮 ОПТИМИЗАЦИЯ"
        optimize.setOnClickListener {
            info.text = optimizer.getRecommendations()
                .joinToString("\n\n")
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(info)
        layout.addView(refresh)
        layout.addView(optimize)

        val scroll = ScrollView(this)
        scroll.addView(layout)

        root.addView(scroll)

        val snow = SnowView(this)
        root.addView(
            snow,
            FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
        )

        setContentView(root)
        updateInfo()
    }

    private fun updateInfo() {
        info.text = """
            МОНИТОРИНГ УСТРОЙСТВА

            ${monitor.getRamInfo()}

            ${monitor.getBatteryTemperature()}

            🎯 Цель: 45 FPS

            ❄ Зимний режим активен!
        """.trimIndent()
    }

    class SnowView(context: Context) : View(context) {

        private data class Flake(
            var x: Float,
            var y: Float,
            var speed: Float,
            var size: Float
        )

        private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
        private val flakes = List(75) {
            Flake(
                Random.nextFloat(),
                Random.nextFloat(),
                1f + Random.nextFloat() * 4f,
                2f + Random.nextFloat() * 5f
            )
        }

        override fun onDraw(canvas: Canvas) {
            super.onDraw(canvas)

            for (flake in flakes) {
                paint.color = Color.WHITE
                paint.alpha = 100 + Random.nextInt(156)

                canvas.drawCircle(
                    flake.x * width,
                    flake.y * height,
                    flake.size,
                    paint
                )

                flake.y += flake.speed / height
                flake.x += 0.0005f

                if (flake.y > 1f) {
                    flake.y = 0f
                    flake.x = Random.nextFloat()
                }

                if (flake.x > 1f) {
                    flake.x = 0f
                }
            }

            postInvalidateDelayed(35)
        }
    }
}

