package com.example.test_bai1.activity

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.test_bai1.ads.BaseAds
import com.example.test_bai1.databinding.ActivitySplashBinding
import com.google.android.gms.ads.*
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback
import java.util.concurrent.atomic.AtomicBoolean

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding
    private var interstitialAd: InterstitialAd? = null
    private var adIsLoading: Boolean = false
    private val isMobileAdsInitializeCalled = AtomicBoolean(false)


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initializeMobileAdsSdk()

        startSplashTimer()
    }

    private fun initializeMobileAdsSdk() {
        if (isMobileAdsInitializeCalled.getAndSet(true)) return
        BaseAds.init(this) {
            loadAd()
        }
    }

    private fun loadAd() {
        if (adIsLoading || interstitialAd != null) return
        adIsLoading = true

        val adRequest = AdRequest.Builder().build()
        InterstitialAd.load(
            this,
            "ca-app-pub-3940256099942544/1033173712",
            adRequest,
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) {
                    interstitialAd = ad
                    adIsLoading = false
                }

                override fun onAdFailedToLoad(adError: LoadAdError) {
                    interstitialAd = null
                    adIsLoading = false
                }
            }
        )
    }

    private fun startSplashTimer() {

        binding.progressBar.max = 100
        binding.progressBar.progress = 0

        object : CountDownTimer(SPLASH_DURATION, 50) {

            override fun onTick(millisUntilFinished: Long) {

                val progress = (
                        ((SPLASH_DURATION - millisUntilFinished).toFloat()
                                / SPLASH_DURATION) * 100
                        ).toInt()

                binding.progressBar.setProgress(progress, true)
            }

            override fun onFinish() {

                binding.progressBar.setProgress(100, true)
                showInterstitial()
            }

        }.start()
    }

    private fun showInterstitial() {

        if (interstitialAd != null) {

            interstitialAd?.fullScreenContentCallback =
                object : FullScreenContentCallback() {

                    override fun onAdDismissedFullScreenContent() {
                        navigateToMain()
                    }
                    override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                        navigateToMain()
                    }
                }

            interstitialAd?.show(this)

        } else {
            navigateToMain()
        }
    }

    private fun navigateToMain() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }

    companion object {
        private const val SPLASH_DURATION = 30000L
    }
}