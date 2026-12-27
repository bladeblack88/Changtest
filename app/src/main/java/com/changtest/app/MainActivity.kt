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
import java.util.concurrent.Executors

class MainActivity : AppCompatActivity() {
    private val worker = Executors.newSingleThreadExecutor()
    private val tabs = listOf("ТВ", "Радио", "Подкасты", "Музыка")
    private var currentTab = "ТВ"
    private var loading = false
    private var catalog: List<MediaEntry> = emptyList()
    private var status = "Загружаем интернет-каталог…"
    private lateinit var content: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showScreen()
        loadCatalog()
    }

    private fun showScreen() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 18, 18, 16)
        }
        root.addView(TextView(this).apply {
            text = "CHANGTEST"
            textSize = 12f
            letterSpacing = 0.18f
            setTypeface(typeface, Typeface.BOLD)
        })
        root.addView(TextView(this).apply {
            text = currentTab
            textSize = 28f
            setTypeface(typeface, Typeface.BOLD)
            setPadding(0, 14, 0, 10)
        })
        val nav = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
        }
        tabs.forEach { tab ->
            nav.addView(Button(this).apply {
                text = tab
                isAllCaps = false
                textSize = 10f
                setOnClickListener {
                    currentTab = tab
                    catalog = emptyList()
                    status = "Загружаем каталог…"
                    showScreen()
                    loadCatalog()
                }
            }, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
        }
        root.addView(nav)
        val actions = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        actions.addView(Button(this).apply {
            text = "Обновить"
            isAllCaps = false
            setOnClickListener { loadCatalog() }
        })
        actions.addView(Button(this).apply {
            text = "Настройки"
            isAllCaps = false
            setOnClickListener { showSettings() }
        })
        root.addView(actions)
        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, 8, 0, 0)
        }
        root.addView(content)
        setContentView(ScrollView(this).apply { addView(root) })
        renderCatalog()
    }

    private fun loadCatalog() {
        if (loading) return
        if (currentTab == "Музыка") {
            catalog = emptyList()
            status = "В оригинале используется OAuth Яндекса. Авторизация и каталог Яндекс Музыки ещё восстанавливаются; без входа приватная библиотека недоступна."
            renderCatalog()
            return
        }
        loading = true
        status = "Загружаем интернет-каталог…"
        renderCatalog()
        val tab = currentTab
        worker.execute {
            val result = runCatching { MediaCatalogRepository.load(tab) }
            runOnUiThread {
                loading = false
                if (currentTab == tab) {
                    catalog = result.getOrDefault(emptyList())
                    status = when {
                        result.isFailure -> "Не удалось загрузить каталог: ${result.exceptionOrNull()?.message ?: "ошибка сети"}"
                        catalog.isEmpty() -> "Источник ответил, но подходящие записи не найдены."
                        else -> "Найдено: ${catalog.size}"
                    }
                    renderCatalog()
                }
            }
        }
    }

    private fun renderCatalog() {
        if (!::content.isInitialized) return
        content.removeAllViews()
        content.addView(TextView(this).apply {
            text = status
            textSize = 13f
            setPadding(0, 8, 0, 12)
        })
        if (currentTab == "Музыка") return
        catalog.forEach { entry ->
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(12, 10, 12, 10)
                setBackgroundColor(0xFFF1F1F1.toInt())
            }
            card.addView(TextView(this).apply {
                text = entry.title
                textSize = 16f
                setTypeface(typeface, Typeface.BOLD)
            })
            if (entry.subtitle.isNotBlank()) {
                card.addView(TextView(this).apply {
                    text = entry.subtitle
                    textSize = 12f
                    maxLines = 2
                })
            }
            card.addView(Button(this).apply {
                text = if (currentTab == "Подкасты") "Слушать выпуск" else "Воспроизвести"
                isAllCaps = false
                setOnClickListener {
                    val url = entry.streamUrl ?: return@setOnClickListener
                    startActivity(Intent(this@MainActivity, StreamPlayerActivity::class.java)
                        .putExtra(StreamPlayerActivity.EXTRA_STREAM_URL, url))
                }
            })
            content.addView(card)
            content.addView(TextView(this).apply { text = " " })
        }
    }

    private fun showSettings() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 24, 22, 20)
        }
        root.addView(Button(this).apply {
            text = "← Назад"
            isAllCaps = false
            setOnClickListener { showScreen() }
        })
        root.addView(TextView(this).apply {
            text = "Настройки"
            textSize = 28f
            setTypeface(typeface, Typeface.BOLD)
            setPadding(0, 20, 0, 14)
        })
        root.addView(TextView(this).apply {
            text = "Changtest использует интернет-каталоги ТВ, радио и подкастов. Потоки воспроизводятся встроенным плеером. Голосовые функции, микрофон, автомобильные модули и MAX не подключены. Настройки оригинального интерфейса ещё восстанавливаются."
            textSize = 14f
        })
        setContentView(ScrollView(this).apply { addView(root) })
    }

    override fun onDestroy() {
        worker.shutdownNow()
        super.onDestroy()
    }
}
