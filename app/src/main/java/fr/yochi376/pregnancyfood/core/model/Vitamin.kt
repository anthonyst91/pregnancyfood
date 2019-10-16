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
        R.drawable.ic_vitamin_k2);
    
    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////
    
    fun getReadableValueFor(food: FoodModel) = when (this) {
        B1 -> "${food.vitaminB1} $unit"
        B2 -> "${food.vitaminB2} $unit"
        B3 -> "${food.vitaminB3} $unit"
        B5 -> "${food.vitaminB5} $unit"
        B6 -> "${food.vitaminB6} $unit"
        B9 -> "${food.vitaminB9} $unit"
        B12 -> "${food.vitaminB12} $unit"
        C -> "${food.vitaminC} $unit"
        D -> "${food.vitaminD} $unit"
        E -> "${food.vitaminE} $unit"
        K1 -> "${food.vitaminK1} $unit"
        K2 -> "${food.vitaminK2} $unit"
    }

}