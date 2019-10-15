package fr.yochi376.pregnancyfood.core.model

import androidx.annotation.DrawableRes
import fr.yochi376.pregnancyfood.R

enum class FoodStatus(val key: String,
                      @DrawableRes val iconRes: Int) {

    ALL("",
        0),

    SAFE("OK",
        R.drawable.ic_state_ok),

    WARNING("ATTENTION",
        R.drawable.ic_state_caution),

    PROHIBITED("INTERDIT",
        R.drawable.ic_state_prohibited)

}