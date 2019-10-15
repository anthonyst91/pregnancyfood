package fr.yochi376.pregnancyfood.ui.vitamins.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.Vitamin

class VitaminsAdapter(private val clickListener: (Vitamin) -> Unit):
    RecyclerView.Adapter<VitaminViewHolder>() {

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VitaminViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val view = inflater.inflate(R.layout.row_vitamin, parent, false)
        return VitaminViewHolder(view)
    }

    override fun onBindViewHolder(holder: VitaminViewHolder, position: Int) {
        val vitamin = Vitamin.values()[position]
        holder.bind(vitamin)

        holder.itemView.setOnClickListener {
            clickListener.invoke(vitamin)
        }
    }

    override fun getItemCount() =
        Vitamin.values().size

}