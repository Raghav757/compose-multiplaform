package org.example.project

import android.app.Application
import initKoin

class BaseApplication:Application() {

    override fun onCreate() {
        super.onCreate()
        initKoin()
    }
}