package fr.yochi376.pregnancyfood.ui.minerals.adapter

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.Mineral

class MineralViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private val ivIcon = itemView.findViewById<ImageView>(R.id.iv_icon)
    private val tvName = itemView.findViewById<TextView>(R.id.tv_name)

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    internal fun bind(mineral: Mineral) {
        ivIcon.apply {
            setImageResource(mineral.iconRes)
        }
        tvName.apply {
            setText(mineral.nameRes)
        }
    }

}