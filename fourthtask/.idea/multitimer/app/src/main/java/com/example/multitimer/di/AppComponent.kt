package com.example.multitimer.di

import com.example.multitimer.MyApplication
import com.example.multitimer.ui.MainActivity
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(modules = [AppModule::class, TimerModule::class])
interface AppComponent {
    fun inject(activity: MainActivity)
    fun inject(application: MyApplication)
}