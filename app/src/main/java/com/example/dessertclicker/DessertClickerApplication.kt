package com.example.dessertclicker

import android.app.Application
import timber.log.Timber

class DessertClickerApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        Timber.plant(Timber.DebugTree())
    }
}