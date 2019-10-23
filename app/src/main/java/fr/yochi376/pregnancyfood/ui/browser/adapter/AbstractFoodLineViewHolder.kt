package fr.yochi376.pregnancyfood.ui.browser.adapter

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.annotation.CallSuper
import androidx.recyclerview.widget.RecyclerView
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.AdviceModel
import fr.yochi376.pregnancyfood.core.model.FoodModel
import fr.yochi376.pregnancyfood.core.model.Mineral
import fr.yochi376.pregnancyfood.core.model.Vitamin

abstract class AbstractFoodLineViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    protected val ivIcon: ImageView? = itemView.findViewById(R.id.iv_icon)
    private val tvName = itemView.findViewById<TextView?>(R.id.tv_name)

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    @CallSuper
    internal open fun bindFood(food: FoodModel,
                               mineralFilter: Mineral? = null,
                               vitaminFilter: Vitamin? = null) {
        tvName?.apply {
            text = food.getFoodName(context)
        }
    }

    @CallSuper
    internal open fun bindAdvice(advice: AdviceModel) {
        //ignore here, let the children override this method
    }

}