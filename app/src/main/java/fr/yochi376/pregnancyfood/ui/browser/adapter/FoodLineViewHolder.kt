package fr.yochi376.pregnancyfood.ui.browser.adapter

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.FoodModel

class FoodLineViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private val ivIcon = itemView.findViewById<ImageView>(R.id.iv_icon)
    private val tvName = itemView.findViewById<TextView>(R.id.tv_name)

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    internal fun bind(food: FoodModel) {
        ivIcon.apply {
            setImageResource(food.getFoodStatus().iconRes)
        }
        tvName.apply {
            text = food.getFoodName(context)
        }
    }

}