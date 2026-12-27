
package com.oxide.stablefps

import android.app.Activity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.Build
import android.os.PowerManager
import android.graphics.*
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.*
import kotlin.random.Random

class MainActivity : Activity() {

    private lateinit var info: TextView
    private lateinit var snow: SnowView
    private val handler = Handler(Looper.getMainLooper())
    private val monitor by lazy { DeviceMonitor(this) }

    private val updateTask = object : Runnable {
        override fun run() {
            updateInfo()
            handler.postDelayed(this, 5000)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(8, 18, 42)
        window.navigationBarColor = Color.rgb(8, 18, 42)

        val root = FrameLayout(this)
        root.setBackgroundColor(Color.rgb(8, 18, 42))

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(22, 45, 22, 20)
        }

        val title = TextView(this).apply {
            text = "❄ OXIDE STABLE FPS ❄"
            textSize = 25f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            typeface = Typeface.DEFAULT_BOLD
        }

        val subtitle = TextView(this).apply {
            text = "🎄 NEW YEAR EDITION 🎄"
            textSize = 16f
            setTextColor(Color.rgb(120, 220, 255))
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 35)
        }

        info = TextView(this).apply {
            textSize = 18f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(18, 25, 18, 25)
            background = GradientDrawable().apply {
                setColor(Color.argb(205, 20, 40, 75))
                cornerRadius = 24f
                setStroke(2, Color.rgb(70, 150, 210))
            }
        }

        val note = TextView(this).apply {
            text = "МОНИТОРИНГ УСТРОЙСТВА"
            textSize = 13f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 25, 0, 0)
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(
            info,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        )
        layout.addView(note)

        root.addView(layout)

        snow = SnowView(this)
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
        val power = getSystemService(POWER_SERVICE) as PowerManager

        val thermal = if (Build.VERSION.SDK_INT >= 29) {
            when (power.currentThermalStatus) {
                PowerManager.THERMAL_STATUS_NONE -> "Нормальное"
                PowerManager.THERMAL_STATUS_LIGHT -> "Небольшой нагрев"
                PowerManager.THERMAL_STATUS_MODERATE -> "Умеренный нагрев"
                PowerManager.THERMAL_STATUS_SEVERE -> "Сильный нагрев"
                PowerManager.THERMAL_STATUS_CRITICAL -> "Критический нагрев"
                else -> "Очень высокий нагрев"
            }
        } else {
            "Недоступно"
        }

        info.text =
            "📊 ПАМЯТЬ\n${monitor.getRamInfo()}\n\n" +
            "🌡 ТЕМПЕРАТУРА БАТАРЕИ\n${monitor.getBatteryTemperature()}\n\n" +
            "🔥 ТЕПЛОВОЕ СОСТОЯНИЕ\n$thermal\n\n" +
            "🔋 ЭНЕРГОСБЕРЕЖЕНИЕ\n" +
            if (power.isPowerSaveMode) "Включено" else "Выключено"
    }

    override fun onResume() {
        super.onResume()
        handler.post(updateTask)
        snow.startSnow()
    }

    override fun onPause() {
        super.onPause()
        handler.removeCallbacks(updateTask)
        snow.stopSnow()
    }

    private class SnowView(context: android.content.Context) :
        View(context) {

        private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
        private val random = Random(System.currentTimeMillis())
        private val count = 45

        private val flakes = Array(count) {
            Flake(
                random.nextFloat(),
                random.nextFloat(),
                1.5f + random.nextFloat() * 3f,
                1f + random.nextFloat() * 2f
            )
        }

        private var running = false

        fun startSnow() {
            running = true
            invalidate()
        }

        fun stopSnow() {
            running = false
            removeCallbacks(null)
        }

        override fun onDraw(canvas: Canvas) {
            super.onDraw(canvas)

            paint.color = Color.WHITE
            paint.alpha = 210

            flakes.forEach { flake ->
                val x = flake.x * width
                val y = flake.y * height

                canvas.drawCircle(
                    x, y, flake.radius, paint
                )

                if (running) {
                    flake.y += flake.speed / height.coerceAtLeast(1)
                    flake.x += 0.0004f

                    if (flake.y > 1f) {
                        flake.y = 0f
                        flake.x = random.nextFloat()
                    }

                    if (flake.x > 1f) flake.x = 0f
                }
            }

            if (running) {
                postInvalidateDelayed(65)
            }
        }

        private data class Flake(
            var x: Float,
            var y: Float,
            val radius: Float,
            val speed: Float
        )
    }
}
