package fr.yochi376.pregnancyfood.core.model

import androidx.annotation.ColorRes
import androidx.annotation.DrawableRes
import fr.yochi376.pregnancyfood.R

enum class FoodStatus(val key: String,
                      @DrawableRes val iconRes: Int,
                      @ColorRes val colorRes: Int,
                      @ColorRes val colorClearRes: Int) {

    ALL("",
        0,
        0,
        0),

    SAFE("OK",
        R.drawable.ic_state_ok,
        R.color.color_safe,
        R.color.color_safe_clear),

    CAUTION("ATTENTION",
        R.drawable.ic_state_caution,
        R.color.color_caution,
        R.color.color_caution_clear),

    PROHIBITED("INTERDIT",
        R.drawable.ic_state_prohibited,
        R.color.color_prohibited,
        R.color.color_prohibited_clear)

}