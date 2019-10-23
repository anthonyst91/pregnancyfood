package fr.yochi376.pregnancyfood.ui.browser.adapter

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.AdviceModel

class FoodLinesHeaderViewHolder(itemView: View): AbstractFoodLineViewHolder(itemView) {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private val ivImage = itemView.findViewById<ImageView>(R.id.iv_image)
    private val tvAdvice = itemView.findViewById<TextView>(R.id.tv_advice)

    ////////////////////////////////////////////
    // Implementation //////////////////////////
    ////////////////////////////////////////////

    override fun bindAdvice(advice: AdviceModel) {
        super.bindAdvice(advice)

        ivImage.setImageResource(advice.image)
        tvAdvice.setText(advice.advice)
    }

}