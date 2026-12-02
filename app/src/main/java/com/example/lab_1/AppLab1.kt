package com.example.lab_1

import android.app.Application
import com.example.lab_1.api.AppRetrofitApi
import com.example.lab_1.api.AppRetrofitClient
import com.example.lab_1.db.AppDataBase
import com.example.lab_1.repository.AppRepositoryImpl

class AppLab1 : Application() {
    private val appDataBase by lazy { AppDataBase.getDatabase(this) }
    private val appRetrofitClient by lazy {  AppRetrofitClient.instance }

    val appRepository by lazy {
        AppRepositoryImpl(
            appDao = appDataBase.appDao(),
            appRetrofitApi = appRetrofitClient.create(AppRetrofitApi::class.java),
        )
    }
}