package fr.yochi376.pregnancyfood.ui.details

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.FoodModel
import fr.yochi376.pregnancyfood.core.model.FoodStatus
import fr.yochi376.pregnancyfood.util.Log
import kotlinx.android.synthetic.main.activity_food_details.*
import java.lang.IllegalArgumentException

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
        if (intent?.extras?.containsKey(EXTRA_FOOD) == false) {
            throw IllegalArgumentException("missing extra 'food'")
        }

        foodModel = intent.extras!!.getParcelable(EXTRA_FOOD)!!

        Log.i(TAG, "show details for $foodModel")
    }

    private fun initTitle() {
        title = foodModel.getFoodName(this)
    }

    private fun fillViewContent() {
        foodModel.run {

            // Icons status
            iv_state_ok.isEnabled = getFoodStatus() == FoodStatus.SAFE
            iv_state_caution.isEnabled = getFoodStatus() == FoodStatus.WARNING
            iv_state_prohibited.isEnabled = getFoodStatus() == FoodStatus.PROHIBITED

        }
    }

}