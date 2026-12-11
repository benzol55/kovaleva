package com.example.notes

import android.content.Context

// Учебная заглушка: имитирует создание базы данных
class AppDatabase private constructor() {
    companion object {
        fun buildSync(context: Context): AppDatabase {
            Thread.sleep(500) // имитация тяжёлого открытия БД
            return AppDatabase()
        }

        fun build(context: Context): AppDatabase = buildSync(context)
    }
}
