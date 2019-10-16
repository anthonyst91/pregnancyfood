package fr.yochi376.pregnancyfood.ui.vitamins.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.Vitamin

class VitaminsAdapter(private val clickListener: (View, Vitamin) -> Unit):
    RecyclerView.Adapter<AbstractVitaminViewHolder>() {

    ////////////////////////////////////////////
    // Constants ///////////////////////////////
    ////////////////////////////////////////////

    companion object {

        const val TYPE_HEADER = 0
        const val TYPE_ITEM = 1

    }

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AbstractVitaminViewHolder {
        val inflater = LayoutInflater.from(parent.context)

        return when (viewType) {
            TYPE_HEADER -> {
                val view = inflater.inflate(R.layout.row_vitamin_header, parent, false)
                VitaminHeaderViewHolder(view)
            }
            else -> {
                val view = inflater.inflate(R.layout.row_vitamin, parent, false)
                VitaminViewHolder(view)
            }
        }
    }

    override fun onBindViewHolder(holder: AbstractVitaminViewHolder, position: Int) {
        when (getItemViewType(position)) {
            TYPE_HEADER -> {
                holder.itemView.setOnClickListener(null)
            }
            TYPE_ITEM -> {
                val vitamin = Vitamin.values()[position - 1] // remove header position
                holder.bind(vitamin)

                holder.itemView.setOnClickListener {
                    clickListener.invoke(holder.itemView, vitamin)
                }
            }
        }
    }

    override fun getItemViewType(position: Int) =
        if (position == 0) TYPE_HEADER
        else TYPE_ITEM

    override fun getItemCount() =
        Vitamin.values().size + 1 // add header at position 0

}