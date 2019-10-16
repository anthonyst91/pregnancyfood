package fr.yochi376.pregnancyfood.ui.browser.adapter

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.FoodModel
import fr.yochi376.pregnancyfood.core.model.Mineral
import fr.yochi376.pregnancyfood.core.model.Vitamin

class FoodLineViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private val ivIcon = itemView.findViewById<ImageView>(R.id.iv_icon)
    private val ivIconSmall = itemView.findViewById<ImageView>(R.id.iv_icon_small)
    private val tvName = itemView.findViewById<TextView>(R.id.tv_name)
    private val tvExtraInfo = itemView.findViewById<TextView>(R.id.tv_extra_info)

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    internal fun bind(food: FoodModel,
                      mineralFilter: Mineral? = null,
                      vitaminFilter: Vitamin? = null) {
        val extendedLine = mineralFilter != null || vitaminFilter != null

        ivIcon.apply {
            if (extendedLine)
                setImageResource(food.getFoodGroup().icon1Res)
            else
                setImageResource(food.getFoodStatus().iconRes)
        }

        ivIconSmall.apply {
            visibility = if (extendedLine) View.VISIBLE else View.GONE

            setImageResource(food.getFoodStatus().iconRes)
        }

        tvName.apply {
            text = food.getFoodName(context)
        }

        tvExtraInfo.apply {
            visibility = if (extendedLine) View.VISIBLE else View.GONE

            text = mineralFilter?.getReadableValueFor(context, food) ?:
                    (vitaminFilter?.getReadableValueFor(context, food) ?: "")
        }
    }

}