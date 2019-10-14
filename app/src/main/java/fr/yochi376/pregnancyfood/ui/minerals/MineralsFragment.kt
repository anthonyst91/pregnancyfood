package fr.yochi376.pregnancyfood.ui.minerals

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProviders
import fr.yochi376.pregnancyfood.R

class MineralsFragment : Fragment() {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private lateinit var mineralsViewModel: MineralsViewModel

    ////////////////////////////////////////////
    // Lifecycle ///////////////////////////////
    ////////////////////////////////////////////

    override fun onCreateView(inflater: LayoutInflater,
                              container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        mineralsViewModel =
            ViewModelProviders.of(this).get(MineralsViewModel::class.java)

        val root = inflater.inflate(R.layout.fragment_minerals, container, false)
        val textView: TextView = root.findViewById(R.id.text_notifications)

        mineralsViewModel.text.observe(this, Observer {
            textView.text = it
        })

        return root
    }

}