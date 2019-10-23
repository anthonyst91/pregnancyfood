package fr.yochi376.pregnancyfood.ui.browser.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.AdviceModel
import fr.yochi376.pregnancyfood.core.model.FoodModel
import fr.yochi376.pregnancyfood.core.model.Mineral
import fr.yochi376.pregnancyfood.core.model.Vitamin

class FoodLinesAdapter(var foods: List<FoodModel> = listOf(),
                       private val filterMineral: Mineral? = null,
                       private val filterVitamin: Vitamin? = null,
                       private val advice: AdviceModel? = null,
                       private val clickListener: (View, FoodModel) -> Unit):
    RecyclerView.Adapter<AbstractFoodLineViewHolder>() {

    ////////////////////////////////////////////
    // Constants ///////////////////////////////
    ////////////////////////////////////////////

    companion object {

        private const val TYPE_NORMAL = 0
        private const val TYPE_ADVANCED = 1
        private const val TYPE_ADVICE = 2

    }

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AbstractFoodLineViewHolder {
        val inflater = LayoutInflater.from(parent.context)

        return when (viewType) {
            TYPE_NORMAL -> {
                val view = inflater.inflate(R.layout.row_food_browser, parent, false)
                FoodLineViewHolder(view)
            }
            TYPE_ADVANCED -> {
                val view = inflater.inflate(R.layout.row_food_browser_advanced, parent, false)
                FoodLineAdvancedViewHolder(view)
            }
            else -> {
                val view = inflater.inflate(R.layout.row_food_browser_header, parent, false)
                FoodLineAdvancedViewHolder(view)
            }
        }
    }

    override fun onBindViewHolder(holder: AbstractFoodLineViewHolder, position: Int) {
        when (getItemViewType(position)) {
            TYPE_NORMAL, TYPE_ADVANCED -> {
                val food =
                    if (advice != null) foods[position - 1]
                    else foods[position]

                holder.bindFood(food, filterMineral, filterVitamin)

                holder.itemView.setOnClickListener {
                    clickListener.invoke(holder.itemView, food)
                }
            }
            TYPE_ADVICE -> {
                advice?.let { holder.bindAdvice(it) }

                holder.itemView.setOnClickListener(null)
            }
        }
    }

    override fun getItemViewType(position: Int) = when {
        advice != null && position == 0 -> TYPE_ADVICE
        filterMineral != null || filterVitamin != null -> TYPE_ADVANCED
        else -> TYPE_NORMAL
    }

    override fun getItemCount() =
        foods.size + (if (advice != null) 1 else 0) // add header if an advice is passed

}