package fr.yochi376.pregnancyfood.core.model

import androidx.annotation.ColorRes
import androidx.annotation.DrawableRes
import fr.yochi376.pregnancyfood.R

enum class FoodStatus(val key: String,
                      @DrawableRes val iconRes: Int,
                      @ColorRes val colorRes: Int) {

    ALL("",
        0,
        0),

    SAFE("OK",
        R.drawable.ic_state_ok,
        R.color.color_safe),

    CAUTION("ATTENTION",
        R.drawable.ic_state_caution,
        R.color.color_caution),

    PROHIBITED("INTERDIT",
        R.drawable.ic_state_prohibited,
        R.color.color_prohibited)

}