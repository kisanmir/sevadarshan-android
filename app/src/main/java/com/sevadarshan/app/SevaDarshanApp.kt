package com.sevadarshan.app

import android.app.Application
import com.google.android.gms.ads.MobileAds

class SevaDarshanApp : Application() {
    override fun onCreate() {
        super.onCreate()
        MobileAds.initialize(this)
    }
}
