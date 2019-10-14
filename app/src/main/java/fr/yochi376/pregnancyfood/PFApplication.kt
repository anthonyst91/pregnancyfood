package fr.yochi376.pregnancyfood

import android.app.Application
import fr.yochi376.pregnancyfood.core.database.FoodDatabase
import fr.yochi376.pregnancyfood.util.Log

class PFApplication: Application() {

    ////////////////////////////////////////////
    // Constants ///////////////////////////////
    ////////////////////////////////////////////

    companion object {

        private const val TAG = "PFApplication"

    }

    ////////////////////////////////////////////
    // Lifecycle ///////////////////////////////
    ////////////////////////////////////////////

    override fun onCreate() {
        super.onCreate()
        Log.i(TAG, "onCreate")

        FoodDatabase.getInstance(this)
    }

}