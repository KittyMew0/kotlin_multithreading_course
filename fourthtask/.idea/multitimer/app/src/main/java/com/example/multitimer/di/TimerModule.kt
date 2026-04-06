package com.example.multitimer.di

import com.example.multitimer.data.TimerRepository
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class TimerModule {

    @Provides
    @Singleton
    fun provideTimerRepository(): TimerRepository = TimerRepository()
}