package fr.yochi376.pregnancyfood.ui.details

import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.*
import fr.yochi376.pregnancyfood.ui.base.BaseActivity
import fr.yochi376.pregnancyfood.util.Log
import kotlinx.android.synthetic.main.activity_food_details.*
import kotlinx.android.synthetic.main.activity_food_details_group.*
import kotlinx.android.synthetic.main.activity_food_details_minerals.*
import kotlinx.android.synthetic.main.activity_food_details_misc.*
import kotlinx.android.synthetic.main.activity_food_details_safety.*
import kotlinx.android.synthetic.main.activity_food_details_vitamins.*

class FoodDetailsActivity: BaseActivity() {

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

        fillViewContent()
    }

    ////////////////////////////////////////////
    // Implementation //////////////////////////
    ////////////////////////////////////////////

    override fun showBackArrow() = true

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

    private fun fillViewContent() {
        foodModel.run {

            val context = this@FoodDetailsActivity

            // Food name
            tv_name.text = getFoodName(context)

            // Food group
            iv_group_icon.setImageResource(getFoodGroup().icon1Res)
            tv_group_name.text = subGroup

            // Food safety
            iv_state_ok.isEnabled = getFoodStatus() == FoodStatus.SAFE
            iv_state_caution.isEnabled = getFoodStatus() == FoodStatus.CAUTION
            iv_state_prohibited.isEnabled = getFoodStatus() == FoodStatus.PROHIBITED

            tv_state_ok.isEnabled = getFoodStatus() == FoodStatus.SAFE
            tv_state_caution.isEnabled = getFoodStatus() == FoodStatus.CAUTION
            tv_state_prohibited.isEnabled = getFoodStatus() == FoodStatus.PROHIBITED

            val hasRisks = getFoodStatus() != FoodStatus.SAFE && risk.isNotEmpty()
            tv_risks.visibility = if (hasRisks) View.VISIBLE else View.GONE
            tv_risks.text = risk
            tv_risks.setTextColor(ContextCompat.getColor(context, getFoodStatus().colorRes))

            val hasInformation = getFoodStatus() != FoodStatus.SAFE && info.isNotEmpty()
            tv_info.visibility = if (hasInformation) View.VISIBLE else View.GONE
            tv_info.text = info
            tv_info.setTextColor(ContextCompat.getColor(context, getFoodStatus().colorRes))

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

            // Vitamins values
            tv_value_vitamin_b1.text = Vitamin.B1.getReadableValueFor(context, this)
            tv_value_vitamin_b2.text = Vitamin.B2.getReadableValueFor(context, this)
            tv_value_vitamin_b3.text = Vitamin.B3.getReadableValueFor(context, this)
            tv_value_vitamin_b5.text = Vitamin.B5.getReadableValueFor(context, this)
            tv_value_vitamin_b6.text = Vitamin.B6.getReadableValueFor(context, this)
            tv_value_vitamin_b9.text = Vitamin.B9.getReadableValueFor(context, this)
            tv_value_vitamin_b12.text = Vitamin.B12.getReadableValueFor(context, this)
            tv_value_vitamin_c.text = Vitamin.C.getReadableValueFor(context, this)
            tv_value_vitamin_d.text = Vitamin.D.getReadableValueFor(context, this)
            tv_value_vitamin_e.text = Vitamin.E.getReadableValueFor(context, this)
            tv_value_vitamin_k1.text = Vitamin.K1.getReadableValueFor(context, this)
            tv_value_vitamin_k2.text = Vitamin.K2.getReadableValueFor(context, this)

            // Miscellaneous components values
            tv_value_proteins.text = Misc.PROTEINS.getReadableValueFor(context, this)
            tv_value_raw_proteins.text = Misc.RAW_PROTEINS.getReadableValueFor(context, this)
            tv_value_carbohydrates.text = Misc.CARBOHYDRATES.getReadableValueFor(context, this)
            tv_value_sugar.text = Misc.SUGAR.getReadableValueFor(context, this)
            tv_value_starch.text = Misc.STARCH.getReadableValueFor(context, this)
            tv_value_fiber.text = Misc.FIBER.getReadableValueFor(context, this)
            tv_value_water.text = Misc.WATER.getReadableValueFor(context, this)
            tv_value_lipids.text = Misc.LIPIDS.getReadableValueFor(context, this)
            tv_value_sat_fatty_acids.text = Misc.SAT_FATTY_ACIDS.getReadableValueFor(context, this)
            tv_value_beta_carotene.text = Misc.BETA_CAROTENE.getReadableValueFor(context, this)
            tv_value_alcohol.text = Misc.ALCOHOL.getReadableValueFor(context, this)
            tv_value_organic_acids.text = Misc.ORGANIC_ACIDS.getReadableValueFor(context, this)
            tv_value_cholesterol.text = Misc.CHOLESTEROL.getReadableValueFor(context, this)

        }
    }

}