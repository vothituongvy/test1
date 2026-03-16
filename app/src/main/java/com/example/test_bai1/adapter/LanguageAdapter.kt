package com.example.test_bai1.adapter

import android.graphics.Typeface
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.test_bai1.R
import com.example.test_bai1.model.Language

class LanguageAdapter(
    private val list: List<Language>,
    private val onLanguageSelected: (Language) -> Unit // Thêm dòng này để báo về Activity
) : RecyclerView.Adapter<LanguageAdapter.ViewHolder>() {

    private var selectedPosition = -1

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgFlag: ImageView = view.findViewById(R.id.imgFlag)
        val txtLanguage: TextView = view.findViewById(R.id.txtLanguage)
        val card: View = view.findViewById(R.id.cardLanguage)
        val layoutContent: View = view.findViewById(R.id.layoutContent)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_language, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val language = list[position]

        holder.txtLanguage.text = language.name
        holder.imgFlag.setImageResource(language.flag)

        val isSelected = position == selectedPosition

        holder.layoutContent.isSelected = isSelected
        


        holder.card.setOnClickListener {
            val pos = holder.adapterPosition
            if (pos == RecyclerView.NO_POSITION || selectedPosition == pos) return@setOnClickListener

            val oldPosition = selectedPosition
            selectedPosition = pos

            notifyItemChanged(oldPosition)
            notifyItemChanged(selectedPosition)

            onLanguageSelected(language)
        }
    }
}