package fr.yochi376.pregnancyfood.ui.food.adapter

import android.content.Context
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.annotation.CallSuper
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.FoodGroup

abstract class AbstractFoodViewHolder(val context: Context,
                                      itemView: View): RecyclerView.ViewHolder(itemView) {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private val cardView = itemView.findViewById<CardView>(R.id.cv_icons)
    private val ivIcon1 = itemView.findViewById<ImageView>(R.id.iv_icon_1)
    private val tvName = itemView.findViewById<TextView>(R.id.tv_name)

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    @CallSuper
    internal open fun bind(foodGroup: FoodGroup) {
        cardView.apply {
            setCardBackgroundColor(ContextCompat.getColor(context, foodGroup.bgColor))
        }
        ivIcon1.apply {
            setImageResource(foodGroup.icon1Res)
        }
        tvName.apply {
            setText(foodGroup.nameRes)
        }
    }

}

