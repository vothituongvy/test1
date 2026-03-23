package com.example.test_bai1.ads

import android.content.Context
import com.google.android.gms.ads.MobileAds
import java.util.concurrent.atomic.AtomicBoolean

object BaseAds {
    private val isMobileAdsInitializeCalled = AtomicBoolean(false)

    fun init(context: Context, onComplete: () -> Unit = {}) {
        if (isMobileAdsInitializeCalled.getAndSet(true)) {
            onComplete()
            return
        }
        MobileAds.initialize(context) {
            onComplete()
        }
    }
}