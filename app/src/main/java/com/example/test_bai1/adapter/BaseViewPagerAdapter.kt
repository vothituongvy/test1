package com.example.test_bai1.adapter

import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class BaseViewPagerAdapter(
    activity: AppCompatActivity,

    // Danh sách các Fragment sẽ hiển thị trong ViewPager
    private val fragments: List<Fragment>
) : FragmentStateAdapter(activity) {
    // tổng số Fragment trong ViewPager
    override fun getItemCount(): Int = fragments.size

    // Fragment tương ứng với vị trí
    override fun createFragment(position: Int): Fragment = fragments[position]
}