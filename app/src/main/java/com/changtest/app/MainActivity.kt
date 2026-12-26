package com.changtest.app

import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private data class Tab(val title: String, val subtitle: String)

    // Media areas confirmed by the original APK's class/resource inventory.
    private val tabs = listOf(
        Tab("ТВ", "Интернет-телевидение"),
        Tab("Радио", "Интернет-радиостанции"),
        Tab("Подкасты", "Подкасты"),
        Tab("Музыка", "Музыкальный сервис")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showCatalog(tabs.first())
    }

    private fun showCatalog(tab: Tab) {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 24, 22, 20)
        }
        root.addView(TextView(this).apply {
            text = "CHANGTEST"
            textSize = 12f
            letterSpacing = 0.18f
            setTypeface(typeface, Typeface.BOLD)
        })
        root.addView(TextView(this).apply {
            text = tab.title
            textSize = 28f
            setTypeface(typeface, Typeface.BOLD)
            setPadding(0, 20, 0, 2)
        })
        root.addView(TextView(this).apply {
            text = tab.subtitle
            textSize = 14f
            setPadding(0, 0, 0, 18)
        })

        val nav = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
        }
        tabs.forEach { item ->
            nav.addView(Button(this).apply {
                text = item.title
                isAllCaps = false
                textSize = 11f
                setOnClickListener { showCatalog(item) }
            }, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
        }
        root.addView(nav)

        root.addView(TextView(this).apply {
            text = "Интернет-каталог"
            textSize = 18f
            setTypeface(typeface, Typeface.BOLD)
            setPadding(0, 26, 0, 8)
        })
        root.addView(TextView(this).apply {
            text = "Раздел подготовлен. Для загрузки списка и воспроизведения нужно восстановить оригинальный сетевой каталог и API из APK. Случайные плейлисты и выдуманные адреса потоков не подставляем."
            textSize = 14f
            setPadding(0, 0, 0, 18)
        })
        root.addView(Button(this).apply {
            text = "Настройки"
            isAllCaps = false
            setOnClickListener { showSettings() }
        })
        root.addView(TextView(this).apply {
            text = "Changtest · интернет-контент · без MAX"
            textSize = 12f
            setPadding(0, 24, 0, 0)
        })
        setContentView(ScrollView(this).apply { addView(root) })
    }

    private fun showSettings() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 24, 22, 20)
        }
        root.addView(Button(this).apply {
            text = "← Назад"
            isAllCaps = false
            setOnClickListener { showCatalog(tabs.first()) }
        })
        root.addView(TextView(this).apply {
            text = "Настройки"
            textSize = 28f
            setTypeface(typeface, Typeface.BOLD)
            setPadding(0, 20, 0, 14)
        })
        root.addView(TextView(this).apply {
            text = "Параметры оригинального приложения ещё восстанавливаются по APK. Здесь не добавлены вымышленные переключатели. MAX, микрофон и автомобильные функции отключены."
            textSize = 14f
        })
        setContentView(ScrollView(this).apply { addView(root) })
    }
}
