package fr.yochi376.pregnancyfood.core.model

import android.content.Context
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import fr.yochi376.pregnancyfood.R

enum class Misc(val unit: String,
                @StringRes val nameRes: Int,
                @DrawableRes val iconRes: Int) {

    PROTEINS("g/100g",
        R.string.misc_proteins,
        R.drawable.ic_launcher_background),

    RAW_PROTEINS("g/100g",
        R.string.misc_raw_proteins,
        R.drawable.ic_launcher_background),

    CARBOHYDRATES("g/100g",
        R.string.misc_carbohydrates,
        R.drawable.ic_launcher_background),

    SUGAR("g/100g",
        R.string.misc_sugar,
        R.drawable.ic_launcher_background),

    STARCH("g/100g",
        R.string.misc_starch,
        R.drawable.ic_launcher_background),

    FIBER("g/100g",
        R.string.misc_fiber,
        R.drawable.ic_launcher_background),

    WATER("g/100g",
        R.string.misc_water,
        R.drawable.ic_launcher_background),

    LIPIDS("g/100g",
        R.string.misc_lipids,
        R.drawable.ic_launcher_background),

    SAT_FATTY_ACIDS("g/100g",
        R.string.misc_sat_fatty_acids,
        R.drawable.ic_launcher_background),

    BETA_CAROTENE("μg/100g",
        R.string.misc_beta_carotene,
        R.drawable.ic_launcher_background),

    ALCOHOL("g/100g",
        R.string.misc_alcohol,
        R.drawable.ic_launcher_background),

    ORGANIC_ACIDS("g/100g",
        R.string.misc_organic_acids,
        R.drawable.ic_launcher_background),

    CHOLESTEROL("mg/100g",
        R.string.misc_cholesterol,
        R.drawable.ic_launcher_background),

    ENERGY_KJ("kJ/100g",
        R.string.misc_energy,
        R.drawable.ic_launcher_background),

    ENERGY_KCAL("kcal/100g",
        R.string.misc_energy,
        R.drawable.ic_launcher_background),

    ENERGY_JONE_KJ("kJ/100g",
        R.string.misc_energy_jone,
        R.drawable.ic_launcher_background),

    ENERGY_JONE_KCAL("kcal/100g",
        R.string.misc_energy_jone,
        R.drawable.ic_launcher_background);

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    fun getReadableValueFor(context: Context,
                            food: FoodModel): String = when (this) {
        PROTEINS -> formatValue(context, food.protein)
        RAW_PROTEINS -> formatValue(context, food.rawProtein)
        CARBOHYDRATES -> formatValue(context, food.carbohydrates)
        SUGAR -> formatValue(context, food.sugar)
        STARCH -> formatValue(context, food.starch)
        FIBER -> formatValue(context, food.fiber)
        WATER -> formatValue(context, food.water)
        LIPIDS -> formatValue(context, food.lipids)
        SAT_FATTY_ACIDS -> formatValue(context, food.saturatedFattyAcids)
        BETA_CAROTENE -> formatValue(context, food.betaCarotene)
        ALCOHOL -> formatValue(context, food.alcohol)
        ORGANIC_ACIDS -> formatValue(context, food.organicAcids)
        CHOLESTEROL -> formatValue(context, food.cholesterol)
        ENERGY_KJ -> formatValue(context, food.energyKj)
        ENERGY_KCAL -> formatValue(context, food.energyKcal)
        ENERGY_JONE_KJ -> formatValue(context, food.energyJonesKj)
        ENERGY_JONE_KCAL -> formatValue(context, food.energyJonesKcal)
    }

    ////////////////////////////////////////////
    // Private Methods /////////////////////////
    ////////////////////////////////////////////

    private fun formatValue(context: Context,
                            value: String): String =
        when (value) {
            "-" -> "-"
            "0" -> "-"
            "traces" -> context.getString(R.string.traces)
            else -> "$value $unit"
        }

}