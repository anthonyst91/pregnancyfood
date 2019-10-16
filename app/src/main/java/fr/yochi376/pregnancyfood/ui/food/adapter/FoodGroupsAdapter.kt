package fr.yochi376.pregnancyfood.ui.food.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.FoodGroup

class FoodGroupsAdapter(private val clickListener: (View, FoodGroup) -> Unit):
    RecyclerView.Adapter<AbstractFoodViewHolder>() {

    ////////////////////////////////////////////
    // Constants ///////////////////////////////
    ////////////////////////////////////////////

    companion object {

        const val TYPE_ALL = 0
        const val TYPE_GROUP = 1

    }

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AbstractFoodViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when(viewType) {
            TYPE_ALL -> {
                val view = inflater.inflate(R.layout.row_food_all, parent, false)
                FoodAllViewHolder(parent.context, view)
            }
            else -> {
                val view = inflater.inflate(R.layout.row_food_group, parent, false)
                FoodGroupViewHolder(parent.context, view)
            }
        }
    }

    override fun onBindViewHolder(holder: AbstractFoodViewHolder, position: Int) {
        val foodGroup = FoodGroup.values()[position]
        holder.bind(foodGroup)

        holder.itemView.setOnClickListener {
            clickListener.invoke(holder.itemView, foodGroup)
        }
    }

    override fun getItemViewType(position: Int) =
        if (position == 0) TYPE_ALL
        else TYPE_GROUP

    override fun getItemCount() =
        FoodGroup.values().size

}