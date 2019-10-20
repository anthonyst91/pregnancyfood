package fr.yochi376.pregnancyfood.util.persistance

import android.content.Context
import android.content.SharedPreferences

class SharedPrefsManager(val context: Context) {

    ////////////////////////////////////////////
    // Constants ///////////////////////////////
    ////////////////////////////////////////////

    companion object {

        private const val SHARED_PREFS_KEY = "pregnancy-food-prefs"

        private const val KEY_APP_CONTENT_CAUTION_DIALOG = "key.app_content_caution_dialog"

    }

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    private val prefs: SharedPreferences by lazy {
        context.getSharedPreferences(SHARED_PREFS_KEY, Context.MODE_PRIVATE)
    }

    /**
     * Property flag to show or not the app content caution dialog
     * on start of the application.
     */
    var showAppContentCautionDialog: Boolean
        get() = prefs.getBoolean(KEY_APP_CONTENT_CAUTION_DIALOG, true)
        set(value) = prefs.edit().putBoolean(KEY_APP_CONTENT_CAUTION_DIALOG, value).apply()

}