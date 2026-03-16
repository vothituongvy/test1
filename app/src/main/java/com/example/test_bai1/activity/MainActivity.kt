package com.example.test_bai1.activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.test_bai1.R
import com.example.test_bai1.adapter.LanguageAdapter
import com.example.test_bai1.databinding.ActivityMainBinding
import com.example.test_bai1.databinding.LayoutMockNativeAdBinding
import com.example.test_bai1.model.Language
import com.google.android.gms.ads.AdListener
import com.google.android.gms.ads.AdLoader
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.nativead.NativeAd
import com.google.android.gms.ads.nativead.NativeAdView
import com.google.android.gms.ads.MobileAds

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding


    private var nativeAd: NativeAd? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        MobileAds.initialize(this)

        // Ẩn nút dấu tích cho tới khi người dùng chọn ngôn ngữ
        binding.imgDone.visibility = View.GONE


        loadNativeAd()

        // Tạo danh sách ngôn ngữ
        setupRecyclerView()

        binding.imgDone.setOnClickListener {
            val intent = Intent(this, OnboardingActivity::class.java)
            startActivity(intent)
        }
    }

    private fun setupRecyclerView() {

        val list = listOf(
            Language("Hindi", R.drawable.ic_flag_india),
            Language("Spanish", R.drawable.ic_flag_spain),
            Language("French", R.drawable.ic_flag_france),
            Language("Portuguese", R.drawable.ic_flag_portugal),
            Language("Korean", R.drawable.ic_flag_korea),
            Language("Korean", R.drawable.ic_flag_korea),
            Language("English", R.drawable.ic_flag_usa)
        )


        val adapter = LanguageAdapter(list) { language ->
            binding.imgDone.visibility = View.VISIBLE
        }

        binding.rvLanguages.layoutManager = LinearLayoutManager(this)
        binding.rvLanguages.adapter = adapter
    }

    private fun loadNativeAd() {

        val adLoader = AdLoader.Builder(
            this,
            "ca-app-pub-3940256099942544/2247696110"
        )
            .forNativeAd { ad: NativeAd ->


                if (isDestroyed) {
                    ad.destroy()
                    return@forNativeAd
                }

                nativeAd?.destroy()

                nativeAd = ad

                displayNativeAd(ad)
            }
            .withAdListener(object : AdListener() {


                override fun onAdFailedToLoad(adError: LoadAdError) {
                    binding.layoutNativeAd.visibility = View.GONE
                }
            })
            .build()

        adLoader.loadAd(
            AdRequest.Builder().build()
        )
    }

    private fun displayNativeAd(ad: NativeAd) {

        val adBinding = LayoutMockNativeAdBinding.inflate(layoutInflater)
        val adView = adBinding.root as NativeAdView

        adView.headlineView = adBinding.adHeadline
        adView.bodyView = adBinding.adBody
        adView.callToActionView = adBinding.adCallToAction
        adView.iconView = adBinding.adAppIcon
        adView.mediaView = adBinding.adMedia

        adBinding.adHeadline.text = ad.headline
        adBinding.adBody.text = ad.body
        adBinding.adCallToAction.text = ad.callToAction

        // Hiển thị icon quảng cáo
        if (ad.icon != null) {
            adBinding.adAppIcon.setImageDrawable(ad.icon!!.drawable)
            adBinding.adAppIcon.visibility = View.VISIBLE
        } else {
            adBinding.adAppIcon.visibility = View.GONE
        }

        adBinding.adCloseIcon.setOnClickListener {

            binding.layoutNativeAd.visibility = View.GONE

            nativeAd?.destroy()
        }

        adView.setNativeAd(ad)

        binding.layoutNativeAd.removeAllViews()
        binding.layoutNativeAd.addView(adView)

        binding.layoutNativeAd.visibility = View.VISIBLE
    }


    override fun onDestroy() {
        nativeAd?.destroy()
        super.onDestroy()
    }
}