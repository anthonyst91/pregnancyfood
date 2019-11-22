package fr.yochi376.pregnancyfood.ui.vitamins

import android.os.Bundle
import android.view.HapticFeedbackConstants
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.app.ActivityCompat
import androidx.core.app.ActivityOptionsCompat
import androidx.lifecycle.ViewModelProviders
import androidx.recyclerview.widget.GridLayoutManager
import com.google.android.gms.ads.AdRequest
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.FoodGroup
import fr.yochi376.pregnancyfood.core.model.Vitamin
import fr.yochi376.pregnancyfood.ui.base.BaseFragment
import fr.yochi376.pregnancyfood.ui.vitamins.adapter.VitaminsAdapter
import fr.yochi376.pregnancyfood.ui.vitamins.adapter.VitaminsAdapter.Companion.TYPE_HEADER
import fr.yochi376.pregnancyfood.util.IntentFactory
import fr.yochi376.pregnancyfood.util.Log
import kotlinx.android.synthetic.main.fragment_vitamins.*

class VitaminsFragment : BaseFragment() {

    ////////////////////////////////////////////
    // Constants ///////////////////////////////
    ////////////////////////////////////////////

    companion object {

        private const val TAG = "VitaminsFragment"

        private const val COL_COUNT = 4

    }

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private lateinit var vitaminsViewModel: VitaminsViewModel

    ////////////////////////////////////////////
    // Lifecycle ///////////////////////////////
    ////////////////////////////////////////////

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        vitaminsViewModel =
            ViewModelProviders.of(this).get(VitaminsViewModel::class.java)
    }

    override fun onCreateView(inflater: LayoutInflater,
                              container: ViewGroup?,
                              savedInstanceState: Bundle?): View? =
        inflater.inflate(R.layout.fragment_vitamins, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initRecyclerView()
        initAds()
    }

    ////////////////////////////////////////////
    // Private Methods /////////////////////////
    ////////////////////////////////////////////

    private fun initRecyclerView() {
        val adapter = VitaminsAdapter(::onVitaminClicked)

        val grid = GridLayoutManager(context, COL_COUNT)
        grid.spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
            override fun getSpanSize(position: Int) =
                if (adapter.getItemViewType(position) == TYPE_HEADER) COL_COUNT
                else 1
        }
        rcv_vitamins.layoutManager = grid

        rcv_vitamins.adapter = adapter
    }

    private fun onVitaminClicked(view: View,
                                 vitamin: Vitamin) {
        Log.i(TAG, "onVitaminClicked.vitamin: $vitamin")

        view.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)

        context?.let {
            val intent = IntentFactory.getBrowserIntent(it, FoodGroup.ALL,
                vitamin = vitamin, advice = vitamin.getAdvice()
            )
            val options = ActivityOptionsCompat.makeScaleUpAnimation(
                view, 0, 0, view.width, view.height).toBundle()
            ActivityCompat.startActivity(it, intent, options)
        }
    }

    private fun initAds() {
        val adRequest = AdRequest.Builder().build()
        ad_view.loadAd(adRequest)
    }

}