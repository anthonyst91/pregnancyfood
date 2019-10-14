package fr.yochi376.pregnancyfood.ui.vitamins

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProviders
import fr.yochi376.pregnancyfood.R
import kotlinx.android.synthetic.main.fragment_vitamins.*

class VitaminsFragment : Fragment() {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private lateinit var vitaminsViewModel: VitaminsViewModel

    ////////////////////////////////////////////
    // Lifecycle ///////////////////////////////
    ////////////////////////////////////////////

    override fun onCreateView(inflater: LayoutInflater,
                              container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        vitaminsViewModel =
            ViewModelProviders.of(this).get(VitaminsViewModel::class.java)

        val root = inflater.inflate(R.layout.fragment_vitamins, container, false)

        vitaminsViewModel.text.observe(this, Observer {
            text_vitamins.text = it
        })

        return root
    }

}