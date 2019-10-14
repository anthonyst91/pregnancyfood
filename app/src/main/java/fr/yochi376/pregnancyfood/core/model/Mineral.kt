package fr.yochi376.pregnancyfood.core.model

import androidx.annotation.DrawableRes
import fr.yochi376.pregnancyfood.R

enum class Mineral(val unit: String,
                   @DrawableRes val iconRes: Int) {

    SODIUM("mg/100g",
        R.drawable.ic_sodium),

    MAGNESIUM("mg/100g",
        R.drawable.ic_magnesium),

    PHOSPHORUS("mg/100g",
        R.drawable.ic_phosphorus),

    POTASSIUM("mg/100g",
        R.drawable.ic_potassium),

    CALCIUM("mg/100g",
        R.drawable.ic_calcium),

    MANGANESE("mg/100g",
        R.drawable.ic_manganese),

    IRON("mg/100g",
        R.drawable.ic_iron),

    COPPER("mg/100g",
        R.drawable.ic_copper),

    ZINC("mg/100g",
        R.drawable.ic_zinc),

    SELENIUM("μg/100g",
        R.drawable.ic_selenium),

    IODINE("μg/100g",
        R.drawable.ic_iodine)

}