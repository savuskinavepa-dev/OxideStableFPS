package com.oxide.stablefps

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(24, 30, 24, 30)
        layout.setBackgroundColor(Color.rgb(15, 18, 25))

        val title = TextView(this)
        title.text = "OXIDE STABLE FPS"
        title.textSize = 28f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "GAME PERFORMANCE ASSISTANT"
        subtitle.textSize = 14f
        subtitle.setTextColor(Color.rgb(0, 220, 150))
        subtitle.gravity = Gravity.CENTER

        val status = TextView(this)
        status.text = "\nЦель: стабильные 45 FPS\n\nГотов к оптимизации!"
        status.textSize = 20f
        status.setTextColor(Color.WHITE)
        status.gravity = Gravity.CENTER

        val button = Button(this)
        button.text = "ОПТИМИЗИРОВАТЬ"

        button.setOnClickListener {
            status.text = """

                РЕКОМЕНДАЦИИ

                1. Включи игровой режим.

                2. Закрой фоновые приложения.

                3. Отключи энергосбережение.

                4. Уменьши графику в игре.

                5. Следи за температурой телефона.

                Примечание: приложение
                пока не изменяет FPS игры
                автоматически.
            """.trimIndent()
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(status)

        layout.addView(button)

        setContentView(layout)
    }
}
