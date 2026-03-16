package com.example.test_bai1.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.viewpager2.widget.ViewPager2
import com.example.test_bai1.R
import com.example.test_bai1.activity.OnboardingActivity
import com.example.test_bai1.databinding.FragmentOnboardingBinding
import com.example.test_bai1.databinding.LayoutMockNative2Binding
import com.google.android.gms.ads.nativead.NativeAd
import com.google.android.gms.ads.nativead.NativeAdView

class OnboardingFragment : Fragment() {

    private var _binding: FragmentOnboardingBinding? = null
    private val binding get() = _binding!!

    private var adClosedInThisPage = false

    companion object {

        fun newInstance(
            title: String,
            imageRes: Int,
            showAd: Boolean,
            position: Int
        ): OnboardingFragment {

            val fragment = OnboardingFragment()

            val args = Bundle()
            args.putString("title", title)
            args.putInt("image", imageRes)
            args.putBoolean("showAd", showAd)
            args.putInt("pos", position)

            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentOnboardingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        super.onViewCreated(view, savedInstanceState)

        val title = arguments?.getString("title")
        val image = arguments?.getInt("image") ?: 0
        val pos = arguments?.getInt("pos") ?: 0
        val showAd = arguments?.getBoolean("showAd") ?: false

        binding.tvTitle.text = title
        binding.imgIllustration.setImageResource(image)

        if (showAd) {
            binding.adContainer.visibility = View.VISIBLE
            refreshAd()
        } else {
            binding.adContainer.visibility = View.GONE
        }

        setupIndicators(4, pos)

        binding.btnNext.setOnClickListener {

            val viewPager = activity?.findViewById<ViewPager2>(R.id.viewPager)
            val current = viewPager?.currentItem ?: 0

            if (current < 3) {
                viewPager?.currentItem = current + 1
            }
        }
    }

    override fun onResume() {
        super.onResume()

        val showAd = arguments?.getBoolean("showAd") ?: false

        if (showAd) {

            adClosedInThisPage = false
            binding.adContainer.visibility = View.VISIBLE

            refreshAd()
        }
    }

    fun refreshAd() {

        if (_binding == null) return

        val showAd = arguments?.getBoolean("showAd") ?: false

        if (showAd && !adClosedInThisPage) {

            OnboardingActivity.nativeAd?.let {
                displayNativeAd(it)
            }
        }
    }

    private fun displayNativeAd(ad: NativeAd) {

        if (adClosedInThisPage) {
            binding.adContainer.visibility = View.GONE
            return
        }

        val adBinding = LayoutMockNative2Binding.inflate(layoutInflater)
        val adView = adBinding.root as NativeAdView

        adView.headlineView = adBinding.adHeadline
        adView.bodyView = adBinding.adBody
        adView.callToActionView = adBinding.adCallToAction
        adView.iconView = adBinding.adAppIcon
        adView.mediaView = adBinding.adMedia

        adBinding.adHeadline.text = ad.headline
        adBinding.adBody.text = ad.body
        adBinding.adCallToAction.text = ad.callToAction

        if (ad.icon != null) {
            adBinding.adAppIcon.setImageDrawable(ad.icon!!.drawable)
            adBinding.adAppIcon.visibility = View.VISIBLE
        } else {
            adBinding.adAppIcon.visibility = View.GONE
        }

        adBinding.adCloseIcon.setOnClickListener {

            adClosedInThisPage = true
            binding.adContainer.visibility = View.GONE
        }

        adView.setNativeAd(ad)

        binding.adContainer.removeAllViews()
        binding.adContainer.addView(adView)
    }

    private fun setupIndicators(count: Int, selectedPos: Int) {

        binding.layoutIndicator.removeAllViews()

        for (i in 0 until count) {

            val indicator = ImageView(context)

            val lp = LinearLayout.LayoutParams(
                if (i == selectedPos) 40 else 20,
                20
            ).apply {
                setMargins(8, 0, 8, 0)
            }

            indicator.layoutParams = lp

            indicator.setImageDrawable(
                ContextCompat.getDrawable(
                    requireContext(),
                    if (i == selectedPos)
                        R.drawable.bg_indicator_active
                    else
                        R.drawable.bg_indicator_inactive
                )
            )

            binding.layoutIndicator.addView(indicator)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}