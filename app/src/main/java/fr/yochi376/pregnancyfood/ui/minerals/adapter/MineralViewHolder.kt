package fr.yochi376.pregnancyfood.ui.minerals.adapter

import android.view.View
import android.widget.TextView
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.Mineral

class MineralViewHolder(itemView: View): AbstractMineralViewHolder(itemView) {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private val tvName = itemView.findViewById<TextView>(R.id.tv_name)

    ////////////////////////////////////////////a
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    override fun bind(mineral: Mineral) {
        super.bind(mineral)

        tvName.apply {
            setText(mineral.nameRes)
        }
    }

}