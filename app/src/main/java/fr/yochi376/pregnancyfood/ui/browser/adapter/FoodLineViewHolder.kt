package fr.yochi376.pregnancyfood.ui.browser.adapter

import android.view.View
import androidx.core.content.ContextCompat
import fr.yochi376.pregnancyfood.core.model.FoodModel
import fr.yochi376.pregnancyfood.core.model.Mineral
import fr.yochi376.pregnancyfood.core.model.Vitamin

class FoodLineViewHolder(itemView: View): AbstractFoodLineViewHolder(itemView) {

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    override fun bindFood(food: FoodModel,
                          mineralFilter: Mineral?,
                          vitaminFilter: Vitamin? ) {
        super.bindFood(food, mineralFilter, vitaminFilter)

        ivIcon?.apply {
            setImageResource(food.getFoodStatus().iconRes)
        }

        itemView.apply {
            setBackgroundColor(ContextCompat.getColor(context, food.getFoodStatus().colorClearRes))
        }
    }

}