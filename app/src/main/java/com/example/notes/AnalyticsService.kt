package com.example.notes

import android.content.Context

// Учебная заглушка: имитирует тяжёлую инициализацию аналитики
class AnalyticsService private constructor() {
    companion object {
        fun initHeavy(context: Context): AnalyticsService {
            Thread.sleep(400) // имитация тяжёлой инициализации
            return AnalyticsService()
        }

        fun initAsync(context: Context) {
            Thread.sleep(400) // вызывается из фоновой корутины
        }
    }
}
