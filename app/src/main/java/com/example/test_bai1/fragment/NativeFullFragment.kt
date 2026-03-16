package com.example.test_bai1.fragment


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.test_bai1.R
import com.google.android.gms.ads.AdLoader
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.nativead.MediaView
import com.google.android.gms.ads.nativead.NativeAd
import com.google.android.gms.ads.nativead.NativeAdView

class NativeFullFragment : Fragment() {

    private var nativeAd: NativeAd? = null
    private lateinit var adView: NativeAdView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_native_full, container, false)

        adView = view.findViewById(R.id.native_ad_view)
        val closeIcon = view.findViewById<ImageView>(R.id.ad_close_icon)
        val closeIconBottom = view.findViewById<ImageView>(R.id.ad_close_icon_bottom)

        loadNativeAd()

        val closeAction = View.OnClickListener {
            val viewPager = activity?.findViewById<androidx.viewpager2.widget.ViewPager2>(R.id.viewPager)
            viewPager?.currentItem = (viewPager?.currentItem ?: 0) + 1
        }

        closeIcon.setOnClickListener(closeAction)
        closeIconBottom.setOnClickListener(closeAction)

        return view
    }

    private fun loadNativeAd() {
        val adLoader = AdLoader.Builder(requireContext(), "ca-app-pub-3940256099942544/2247696110")
            .forNativeAd { ad: NativeAd ->
                if (isDetached || !isAdded) {
                    ad.destroy()
                    return@forNativeAd
                }
                nativeAd = ad
                populateNativeAdView(ad, adView)
            }
            .build()
        adLoader.loadAd(AdRequest.Builder().build())
    }

    private fun populateNativeAdView(nativeAd: NativeAd, adView: NativeAdView) {
        val mediaView = adView.findViewById<MediaView>(R.id.ad_media)
        val headlineView = adView.findViewById<TextView>(R.id.ad_headline)
        val bodyView = adView.findViewById<TextView>(R.id.ad_body)
        val callToActionView = adView.findViewById<Button>(R.id.ad_call_to_action)
        val iconView = adView.findViewById<ImageView>(R.id.ad_app_icon)

        adView.mediaView = mediaView
        adView.headlineView = headlineView
        adView.bodyView = bodyView
        adView.callToActionView = callToActionView
        adView.iconView = iconView

        headlineView.text = nativeAd.headline
        bodyView.text = nativeAd.body ?: ""
        callToActionView.text = nativeAd.callToAction ?: ""

        if (nativeAd.icon != null) {
            iconView.setImageDrawable(nativeAd.icon!!.drawable)
            iconView.visibility = View.VISIBLE
        } else {
            iconView.visibility = View.GONE
        }

        mediaView.setMediaContent(nativeAd.mediaContent)
        adView.setNativeAd(nativeAd)
    }

    override fun onDestroyView() {
        nativeAd?.destroy()
        super.onDestroyView()
    }
}