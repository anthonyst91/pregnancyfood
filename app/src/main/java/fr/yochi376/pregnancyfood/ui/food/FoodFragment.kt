package fr.yochi376.pregnancyfood.ui.food

import android.os.Bundle
import android.view.HapticFeedbackConstants
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.app.ActivityCompat
import androidx.core.app.ActivityOptionsCompat
import androidx.lifecycle.ViewModelProviders
import androidx.recyclerview.widget.GridLayoutManager
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.FoodGroup
import fr.yochi376.pregnancyfood.ui.base.BaseFragment
import fr.yochi376.pregnancyfood.ui.food.adapter.FoodGroupsAdapter
import fr.yochi376.pregnancyfood.ui.food.adapter.FoodGroupsAdapter.Companion.TYPE_ALL
import fr.yochi376.pregnancyfood.util.IntentFactory
import fr.yochi376.pregnancyfood.util.Log
import kotlinx.android.synthetic.main.fragment_food.*

class FoodFragment : BaseFragment() {

    ////////////////////////////////////////////
    // Constants ///////////////////////////////
    ////////////////////////////////////////////

    companion object {

        private const val TAG = "FoodFragment"

        private const val COL_COUNT = 3

    }

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private lateinit var foodViewModel: FoodViewModel

    ////////////////////////////////////////////
    // Lifecycle ///////////////////////////////
    ////////////////////////////////////////////

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        foodViewModel =
            ViewModelProviders.of(this).get(FoodViewModel::class.java)
    }

    override fun onCreateView(inflater: LayoutInflater,
                              container: ViewGroup?,
                              savedInstanceState: Bundle?): View? =
        inflater.inflate(R.layout.fragment_food, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initRecyclerView()
    }

    ////////////////////////////////////////////
    // Private Methods /////////////////////////
    ////////////////////////////////////////////

    private fun initRecyclerView() {
        val adapter = FoodGroupsAdapter(::onFoodGroupClicked)

        val grid = GridLayoutManager(context, COL_COUNT)
        grid.spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
            override fun getSpanSize(position: Int) =
                if (adapter.getItemViewType(position) == TYPE_ALL) COL_COUNT
                else 1
        }
        rcv_food_groups.layoutManager = grid

        rcv_food_groups.adapter = adapter
    }

    private fun onFoodGroupClicked(view: View,
                                   foodGroup: FoodGroup) {
        Log.i(TAG, "onFoodGroupClicked.foodGroup: $foodGroup")

        view.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)

        context?.let {
            val intent = IntentFactory.getBrowserIntent(it, foodGroup)
            val options = ActivityOptionsCompat.makeScaleUpAnimation(
                view, 0, 0, view.width, view.height).toBundle()
            ActivityCompat.startActivity(it, intent, options)
        }
    }

}