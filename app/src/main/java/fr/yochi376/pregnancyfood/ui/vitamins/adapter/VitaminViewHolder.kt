package fr.yochi376.pregnancyfood.ui.vitamins.adapter

import android.view.View
import android.widget.TextView
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.Vitamin

class VitaminViewHolder(itemView: View): AbstractVitaminViewHolder(itemView) {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private val tvName = itemView.findViewById<TextView>(R.id.tv_name)

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    override fun bind(vitamin: Vitamin) {
        super.bind(vitamin)

        tvName.apply {
            setText(vitamin.nameRes)
        }
    }

}