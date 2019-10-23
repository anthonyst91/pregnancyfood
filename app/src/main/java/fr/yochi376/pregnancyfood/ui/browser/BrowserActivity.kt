package fr.yochi376.pregnancyfood.ui.browser

import android.app.SearchManager
import android.content.Intent
import android.os.Bundle
import android.view.HapticFeedbackConstants
import android.view.Menu
import android.view.View
import androidx.appcompat.widget.SearchView
import androidx.core.app.ActivityCompat
import androidx.core.app.ActivityOptionsCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProviders
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.*
import fr.yochi376.pregnancyfood.ui.base.BaseActivity
import fr.yochi376.pregnancyfood.ui.browser.adapter.FoodLinesAdapter
import fr.yochi376.pregnancyfood.util.IntentFactory
import fr.yochi376.pregnancyfood.util.Log
import kotlinx.android.synthetic.main.activity_browser.*

class BrowserActivity: BaseActivity() {

    ////////////////////////////////////////////
    // Constants ///////////////////////////////
    ////////////////////////////////////////////

    companion object {

        private const val TAG = "BrowserActivity"

        const val EXTRA_FILTER_GROUP = "extra.filter_group"
        const val EXTRA_FILTER_MINERAL = "extra.filter_mineral"
        const val EXTRA_FILTER_VITAMIN = "extra.filter_vitamin"
        const val EXTRA_ADVICE = "extra.advice"

    }

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private lateinit var viewModel: BrowserViewModel

    private lateinit var filterFoodGroup: FoodGroup
    private var filterMineral: Mineral? = null
    private var filterVitamin: Vitamin? = null
    private var advice: AdviceModel? = null

    private lateinit var foodAdapter: FoodLinesAdapter

    private var foodsObserver: Observer<List<FoodModel>?> = Observer { list ->
        list?.let { onFoodsLoaded(it) }
    }

    private var searchQueryHandled: Boolean = false

    ////////////////////////////////////////////
    // Lifecycle ///////////////////////////////
    ////////////////////////////////////////////

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (handleViewQuery()) {
            return
        }

        viewModel =
            ViewModelProviders.of(this).get(BrowserViewModel::class.java)

        setContentView(R.layout.activity_browser)

        getExtras()
        initRecycler()

        initTitle()
    }

    override fun onNewIntent(intent: Intent?) {
        super.onNewIntent(intent)

        if (!handleViewQuery()) {
            searchQueryHandled = false
            handleSearchQuery()
        }
    }

    override fun onStart() {
        super.onStart()

        viewModel.apply {
            foods.observe(this@BrowserActivity, foodsObserver)
            loadFoods(filterFoodGroup, filterMineral, filterVitamin)
        }
    }

    override fun onStop() {
        viewModel.foods.removeObserver(foodsObserver)

        super.onStop()
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.browser_menu, menu)

        val searchView = menu.findItem(R.id.action_search).actionView as SearchView
        searchView.setOnQueryTextListener(object: SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?) = true
            override fun onQueryTextChange(newText: String?): Boolean = onSearchFor(newText)
        })
        return super.onCreateOptionsMenu(menu)
    }

    ////////////////////////////////////////////
    // Implementation //////////////////////////
    ////////////////////////////////////////////

    override fun showBackArrow() = true

    ////////////////////////////////////////////
    // Private Methods /////////////////////////
    ////////////////////////////////////////////

    private fun getExtras() {
        intent.extras?: throw IllegalArgumentException("missing filter 'food group'")

        filterFoodGroup = FoodGroup.valueOf(intent.extras!!
            .getString(EXTRA_FILTER_GROUP, FoodGroup.ALL.name))

        intent.extras?.takeIf { it.containsKey(EXTRA_FILTER_MINERAL) }?.run {
            filterMineral = Mineral.valueOf(getString(EXTRA_FILTER_MINERAL)!!)
        }

        intent.extras?.takeIf { it.containsKey(EXTRA_FILTER_VITAMIN) }?.run {
            filterVitamin = Vitamin.valueOf(getString(EXTRA_FILTER_VITAMIN)!!)
        }

        intent.extras?.takeIf { it.containsKey(EXTRA_ADVICE) }?.run {
            advice = getParcelable(EXTRA_ADVICE)!!
        }
    }

    private fun initTitle() {
        title = when {
            filterMineral != null ->
                getString(R.string.browser_filtered_by, getString(filterMineral!!.nameRes))
            filterVitamin != null ->
                getString(R.string.browser_filtered_by, getString(filterVitamin!!.nameRes))
            else ->
                getString(filterFoodGroup.nameRes)
        }
    }

    private fun initRecycler() {
        rcv_browser.layoutManager = LinearLayoutManager(this)

        val dividerItem = DividerItemDecoration(this, DividerItemDecoration.VERTICAL)
        dividerItem.setDrawable(ContextCompat.getDrawable(this, R.drawable.divider)!!)
        rcv_browser.addItemDecoration(dividerItem)

        foodAdapter = FoodLinesAdapter(
            filterMineral = filterMineral,
            filterVitamin = filterVitamin,
            advice = advice,
            clickListener = ::onFoodLineClicked)
        rcv_browser.adapter = foodAdapter
    }

    private fun onFoodsLoaded(foods: List<FoodModel>) {
        Log.d(TAG, "onFoodsLoaded.size: ${foods.size}")

        foodAdapter.foods = foods
        foodAdapter.notifyDataSetChanged()

        if (foods.isEmpty()) {
            rcv_browser.visibility = View.GONE
            cl_empty.visibility = View.VISIBLE

        } else {
            rcv_browser.visibility = View.VISIBLE
            cl_empty.visibility = View.GONE
            handleSearchQuery()
        }
    }

    private fun onFoodLineClicked(view: View,
                                  food: FoodModel) {
        Log.i(TAG, "onFoodLineClicked.food: $food")

        view.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)

        val intent = IntentFactory
            .getFoodDetailsIntent(this, food, filterMineral, filterVitamin)
        val options = ActivityOptionsCompat.makeScaleUpAnimation(
            view, 0, 0, view.width, view.height).toBundle()
        ActivityCompat.startActivity(this, intent, options)
    }

    private fun handleSearchQuery(): Boolean {
        // Verify the action and get the query
        if (intent.action == Intent.ACTION_SEARCH && !searchQueryHandled) {
            intent.getStringExtra(SearchManager.QUERY)?.also { query ->
                Log.i(TAG, "handleSearchQuery.query: $query")
                onSearchFor(query)
            }
            searchQueryHandled = true
            return true
        }
        return false
    }

    private fun handleViewQuery(): Boolean {
        // Verify the action and get the query
        if (intent.action == Intent.ACTION_VIEW) {
            val foodId = intent.dataString
            Log.i(TAG, "handleViewQuery.foodId: $foodId")

            foodId?.let {
                IntentFactory.getFoodDetailsIntent(this, foodId).also {
                    startActivity(it)
                    finish()
                }
                return true
            }
        }
        return false
    }

    private fun onSearchFor(text: String?): Boolean {
        Log.i(TAG, "onSearchFor.text: $text")
        return viewModel.filterFoods(text)
    }

}