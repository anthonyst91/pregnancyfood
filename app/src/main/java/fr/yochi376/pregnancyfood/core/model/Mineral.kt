package fr.yochi376.pregnancyfood.core.model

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

    fun getReadableValueFor(food: FoodModel): String = when (this) {
        SODIUM -> "${food.sodium} $unit"
        MAGNESIUM -> "${food.magnesium} $unit"
        PHOSPHORUS -> "${food.phosphorus} $unit"
        POTASSIUM -> "${food.potassium} $unit"
        CALCIUM -> "${food.calcium} $unit"
        MANGANESE -> "${food.manganese} $unit"
        IRON -> "${food.iron} $unit"
        COPPER -> "${food.copper} $unit"
        ZINC -> "${food.zinc} $unit"
        SELENIUM -> "${food.selenium} $unit"
        IODINE -> "${food.iodine} $unit"
    }

}