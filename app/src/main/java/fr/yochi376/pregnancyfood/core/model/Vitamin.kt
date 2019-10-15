package fr.yochi376.pregnancyfood.core.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import fr.yochi376.pregnancyfood.R

enum class Vitamin(val unit: String,
                   @StringRes val nameRes: Int,
                   @DrawableRes val iconRes: Int) {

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
        R.drawable.ic_vitamin_k2)

}