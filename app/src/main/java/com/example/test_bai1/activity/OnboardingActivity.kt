package com.example.test_bai1.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.test_bai1.R
import com.example.test_bai1.adapter.BaseViewPagerAdapter
import com.example.test_bai1.databinding.ActivityOnboardingBinding
import com.example.test_bai1.fragment.NativeFullFragment
import com.example.test_bai1.fragment.OnboardingFragment
import com.google.android.gms.ads.AdLoader
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.nativead.NativeAd

class OnboardingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOnboardingBinding

    companion object {

        var nativeAd: NativeAd? = null
    }

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        MobileAds.initialize(this) {}

        binding = ActivityOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val fragments: List<Fragment> = arrayListOf(

            OnboardingFragment.newInstance(
                "Welcome to the world of \nlanguages",
                R.drawable.logo_onboarding1,
                true,
                0
            ),


            NativeFullFragment(),


            OnboardingFragment.newInstance(
                "Be precise with your\nlanguage",
                R.drawable.logo_onboarding2,
                false,
                2
            ),


            OnboardingFragment.newInstance(
                "Without delay\nAnytime, Anywhere",
                R.drawable.logo_onboarding3,
                true,
                3
            )
        )


        binding.viewPager.adapter = BaseViewPagerAdapter(this, fragments)

        binding.viewPager.offscreenPageLimit = 4


        loadNativeAd()
    }

    private fun loadNativeAd() {

        val adLoader = AdLoader.Builder(
            this,
            "ca-app-pub-3940256099942544/2247696110"
        )
            .forNativeAd { ad ->

                if (isFinishing || isDestroyed) {
                    ad.destroy()
                    return@forNativeAd
                }

                nativeAd = ad

                supportFragmentManager.fragments.forEach {

                    if (it is OnboardingFragment) {
                        it.refreshAd()
                    }
                }
            }
            .build()

        adLoader.loadAd(
            AdRequest.Builder().build()
        )
    }

    override fun onDestroy() {

        nativeAd?.destroy()
        nativeAd = null

        super.onDestroy()
    }
}