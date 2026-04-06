package com.example.multitimer.di

import android.content.Context
import com.example.multitimer.MyApplication
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class AppModule {

    @Provides
    @Singleton
    fun provideContext(application: MyApplication): Context = application.applicationContext
}