package fr.yochi376.pregnancyfood.ui.details

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.FoodModel
import fr.yochi376.pregnancyfood.core.model.FoodStatus
import fr.yochi376.pregnancyfood.core.model.Mineral
import fr.yochi376.pregnancyfood.util.Log
import kotlinx.android.synthetic.main.activity_food_details.*
import kotlinx.android.synthetic.main.activity_food_details_minerals.*

class FoodDetailsActivity: AppCompatActivity() {

    ////////////////////////////////////////////
    // Constants ///////////////////////////////
    ////////////////////////////////////////////

    companion object {

        private const val TAG = "FoodDetailsActivity"

        const val EXTRA_FOOD = "extra.food"

    }

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private lateinit var foodModel: FoodModel

    ////////////////////////////////////////////
    // Lifecycle ///////////////////////////////
    ////////////////////////////////////////////

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_food_details)

        getExtras()

        initTitle()

        fillViewContent()
    }

    ////////////////////////////////////////////
    // Private Methods /////////////////////////
    ////////////////////////////////////////////

    private fun getExtras() {
        require(intent?.extras?.containsKey(EXTRA_FOOD) != false) {
            "missing extra 'food'"
        }

        foodModel = intent.extras!!.getParcelable(EXTRA_FOOD)!!

        Log.i(TAG, "show details for $foodModel")
    }

    private fun initTitle() {
        title = foodModel.getFoodName(this)
    }

    private fun fillViewContent() {
        foodModel.run {

            val context = this@FoodDetailsActivity

            // Food name
            tv_name.text = getFoodName(context)

            // Icons status
            iv_state_ok.isEnabled = getFoodStatus() == FoodStatus.SAFE
            iv_state_caution.isEnabled = getFoodStatus() == FoodStatus.WARNING
            iv_state_prohibited.isEnabled = getFoodStatus() == FoodStatus.PROHIBITED

            // Text status
            tv_state_ok.isEnabled = getFoodStatus() == FoodStatus.SAFE
            tv_state_caution.isEnabled = getFoodStatus() == FoodStatus.WARNING
            tv_state_prohibited.isEnabled = getFoodStatus() == FoodStatus.PROHIBITED

            // Minerals values
            tv_value_sodium.text = Mineral.SODIUM.getReadableValueFor(context, this)
            tv_value_magnesium.text = Mineral.MAGNESIUM.getReadableValueFor(context, this)
            tv_value_phosphorus.text = Mineral.PHOSPHORUS.getReadableValueFor(context, this)
            tv_value_potassium.text = Mineral.POTASSIUM.getReadableValueFor(context, this)
            tv_value_calcium.text = Mineral.CALCIUM.getReadableValueFor(context, this)
            tv_value_manganese.text = Mineral.MANGANESE.getReadableValueFor(context, this)
            tv_value_iron.text = Mineral.IRON.getReadableValueFor(context, this)
            tv_value_copper.text = Mineral.COPPER.getReadableValueFor(context, this)
            tv_value_zinc.text = Mineral.ZINC.getReadableValueFor(context, this)
            tv_value_selenium.text = Mineral.SELENIUM.getReadableValueFor(context, this)
            tv_value_iodine.text = Mineral.IODINE.getReadableValueFor(context, this)

        }
    }

}