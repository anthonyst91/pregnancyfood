package fr.yochi376.pregnancyfood.util

import android.content.Context
import android.content.Intent
import fr.yochi376.pregnancyfood.core.model.FoodGroup
import fr.yochi376.pregnancyfood.core.model.FoodModel
import fr.yochi376.pregnancyfood.core.model.Mineral
import fr.yochi376.pregnancyfood.core.model.Vitamin
import fr.yochi376.pregnancyfood.ui.browser.BrowserActivity
import fr.yochi376.pregnancyfood.ui.details.FoodDetailsActivity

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

    fun getFoodDetailsIntent(context: Context,
                             food: FoodModel,
                             highLightMineral: Mineral? = null,
                             highLightVitamin: Vitamin? = null): Intent {
        val intent = Intent(context, FoodDetailsActivity::class.java)
        intent.putExtra(FoodDetailsActivity.EXTRA_FOOD, food)
        highLightMineral?.let { intent.putExtra(FoodDetailsActivity.EXTRA_HIGHLIGHT_MINERAL, it.name)}
        highLightVitamin?.let { intent.putExtra(FoodDetailsActivity.EXTRA_HIGHLIGHT_VITAMIN, it.name)}
        return intent
    }

}