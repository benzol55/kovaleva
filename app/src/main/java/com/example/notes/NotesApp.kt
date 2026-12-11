package com.example.notes

import android.app.Application
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class NotesApp : Application() {
    // Отложенная (ленивая) инициализация базы данных
    val database: AppDatabase by lazy {
        AppDatabase.build(this)
    }

    override fun onCreate() {
        super.onCreate()
        // Перенос тяжёлой инициализации аналитики в фоновый поток
        CoroutineScope(Dispatchers.IO).launch {
            AnalyticsService.initAsync(this@NotesApp)
        }
    }
}
