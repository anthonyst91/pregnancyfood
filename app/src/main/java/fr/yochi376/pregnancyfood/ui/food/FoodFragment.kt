package fr.yochi376.pregnancyfood.ui.food

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProviders
import fr.yochi376.pregnancyfood.R

class FoodFragment : Fragment() {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private lateinit var foodViewModel: FoodViewModel

    ////////////////////////////////////////////
    // Lifecycle ///////////////////////////////
    ////////////////////////////////////////////

    override fun onCreateView(inflater: LayoutInflater,
                              container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        foodViewModel =
            ViewModelProviders.of(this).get(FoodViewModel::class.java)

        val root = inflater.inflate(R.layout.fragment_food, container, false)
        val textView: TextView = root.findViewById(R.id.text_dashboard)

        foodViewModel.text.observe(this, Observer {
            textView.text = it
        })

        return root
    }

}