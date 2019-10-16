package fr.yochi376.pregnancyfood.ui.minerals.adapter

import android.view.View
import android.widget.ImageView
import androidx.annotation.CallSuper
import androidx.recyclerview.widget.RecyclerView
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.Mineral

abstract class AbstractMineralViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private val ivIcon: ImageView = itemView.findViewById(R.id.iv_icon)

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    @CallSuper
    internal open fun bind(mineral: Mineral) {
        ivIcon.apply {
            setImageResource(mineral.iconRes)
        }
    }

}
