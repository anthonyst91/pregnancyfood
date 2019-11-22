package fr.yochi376.pregnancyfood.core.model

import android.content.Context
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import fr.yochi376.pregnancyfood.R

enum class Mineral(val unit: String,
                   @StringRes val nameRes: Int,
                   @DrawableRes val iconRes: Int) {

    SODIUM("mg/100g",
        R.string.mineral_sodium,
        R.drawable.ic_sodium),

    MAGNESIUM("mg/100g",
        R.string.mineral_magnesium,
        R.drawable.ic_magnesium),

    PHOSPHORUS("mg/100g",
        R.string.mineral_phosphorus,
        R.drawable.ic_phosphorus),

    POTASSIUM("mg/100g",
        R.string.mineral_potassium,
        R.drawable.ic_potassium),

    CALCIUM("mg/100g",
        R.string.mineral_calcium,
        R.drawable.ic_calcium),

    MANGANESE("mg/100g",
        R.string.mineral_manganese,
        R.drawable.ic_manganese),

    IRON("mg/100g",
        R.string.mineral_iron,
        R.drawable.ic_iron),

    COPPER("mg/100g",
        R.string.mineral_copper,
        R.drawable.ic_copper),

    ZINC("mg/100g",
        R.string.mineral_zinc,
        R.drawable.ic_zinc),

    SELENIUM("μg/100g",
        R.string.mineral_selenium,
        R.drawable.ic_selenium),

    IODINE("μg/100g",
        R.string.mineral_iodine,
        R.drawable.ic_iodine);

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    fun getReadableValueFor(context: Context,
                            food: FoodModel): String = when (this) {
        SODIUM -> formatValue(context, food.sodium)
        MAGNESIUM -> formatValue(context, food.magnesium)
        PHOSPHORUS -> formatValue(context, food.phosphorus)
        POTASSIUM -> formatValue(context, food.potassium)
        CALCIUM -> formatValue(context, food.calcium)
        MANGANESE -> formatValue(context, food.manganese)
        IRON -> formatValue(context, food.iron)
        COPPER -> formatValue(context, food.copper)
        ZINC -> formatValue(context, food.zinc)
        SELENIUM -> formatValue(context, food.selenium)
        IODINE -> formatValue(context, food.iodine)
    }

    fun getAdvice(): AdviceModel = when (this) {
        SODIUM -> AdviceModel(R.string.mineral_sodium_advice, iconRes)
        MAGNESIUM -> AdviceModel(R.string.mineral_magnesium_advice, iconRes)
        PHOSPHORUS -> AdviceModel(R.string.mineral_phosphorus_advice, iconRes)
        POTASSIUM -> AdviceModel(R.string.mineral_potassium_advice, iconRes)
        CALCIUM -> AdviceModel(R.string.mineral_calcium_advice, iconRes)
        MANGANESE -> AdviceModel(R.string.mineral_manganese_advice, iconRes)
        IRON -> AdviceModel(R.string.mineral_iron_advice, iconRes)
        COPPER -> AdviceModel(R.string.mineral_copper_advice, iconRes)
        ZINC -> AdviceModel(R.string.mineral_zinc_advice, iconRes)
        SELENIUM -> AdviceModel(R.string.mineral_selenium_advice, iconRes)
        IODINE -> AdviceModel(R.string.mineral_iodine_advice, iconRes)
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