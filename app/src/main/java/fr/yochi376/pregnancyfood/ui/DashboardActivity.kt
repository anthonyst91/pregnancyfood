package fr.yochi376.pregnancyfood.ui

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.annotation.IdRes
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProviders
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import fr.yochi376.pregnancyfood.PFApplication
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.FoodModel
import fr.yochi376.pregnancyfood.ui.base.BaseActivity
import fr.yochi376.pregnancyfood.util.Log
import fr.yochi376.pregnancyfood.util.dialog.ContentCreditsDialog
import fr.yochi376.pregnancyfood.util.dialog.LicensesDialog
import fr.yochi376.pregnancyfood.util.dialog.SimpleDialog
import kotlinx.android.synthetic.main.activity_main.*

class DashboardActivity : BaseActivity() {

    ////////////////////////////////////////////
    // Constants ///////////////////////////////
    ////////////////////////////////////////////

    companion object {

        private const val TAG = "DashboardActivity"

    }

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private lateinit var viewModel: DashboardViewModel

    private val foodsObserver = Observer<List<FoodModel>?> {
        onFoodsLoaded(it)
    }

    ////////////////////////////////////////////
    // Lifecycle ///////////////////////////////
    ////////////////////////////////////////////

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        setDefaultKeyMode(DEFAULT_KEYS_SEARCH_LOCAL)

        viewModel =
            ViewModelProviders.of(this).get(DashboardViewModel::class.java)

        initNavigation()
    }

    override fun onStart() {
        super.onStart()

        showCautionDialogAppContent()

        viewModel.apply {
            foods.observe(this@DashboardActivity, foodsObserver)
            loadFoods()
        }
    }

    override fun onStop() {
        viewModel.foods.removeObserver(foodsObserver)

        super.onStop()
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        super.onCreateOptionsMenu(menu)
        menuInflater.inflate(R.menu.dashboard_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (super.onOptionsItemSelected(item)) return true

        return when (item.itemId) {
            R.id.menu_search -> {
                onSearchRequested()
                true
            }
            R.id.menu_credits -> {
                ContentCreditsDialog().show(this)
                true
            }
            R.id.menu_licenses -> {
                LicensesDialog().show(this)
                true
            }
            else -> false
        }
    }

    override fun onSearchRequested(): Boolean {
        Log.i(TAG, "onSearchRequested")
        return super.onSearchRequested()
    }

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    fun gotoPage(@IdRes pageId: Int) {
        nav_view.findViewById<View>(pageId).performClick()
    }

    ////////////////////////////////////////////
    // Private Methods /////////////////////////
    ////////////////////////////////////////////

    private fun initNavigation() {
        val navController = findNavController(R.id.nav_host_fragment)

        // Passing each menu ID as a set of Ids because each
        // menu should be considered as top level destinations.
        val appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.navigation_home,
                R.id.navigation_food,
                R.id.navigation_minerals,
                R.id.navigation_vitamins,
                R.id.navigation_info
            )
        )

        setupActionBarWithNavController(navController, appBarConfiguration)

        nav_view.setupWithNavController(navController)
    }

    private fun showCautionDialogAppContent() {
        if (PFApplication.getPreferences().showAppContentCautionDialog) {
            SimpleDialog(
                getString(R.string.caution_app_content_title),
                getString(R.string.info_doctor)) {
                PFApplication.getPreferences().showAppContentCautionDialog = false
            }.show(this)
        }
    }

    private fun onFoodsLoaded(foods: List<FoodModel>?) {
        Log.i(TAG, "onFoodsLoaded: $foods")

        //TODO set search bar active
    }

}
