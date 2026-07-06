package com.example.glow9

import android.app.Application
import com.example.glow9.db.DatabaseDriverFactory

class Glow9App : Application() {
    lateinit var sdk: Glow9SDK
        private set

    override fun onCreate() {
        super.onCreate()
        sdk = Glow9SDK(DatabaseDriverFactory(this))
    }
}
