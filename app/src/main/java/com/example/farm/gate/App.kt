package com.example.farm.gate

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("shed-door-scan", "engine ready=$ok ($message)") }
    }
}
