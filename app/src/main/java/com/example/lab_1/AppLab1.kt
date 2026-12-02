package com.example.lab_1

import android.app.Application
import com.example.lab_1.db.AppDataBase
import com.example.lab_1.repository.AppRepositoryImpl

class AppLab1 : Application() {
    private val appDataBase by lazy { AppDataBase.getDatabase(this) }

    val appRepository by lazy {
        AppRepositoryImpl(appDao = appDataBase.appDao())
    }
}