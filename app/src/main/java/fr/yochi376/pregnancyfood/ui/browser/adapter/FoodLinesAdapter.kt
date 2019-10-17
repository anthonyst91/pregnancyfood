package fr.yochi376.pregnancyfood.ui.browser.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.FoodModel
import fr.yochi376.pregnancyfood.core.model.Mineral
import fr.yochi376.pregnancyfood.core.model.Vitamin

class FoodLinesAdapter(var foods: List<FoodModel> = listOf(),
                       private val filterMineral: Mineral? = null,
                       private val filterVitamin: Vitamin? = null,
                       private val clickListener: (View, FoodModel) -> Unit):
    RecyclerView.Adapter<AbstractFoodLineViewHolder>() {

    ////////////////////////////////////////////
    // Constants ///////////////////////////////
    ////////////////////////////////////////////

    companion object {

        private const val TYPE_NORMAL = 0
        private const val TYPE_ADVANCED = 1

    }

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private val type =
        if (filterMineral == null && filterVitamin == null) TYPE_NORMAL else TYPE_ADVANCED

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AbstractFoodLineViewHolder {
        val inflater = LayoutInflater.from(parent.context)

        return if (type == TYPE_NORMAL) {
            val view = inflater.inflate(R.layout.row_food_browser, parent, false)
            FoodLineViewHolder(view)

        } else {
            val view = inflater.inflate(R.layout.row_food_browser_advanced, parent, false)
            FoodLineAdvancedViewHolder(view)
        }
    }

    override fun onBindViewHolder(holder: AbstractFoodLineViewHolder, position: Int) {
        val food = foods[position]
        holder.bind(food, filterMineral, filterVitamin)

        holder.itemView.setOnClickListener {
            clickListener.invoke(holder.itemView, food)
        }
    }

    override fun getItemCount() =
        foods.size

}