package fr.yochi376.pregnancyfood.ui.browser.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.FoodModel

class FoodLinesAdapter(var foods: List<FoodModel> = listOf(),
                       private val clickListener: (FoodModel) -> Unit):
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
        holder.bind(food)

        holder.itemView.setOnClickListener {
            clickListener.invoke(food)
        }
    }

    override fun getItemCount() =
        foods.size

}