
package com.oxide.stablefps

import android.app.Activity
import android.os.Bundle
import android.os.PowerManager
import android.app.ActivityManager
import android.content.Context
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button

class MainActivity : Activity() {

    private lateinit var info: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 30, 24, 30)
            setBackgroundColor(Color.rgb(10, 14, 24))
        }

        val title = TextView(this).apply {
            text = "OXIDE STABLE FPS"
            textSize = 27f
            gravity = Gravity.CENTER
            setTextColor(Color.CYAN)
        }

        root.addView(title)

        val subtitle = TextView(this).apply {
            text = "SURVIVAL ISLAND EDITION"
            textSize = 13f
            gravity = Gravity.CENTER
            setTextColor(Color.LTGRAY)
        }

        root.addView(subtitle)

        info = TextView(this).apply {
            textSize = 17f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            setPadding(10, 35, 10, 35)
        }

        root.addView(info)

        val refresh = Button(this).apply {
            text = "ОБНОВИТЬ МОНИТОРИНГ"
            setOnClickListener { updateInfo() }
        }

        root.addView(refresh)

        val game = Button(this).apply {
            text = "ЗАПУСТИТЬ OXIDE"
            setOnClickListener {
                val intent = packageManager
                    .getLaunchIntentForPackage(
                        "com.catsbit.oxidesurvivalisland"
                    )

                if (intent != null) {
                    startActivity(intent)
                } else {
                    info.text = "Не удалось найти игру. Запусти её вручную."
                }
            }
        }

        root.addView(game)

        val note = TextView(this).apply {
            text = "NO ROOT • STABLE PERFORMANCE"
            textSize = 12f
            gravity = Gravity.CENTER
            setTextColor(Color.GRAY)
            setPadding(5, 30, 5, 5)
        }

        root.addView(note)

        setContentView(root)
        updateInfo()
    }

    private fun updateInfo() {
        val manager = getSystemService(
            Context.ACTIVITY_SERVICE
        ) as ActivityManager

        val memory = ActivityManager.MemoryInfo()
        manager.getMemoryInfo(memory)

        val used = (memory.totalMem - memory.availMem) /
                (1024 * 1024)

        val total = memory.totalMem / (1024 * 1024)

        val power = getSystemService(
            Context.POWER_SERVICE
        ) as PowerManager

        val thermal = if (android.os.Build.VERSION.SDK_INT >= 29) {
            when (power.currentThermalStatus) {
                0 -> "НОРМАЛЬНАЯ"
                1 -> "ЛЁГКИЙ НАГРЕВ"
                2 -> "УМЕРЕННЫЙ НАГРЕВ"
                3 -> "СИЛЬНЫЙ НАГРЕВ"
                4 -> "КРИТИЧЕСКИЙ"
                else -> "НЕИЗВЕСТНО"
            }
        } else {
            "НЕДОСТУПНО"
        }

        info.text = """
            DEVICE MONITOR

            RAM: $used MB / $total MB

            THERMAL STATUS:
            $thermal

            POWER SAVER:
            ${if (power.isPowerSaveMode) "ON" else "OFF"}

            MONITOR STATUS: ACTIVE
        """.trimIndent()
    }
}
