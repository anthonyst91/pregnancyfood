package fr.yochi376.pregnancyfood.ui.details

import android.content.Context
import android.graphics.Typeface
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProviders
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.*
import fr.yochi376.pregnancyfood.ui.base.BaseActivity
import fr.yochi376.pregnancyfood.util.Log
import kotlinx.android.synthetic.main.activity_food_details.*
import kotlinx.android.synthetic.main.activity_food_details_energy.*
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
        const val EXTRA_FOOD_ID = "extra.food_id"
        const val EXTRA_HIGHLIGHT_MINERAL = "extra.highlight_mineral"
        const val EXTRA_HIGHLIGHT_VITAMIN = "extra.highlight_vitamin"

    }

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private lateinit var viewModel: FoodDetailsViewModel

    private val foodObserver = Observer<FoodModel?> { food ->
        food?.let { fillViewContent(food) }
    }

    ////////////////////////////////////////////
    // Lifecycle ///////////////////////////////
    ////////////////////////////////////////////

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_food_details)

        viewModel =
            ViewModelProviders.of(this).get(FoodDetailsViewModel::class.java)
    }

    override fun onStart() {
        super.onStart()

        viewModel.foodModel.observe(this, foodObserver)

        getExtras()
    }

    override fun onStop() {
        viewModel.foodModel.removeObserver(foodObserver)

        super.onStop()
    }

    ////////////////////////////////////////////
    // Implementation //////////////////////////
    ////////////////////////////////////////////

    override fun showBackArrow() = true

    ////////////////////////////////////////////
    // Private Methods /////////////////////////
    ////////////////////////////////////////////

    private fun getExtras() {
        require(intent?.extras?.containsKey(EXTRA_FOOD) == true ||
                intent?.extras?.containsKey(EXTRA_FOOD_ID) == true) {
            "missing extra '$EXTRA_FOOD' or '$EXTRA_FOOD_ID'"
        }

        intent.extras?.run {
            val foodModel: FoodModel? = getParcelable(EXTRA_FOOD)
            val foodId: String? = if (foodModel != null) null else getString(EXTRA_FOOD_ID)

            var highlightMineral: Mineral? = null
            if (containsKey(EXTRA_HIGHLIGHT_MINERAL)) {
                highlightMineral = Mineral.valueOf(getString(EXTRA_HIGHLIGHT_MINERAL, Mineral.CALCIUM.name))
            }

            var highlightVitamin: Vitamin? = null
            if (containsKey(EXTRA_HIGHLIGHT_VITAMIN)) {
                highlightVitamin = Vitamin.valueOf(getString(EXTRA_HIGHLIGHT_VITAMIN, Vitamin.D.name))
            }

            if (foodModel != null) {
                viewModel.init(foodModel, highlightMineral, highlightVitamin)

            } else if (!foodId.isNullOrEmpty()){
                viewModel.init(foodId, highlightMineral, highlightVitamin)
            }

            Log.i(TAG, "show details for $foodModel")
        }
    }

    private fun fillViewContent(food: FoodModel) {
        food.run {

            val context = this@FoodDetailsActivity

            // Food name

            tv_name.text = getFoodName(context)

            // Food group

            iv_group_icon.setImageResource(getFoodGroup().icon1Res)
            tv_group_name.text = getString(getFoodSubgroup().nameRes)

            // Food safety

            iv_state_ok.isEnabled = getFoodStatus() == FoodStatus.SAFE
            iv_state_caution.isEnabled = getFoodStatus() == FoodStatus.CAUTION
            iv_state_prohibited.isEnabled = getFoodStatus() == FoodStatus.PROHIBITED

            tv_state_ok.isEnabled = getFoodStatus() == FoodStatus.SAFE
            tv_state_caution.isEnabled = getFoodStatus() == FoodStatus.CAUTION
            tv_state_prohibited.isEnabled = getFoodStatus() == FoodStatus.PROHIBITED

            val hasRisks = getFoodStatus() != FoodStatus.SAFE && risk >= 0
            tv_risks.visibility = if (hasRisks) View.VISIBLE else View.GONE
            tv_risks.text = Risk.getReadableValueFor(context, this)
            tv_risks.setTextColor(ContextCompat.getColor(context, getFoodStatus().colorRes))

            val hasInformation = getFoodStatus() != FoodStatus.SAFE && info >= 0
            tv_info.visibility = if (hasInformation) View.VISIBLE else View.GONE
            tv_info.text = RiskInfo.getReadableValueFor(context, this)
            tv_info.setTextColor(ContextCompat.getColor(context, getFoodStatus().colorRes))

            // Minerals values

            fillMineralInto(context, this, Mineral.SODIUM, tv_value_sodium, tv_name_sodium)
            fillMineralInto(context, this, Mineral.MAGNESIUM, tv_value_magnesium, tv_name_magnesium)
            fillMineralInto(context, this, Mineral.PHOSPHORUS, tv_value_phosphorus, tv_name_phosphorus)
            fillMineralInto(context, this, Mineral.POTASSIUM, tv_value_potassium, tv_name_potassium)
            fillMineralInto(context, this, Mineral.CALCIUM, tv_value_calcium, tv_name_calcium)
            fillMineralInto(context, this, Mineral.MANGANESE, tv_value_manganese, tv_name_manganese)
            fillMineralInto(context, this, Mineral.IRON, tv_value_iron, tv_name_iron)
            fillMineralInto(context, this, Mineral.COPPER, tv_value_copper, tv_name_copper)
            fillMineralInto(context, this, Mineral.ZINC, tv_value_zinc, tv_name_zinc)
            fillMineralInto(context, this, Mineral.SELENIUM, tv_value_selenium, tv_name_selenium)
            fillMineralInto(context, this, Mineral.IODINE, tv_value_iodine, tv_name_iodine)

            // Vitamins values

            fillVitaminInto(context, this, Vitamin.A1, tv_value_vitamin_a1, tv_name_vitamin_a1)
            fillVitaminInto(context, this, Vitamin.A2, tv_value_vitamin_a2, tv_name_vitamin_a2)
            fillVitaminInto(context, this, Vitamin.B1, tv_value_vitamin_b1, tv_name_vitamin_b1)
            fillVitaminInto(context, this, Vitamin.B2, tv_value_vitamin_b2, tv_name_vitamin_b2)
            fillVitaminInto(context, this, Vitamin.B3, tv_value_vitamin_b3, tv_name_vitamin_b3)
            fillVitaminInto(context, this, Vitamin.B5, tv_value_vitamin_b5, tv_name_vitamin_b5)
            fillVitaminInto(context, this, Vitamin.B6, tv_value_vitamin_b6, tv_name_vitamin_b6)
            fillVitaminInto(context, this, Vitamin.B9, tv_value_vitamin_b9, tv_name_vitamin_b9)
            fillVitaminInto(context, this, Vitamin.B12, tv_value_vitamin_b12, tv_name_vitamin_b12)
            fillVitaminInto(context, this, Vitamin.C, tv_value_vitamin_c, tv_name_vitamin_c)
            fillVitaminInto(context, this, Vitamin.D, tv_value_vitamin_d, tv_name_vitamin_d)
            fillVitaminInto(context, this, Vitamin.E, tv_value_vitamin_e, tv_name_vitamin_e)
            fillVitaminInto(context, this, Vitamin.K1, tv_value_vitamin_k1, tv_name_vitamin_k1)
            fillVitaminInto(context, this, Vitamin.K2, tv_value_vitamin_k2, tv_name_vitamin_k2)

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
            tv_value_alcohol.text = Misc.ALCOHOL.getReadableValueFor(context, this)
            tv_value_organic_acids.text = Misc.ORGANIC_ACIDS.getReadableValueFor(context, this)
            tv_value_cholesterol.text = Misc.CHOLESTEROL.getReadableValueFor(context, this)

            // Energy values

            tv_value_energy_kj.text = Misc.ENERGY_KJ.getReadableValueFor(context, this)
            tv_value_energy_kcal.text = Misc.ENERGY_JONE_KCAL.getReadableValueFor(context, this)
            tv_value_energy_jone_kj.text = Misc.ENERGY_JONE_KJ.getReadableValueFor(context, this)
            tv_value_energy_jone_kcal.text = Misc.ENERGY_JONE_KCAL.getReadableValueFor(context, this)

        }
    }

    private fun fillMineralInto(context: Context,
                                food: FoodModel,
                                mineral: Mineral,
                                tvValue: TextView,
                                tvName: TextView) {
        tvValue.text = mineral.getReadableValueFor(context, food)

        if (viewModel.highlightMineral.value == mineral) {
            tvValue.setTypeface(tvValue.typeface, Typeface.BOLD)
            tvName.setTypeface(tvName.typeface, Typeface.BOLD)
        }
    }

    private fun fillVitaminInto(context: Context,
                                food: FoodModel,
                                vitamin: Vitamin,
                                tvValue: TextView,
                                tvName: TextView) {
        tvValue.text = vitamin.getReadableValueFor(context, food)

        if (viewModel.highlightVitamin.value == vitamin) {
            tvValue.setTypeface(tvValue.typeface, Typeface.BOLD)
            tvName.setTypeface(tvName.typeface, Typeface.BOLD)
        }
    }

}