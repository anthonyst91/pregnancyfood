package fr.yochi376.pregnancyfood.ui.home

import android.os.Bundle
import android.view.HapticFeedbackConstants
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProviders
import com.google.android.gms.ads.AdRequest
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.ui.base.BaseFragment
import kotlinx.android.synthetic.main.fragment_home.*

class HomeFragment : BaseFragment() {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private lateinit var homeViewModel: HomeViewModel

    ////////////////////////////////////////////
    // Lifecycle ///////////////////////////////
    ////////////////////////////////////////////

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        homeViewModel =
            ViewModelProviders.of(this).get(HomeViewModel::class.java)
    }

    override fun onCreateView(inflater: LayoutInflater,
                              container: ViewGroup?,
                              savedInstanceState: Bundle?): View? =
        inflater.inflate(R.layout.fragment_home, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initAds()
        initListeners()
    }

    ////////////////////////////////////////////
    // Private Methods /////////////////////////
    ////////////////////////////////////////////

    private fun initAds() {
        val adRequest = AdRequest.Builder().build()
        ad_view.loadAd(adRequest)
    }

    private fun initListeners() {
        btn_food.setOnClickListener {
            it.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
            dashboard?.gotoPage(R.id.navigation_food)
        }

        btn_minerals.setOnClickListener {
            it.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
            dashboard?.gotoPage(R.id.navigation_minerals)
        }

        btn_vitamins.setOnClickListener {
            it.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
            dashboard?.gotoPage(R.id.navigation_vitamins)
        }

        btn_info.setOnClickListener {
            it.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
            dashboard?.gotoPage(R.id.navigation_info)
        }
    }

}