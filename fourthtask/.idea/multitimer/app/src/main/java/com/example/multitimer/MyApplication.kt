package com.example.multitimer

import android.app.Application
import com.example.multitimer.di.DaggerAppComponent

class MyApplication : Application() {
    lateinit var appComponent: DaggerAppComponent

    override fun onCreate() {
        super.onCreate()
        appComponent = DaggerAppComponent.builder()
            .build()
    }
}