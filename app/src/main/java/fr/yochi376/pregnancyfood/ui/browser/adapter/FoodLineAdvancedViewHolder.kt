package fr.yochi376.pregnancyfood.ui.browser.adapter

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.FoodModel
import fr.yochi376.pregnancyfood.core.model.Mineral
import fr.yochi376.pregnancyfood.core.model.Vitamin

class FoodLineAdvancedViewHolder(itemView: View): AbstractFoodLineViewHolder(itemView) {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private val ivIconSmall = itemView.findViewById<ImageView>(R.id.iv_icon_small)
    private val tvExtraInfo = itemView.findViewById<TextView>(R.id.tv_extra_info)

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    override fun bindFood(food: FoodModel,
                          mineralFilter: Mineral?,
                          vitaminFilter: Vitamin? ) {
        super.bindFood(food, mineralFilter, vitaminFilter)

        ivIcon?.apply {
            setImageResource(food.getFoodGroup().icon1Res)
        }

        ivIconSmall.apply {
            setImageResource(food.getFoodStatus().iconRes)
        }

        tvExtraInfo.apply {
            text = mineralFilter?.getReadableValueFor(context, food) ?:
                    (vitaminFilter?.getReadableValueFor(context, food) ?: "")
        }
    }

}