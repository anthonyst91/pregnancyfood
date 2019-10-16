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
    RecyclerView.Adapter<FoodLineViewHolder>() {

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodLineViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val view = inflater.inflate(R.layout.row_food_browser, parent, false)
        return FoodLineViewHolder(view)
    }

    override fun onBindViewHolder(holder: FoodLineViewHolder, position: Int) {
        val food = foods[position]
        holder.bind(food, filterMineral, filterVitamin)

        holder.itemView.setOnClickListener {
            clickListener.invoke(holder.itemView, food)
        }
    }

    override fun getItemCount() =
        foods.size

}