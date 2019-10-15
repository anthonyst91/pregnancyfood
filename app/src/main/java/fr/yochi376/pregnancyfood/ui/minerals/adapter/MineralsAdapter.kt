package fr.yochi376.pregnancyfood.ui.minerals.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.Mineral

class MineralsAdapter(private val clickListener: (Mineral) -> Unit):
    RecyclerView.Adapter<MineralViewHolder>() {

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MineralViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val view = inflater.inflate(R.layout.row_mineral, parent, false)
        return MineralViewHolder(view)
    }

    override fun onBindViewHolder(holder: MineralViewHolder, position: Int) {
        val mineral = Mineral.values()[position]
        holder.bind(mineral)

        holder.itemView.setOnClickListener {
            clickListener.invoke(mineral)
        }
    }

    override fun getItemCount() =
        Mineral.values().size

}