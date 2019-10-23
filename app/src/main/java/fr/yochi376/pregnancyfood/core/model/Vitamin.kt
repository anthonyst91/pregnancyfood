package fr.yochi376.pregnancyfood.core.model

import android.content.Context
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import fr.yochi376.pregnancyfood.R

enum class Vitamin(val unit: String,
                   @StringRes val nameRes: Int,
                   @DrawableRes val iconRes: Int) {

    A1("μg/100g",
        R.string.vitamin_a1,
        R.drawable.ic_vitamin_a1),

    A2("μg/100g",
        R.string.vitamin_a2,
        R.drawable.ic_vitamin_a2),

    B1("mg/100g",
        R.string.vitamin_b1,
        R.drawable.ic_vitamin_b1),

    B2("mg/100g",
        R.string.vitamin_b2,
        R.drawable.ic_vitamin_b2),

    B3("mg/100g",
        R.string.vitamin_b3,
        R.drawable.ic_vitamin_b3),

    B5("mg/100g",
        R.string.vitamin_b5,
        R.drawable.ic_vitamin_b5),

    B6("mg/100g",
        R.string.vitamin_b6,
        R.drawable.ic_vitamin_b6),

    B9("μg/100g",
        R.string.vitamin_b9,
        R.drawable.ic_vitamin_b9),

    B12("μg/100g",
        R.string.vitamin_b12,
        R.drawable.ic_vitamin_b12),

    C("mg/100g",
        R.string.vitamin_c,
        R.drawable.ic_vitamin_c),

    D("μg/100g",
        R.string.vitamin_d,
        R.drawable.ic_vitamin_d),

    E("mg/100g",
        R.string.vitamin_e,
        R.drawable.ic_vitamin_e),

    K1("μg/100g",
        R.string.vitamin_k1,
        R.drawable.ic_vitamin_k1),

    K2("μg/100g",
        R.string.vitamin_k2,
        R.drawable.ic_vitamin_k2);

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    fun getReadableValueFor(context: Context,
                            food: FoodModel) = when (this) {
        A1 -> formatValue(context, food.betaCarotene)
        A2 -> formatValue(context, food.vitaminAretinol)
        B1 -> formatValue(context, food.vitaminB1)
        B2 -> formatValue(context, food.vitaminB2)
        B3 -> formatValue(context, food.vitaminB3)
        B5 -> formatValue(context, food.vitaminB5)
        B6 -> formatValue(context, food.vitaminB6)
        B9 -> formatValue(context, food.vitaminB9)
        B12 -> formatValue(context, food.vitaminB12)
        C -> formatValue(context, food.vitaminC)
        D -> formatValue(context, food.vitaminD)
        E -> formatValue(context, food.vitaminE)
        K1 -> formatValue(context, food.vitaminK1)
        K2 -> formatValue(context, food.vitaminK2)
    }

    fun getAdvice(): AdviceModel = when (this) {
        A1 -> AdviceModel(R.string.vitamin_a1_advice, iconRes)
        A2 -> AdviceModel(R.string.vitamin_a2_advice, iconRes)
        B1 -> AdviceModel(R.string.vitamin_b1_advice, iconRes)
        B2 -> AdviceModel(R.string.vitamin_b2_advice, iconRes)
        B3 -> AdviceModel(R.string.vitamin_b3_advice, iconRes)
        B5 -> AdviceModel(R.string.vitamin_b5_advice, iconRes)
        B6 -> AdviceModel(R.string.vitamin_b6_advice, iconRes)
        B9 -> AdviceModel(R.string.vitamin_b9_advice, iconRes)
        B12 -> AdviceModel(R.string.vitamin_b12_advice, iconRes)
        C -> AdviceModel(R.string.vitamin_c_advice, iconRes)
        D -> AdviceModel(R.string.vitamin_d_advice, iconRes)
        E -> AdviceModel(R.string.vitamin_e_advice, iconRes)
        K1 -> AdviceModel(R.string.vitamin_k1_advice, iconRes)
        K2 -> AdviceModel(R.string.vitamin_k2_advice, iconRes)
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