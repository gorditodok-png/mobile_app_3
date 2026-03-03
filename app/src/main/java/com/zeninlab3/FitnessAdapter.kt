package com.zeninlab3

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class FitnessAdapter(
    private val tips: List<FitnessTip>,
    private val onItemClick: (FitnessTip) -> Unit
) : RecyclerView.Adapter<FitnessAdapter.FitnessViewHolder>() {

    class FitnessViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val textDay: TextView = view.findViewById(R.id.text_day)
        val textTitle: TextView = view.findViewById(R.id.text_title)
        val textDescription: TextView = view.findViewById(R.id.text_description)
        val imageTip: ImageView = view.findViewById(R.id.image_tip)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FitnessViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_fitness_tip, parent, false)
        return FitnessViewHolder(view)
    }

    override fun onBindViewHolder(holder: FitnessViewHolder, position: Int) {
        val tip = tips[position]
        val context = holder.itemView.context
        
        holder.textDay.text = context.getString(R.string.day_format, tip.dayNumber)
        holder.textTitle.text = tip.title
        holder.textDescription.text = tip.description
        
        if (tip.imageResId != 0) {
            holder.imageTip.setImageResource(tip.imageResId)
        } else {
            holder.imageTip.setImageResource(android.R.drawable.ic_menu_report_image)
        }

        holder.itemView.setOnClickListener {
            onItemClick(tip)
        }
    }

    override fun getItemCount(): Int = tips.size
}
