package fr.yochi376.pregnancyfood.util

import android.content.Context
import android.content.Intent
import fr.yochi376.pregnancyfood.core.model.FoodGroup
import fr.yochi376.pregnancyfood.core.model.Mineral
import fr.yochi376.pregnancyfood.core.model.Vitamin
import fr.yochi376.pregnancyfood.ui.browser.BrowserActivity

object IntentFactory {

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    fun getBrowserIntent(context: Context,
                         foodGroup: FoodGroup = FoodGroup.ALL,
                         mineral: Mineral? = null,
                         vitamin: Vitamin? = null): Intent {
        val intent = Intent(context, BrowserActivity::class.java)
        intent.putExtra(BrowserActivity.EXTRA_FILTER_GROUP, foodGroup.name)
        mineral?.let { intent.putExtra(BrowserActivity.EXTRA_FILTER_MINERAL, it.name) }
        vitamin?.let { intent.putExtra(BrowserActivity.EXTRA_FILTER_VITAMIN, it.name) }
        return intent
    }

}