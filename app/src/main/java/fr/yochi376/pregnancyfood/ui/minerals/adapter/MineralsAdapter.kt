package fr.yochi376.pregnancyfood.ui.minerals.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.Mineral

class MineralsAdapter(private val clickListener: (View, Mineral) -> Unit):
    RecyclerView.Adapter<AbstractMineralViewHolder>() {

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

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AbstractMineralViewHolder {
        val inflater = LayoutInflater.from(parent.context)

        return when (viewType) {
            TYPE_HEADER -> {
                val view = inflater.inflate(R.layout.row_mineral_header, parent, false)
                MineralHeaderViewHolder(view)
            }
            else -> {
                val view = inflater.inflate(R.layout.row_mineral, parent, false)
                MineralViewHolder(view)
            }
        }
    }

    override fun onBindViewHolder(holder: AbstractMineralViewHolder, position: Int) {
        when (getItemViewType(position)) {
            TYPE_HEADER -> {
                holder.itemView.setOnClickListener(null)
            }
            TYPE_ITEM -> {
                val mineral = Mineral.values()[position - 1] // remove header position
                holder.bind(mineral)

                holder.itemView.setOnClickListener {
                    clickListener.invoke(holder.itemView, mineral)
                }
            }
        }
    }

    override fun getItemViewType(position: Int) =
        if (position == 0) TYPE_HEADER
        else TYPE_ITEM

    override fun getItemCount() =
        Mineral.values().size + 1 // add header at position 0

}