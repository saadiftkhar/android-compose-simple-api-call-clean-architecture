package com.android.test

import androidx.multidex.MultiDexApplication
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class TestAppClass : MultiDexApplication() {
    override fun onCreate() {
        super.onCreate()

    }
}
