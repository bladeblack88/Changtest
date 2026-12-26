package com.changtest.app

import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var page: LinearLayout
    private lateinit var title: TextView
    private lateinit var description: TextView

    private data class Section(
        val name: String,
        val summary: String,
        val status: String
    )

    private val sections = listOf(
        Section("Главная", "Changtest — отдельный помощник для Changan UNI-S. Здесь будет сводка состояния и быстрый доступ к разделам.", "Макет"),
        Section("Голосовой помощник", "План: кнопка записи, распознавание речи, обработка локальных команд и озвучивание ответов. Микрофон пока не используется.", "Не подключено"),
        Section("Топливо", "План: журнал заправок, литры, цена за литр, пробег, история и расчёт среднего расхода. Пока только экран-заготовка.", "Не подключено"),
        Section("Климат", "План: отображение параметров климата и пользовательские сценарии. Команды автомобилю не отправляются.", "Не подключено"),
        Section("Автомобиль", "План: безопасное чтение доступных данных автомобиля и диагностика после изучения протокола и разрешений.", "Не подключено"),
        Section("Погода", "План: отдельный экран прогноза погоды. Источник данных и разрешение геолокации будут добавлены отдельно.", "Не подключено"),
        Section("Настройки", "Здесь появятся настройки приложения, разрешения, журнал событий и информация о версии.", "Макет")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showSection(sections.first())
    }

    private fun showSection(section: Section) {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 24, 24, 24)
        }

        val brand = TextView(this).apply {
            text = "CHANGTEST"
            textSize = 13f
            letterSpacing = 0.18f
            setTypeface(typeface, Typeface.BOLD)
        }
        root.addView(brand)

        title = TextView(this).apply {
            text = section.name
            textSize = 28f
            setTypeface(typeface, Typeface.BOLD)
            setPadding(0, 20, 0, 8)
        }
        root.addView(title)

        val status = TextView(this).apply {
            text = section.status
            textSize = 12f
            setPadding(0, 0, 0, 18)
        }
        root.addView(status)

        description = TextView(this).apply {
            text = section.summary
            textSize = 16f
            setPadding(0, 0, 0, 24)
        }
        root.addView(description)

        val navTitle = TextView(this).apply {
            text = "РАЗДЕЛЫ"
            textSize = 12f
            setTypeface(typeface, Typeface.BOLD)
            setPadding(0, 8, 0, 8)
        }
        root.addView(navTitle)

        sections.forEach { item ->
            val button = Button(this).apply {
                text = item.name
                isAllCaps = false
                gravity = Gravity.START or Gravity.CENTER_VERTICAL
                setOnClickListener { showSection(item) }
            }
            root.addView(button, LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ))
        }

        val note = TextView(this).apply {
            text = "Тестовая основа Changtest · функции автомобиля отключены"
            textSize = 12f
            setPadding(0, 24, 0, 8)
        }
        root.addView(note)

        val scroll = ScrollView(this).apply { addView(root) }
        setContentView(scroll)
    }
}
