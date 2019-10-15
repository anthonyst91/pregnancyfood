package fr.yochi376.pregnancyfood.ui.food.adapter

import android.content.Context
import android.view.View
import android.widget.ImageView
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.FoodGroup

class FoodGroupViewHolder(context: Context,
                          itemView: View): AbstractFoodViewHolder(context, itemView) {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private val ivIcon2 = itemView.findViewById<ImageView>(R.id.iv_icon_2)
    private val ivIcon3 = itemView.findViewById<ImageView>(R.id.iv_icon_3)

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    override fun bind(foodGroup: FoodGroup) {
        super.bind(foodGroup)

        ivIcon2.apply {
            setImageResource(foodGroup.icon2Res)
        }
        ivIcon3.apply {
            setImageResource(foodGroup.icon3Res)
        }
    }

}

