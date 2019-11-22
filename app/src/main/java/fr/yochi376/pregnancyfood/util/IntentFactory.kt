package fr.yochi376.pregnancyfood.util

import android.content.Context
import android.content.Intent
import android.net.Uri
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.model.*
import fr.yochi376.pregnancyfood.ui.browser.BrowserActivity
import fr.yochi376.pregnancyfood.ui.details.FoodDetailsActivity


object IntentFactory {

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    /**
     * Get browser activity intent
     *
     * @param context The context
     * @param foodGroup The food group filter
     * @param mineral The mineral filter
     * @param vitamin The vitamin filter
     * @param advice Optional advice to be displayed at the top of the list
     */
    fun getBrowserIntent(context: Context,
                         foodGroup: FoodGroup = FoodGroup.ALL,
                         mineral: Mineral? = null,
                         vitamin: Vitamin? = null,
                         advice: AdviceModel? = null): Intent {
        val intent = Intent(context, BrowserActivity::class.java)
        intent.putExtra(BrowserActivity.EXTRA_FILTER_GROUP, foodGroup.name)
        mineral?.let { intent.putExtra(BrowserActivity.EXTRA_FILTER_MINERAL, it.name) }
        vitamin?.let { intent.putExtra(BrowserActivity.EXTRA_FILTER_VITAMIN, it.name) }
        advice?.let { intent.putExtra(BrowserActivity.EXTRA_ADVICE, advice) }
        return intent
    }

    /**
     * Get food details activity intent, passing the food model object itself
     *
     * @param context The context
     * @param food The food to display info from
     * @param highLightMineral The mineral filter
     * @param highLightVitamin The vitamin filter
     */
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

    /**
     * Get food details activity intent, passing the food id only
     *
     * @param context The context
     * @param foodId The food id of the food to display info from
     * @param highLightMineral The mineral filter
     * @param highLightVitamin The vitamin filter
     */
    fun getFoodDetailsIntent(context: Context,
                             foodId: String,
                             highLightMineral: Mineral? = null,
                             highLightVitamin: Vitamin? = null): Intent {
        val intent = Intent(context, FoodDetailsActivity::class.java)
        intent.putExtra(FoodDetailsActivity.EXTRA_FOOD_ID, foodId)
        highLightMineral?.let { intent.putExtra(FoodDetailsActivity.EXTRA_HIGHLIGHT_MINERAL, it.name)}
        highLightVitamin?.let { intent.putExtra(FoodDetailsActivity.EXTRA_HIGHLIGHT_VITAMIN, it.name)}
        return intent
    }

    /**
     * Get browser intent, passing website URL
     *
     * @param link The website URL
     */
    fun getBrowseIntent(link: String): Intent {
        val intent = Intent(Intent.ACTION_VIEW)
        intent.data = Uri.parse(link)
        return intent
    }

    /**
     * Get email intent, passing the recipient email address
     *
     * @param context The context
     * @param email The recipient email address
     */
    fun getEmailIntent(context: Context,
                       email: String): Intent {
        val intent = Intent(Intent.ACTION_SEND)
        intent.type = "message/rfc822"
        intent.putExtra(Intent.EXTRA_EMAIL, email)
        intent.putExtra(Intent.EXTRA_SUBJECT, context.getString(R.string.info_email_subject))

        return Intent.createChooser(intent, context.getString(R.string.info_email_choose))
    }

}