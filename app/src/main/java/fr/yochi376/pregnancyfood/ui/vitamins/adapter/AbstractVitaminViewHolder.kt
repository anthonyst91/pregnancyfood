package fr.yochi376.pregnancyfood.ui.vitamins.adapter

import android.view.View
import android.widget.ImageView
import androidx.annotation.CallSuper
import androidx.recyclerview.widget.RecyclerView
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.Vitamin

abstract class AbstractVitaminViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private val ivIcon: ImageView = itemView.findViewById(R.id.iv_icon)

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    @CallSuper
    internal open fun bind(vitamin: Vitamin) {
        ivIcon.apply {
            setImageResource(vitamin.iconRes)
        }
    }

}
