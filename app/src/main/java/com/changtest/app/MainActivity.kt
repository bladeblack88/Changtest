package com.changtest.app

import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private data class Section(val title: String, val description: String)

    private val sections = listOf(
        Section("ТВ", "Интернет-трансляции телеканалов. Каталог и воспроизведение подключим по модели оригинального приложения."),
        Section("Радио", "Интернет-радиостанции: каталог, запуск потока и избранные станции."),
        Section("Музыка", "Музыкальные интернет-потоки и подборки."),
        Section("Видео", "Видеоконтент из сетевых источников."),
        Section("Избранное", "Сохранённые телеканалы, радиостанции и материалы."),
        Section("История", "Недавно запущенные интернет-потоки."),
        Section("Настройки", "Настройки воспроизведения и приложения.")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    private fun showHome() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 28, 24, 24)
        }
        root.addView(TextView(this).apply {
            text = "CHANGTEST"
            textSize = 13f
            letterSpacing = 0.18f
        })
        root.addView(TextView(this).apply {
            text = "Контент для поездок"
            textSize = 27f
            setPadding(0, 20, 0, 8)
        })
        root.addView(TextView(this).apply {
            text = "ТВ, радио, музыка и видео через интернет. Без голосового помощника и без подключения MAX."
            textSize = 15f
            setPadding(0, 0, 0, 22)
        })
        sections.forEach { section ->
            root.addView(Button(this).apply {
                text = section.title
                isAllCaps = false
                gravity = Gravity.START or Gravity.CENTER_VERTICAL
                setOnClickListener { showSection(section) }
            }, LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ))
        }
        root.addView(TextView(this).apply {
            text = "Сейчас это каркас интерфейса. Подключение интернет-каталога и плеера — следующий этап."
            textSize = 12f
            setPadding(0, 22, 0, 8)
        })
        setContentView(ScrollView(this).apply { addView(root) })
    }

    private fun showSection(section: Section) {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 28, 24, 24)
        }
        root.addView(Button(this).apply {
            text = "← Назад"
            isAllCaps = false
            setOnClickListener { showHome() }
        })
        root.addView(TextView(this).apply {
            text = section.title
            textSize = 27f
            setPadding(0, 24, 0, 12)
        })
        root.addView(TextView(this).apply {
            text = section.description
            textSize = 16f
        })
        setContentView(ScrollView(this).apply { addView(root) })
    }
}
