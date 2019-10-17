package fr.yochi376.pregnancyfood.core.model

import android.content.Context
import androidx.annotation.StringRes
import fr.yochi376.pregnancyfood.R

enum class Risk(val id: Int,
                @StringRes val nameRes: Int) {

    NONE(
        -1,
        R.string.risk_none),

    PREMATURE_DELIVERY(
        1,
        R.string.risk_premature_delivery),

    ALCOHOLIC_FETUS(
        2,
        R.string.risk_alcoholic_fetus),

    PREGNANCY_COMPLICATION(
        3,
        R.string.risk_pregnancy_complication),

    LISTERIOSIS(
        4,
        R.string.risk_listeriosis),

    /* id 5 is free */

    LISTERIOSIS_AND_SALMONELLOSIS(
        6,
        R.string.risk_listeriosis_and_salmonellosis),

    LISTERIOSIS_AND_TOXOPLASMOSIS(
        7,
        R.string.risk_listeriosis_and_toxoplasmosis),

    FETUS_DEFORMATION(
        8,
        R.string.risk_fetus_deformation),

    HORMONAL_PROBLEMS(
        9,
        R.string.risk_hormonal_problems),

    CONTAINS_RAW_HAM(
        10,
        R.string.risk_contains_raw_ham),

    TOXOPLASMOSIS(
        11,
        R.string.risk_toxoplasmosis);

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    companion object {

        fun getReadableValueFor(context: Context,
                                food: FoodModel): String =
            context.getString(getRiskForId(food.risk).nameRes)

        private fun getRiskForId(id: Int): Risk {
            values().forEach { risk ->
                if (risk.id == id) {
                    return risk
                }
            }
            return NONE
        }

    }

}