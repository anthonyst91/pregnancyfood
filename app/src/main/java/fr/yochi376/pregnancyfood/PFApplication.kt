package fr.yochi376.pregnancyfood

import android.app.Application
import fr.yochi376.pregnancyfood.core.database.repository.FoodRepository
import fr.yochi376.pregnancyfood.util.Log
import com.google.android.gms.ads.initialization.InitializationStatus
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener
import com.google.android.gms.ads.MobileAds
import androidx.core.content.ContextCompat.getSystemService
import android.icu.lang.UCharacter.GraphemeClusterBreak.T



class PFApplication: Application() {

    ////////////////////////////////////////////
    // Constants ///////////////////////////////
    ////////////////////////////////////////////

    companion object {

        private const val TAG = "PFApplication"

        // Application Singleton pattern
        private lateinit var instance: PFApplication
        fun getInstance() = instance

        fun getFoodRepository() = getInstance().foodRepository

    }

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private val foodRepository: FoodRepository by lazy {
        FoodRepository(this)
    }

    ////////////////////////////////////////////
    // Lifecycle ///////////////////////////////
    ////////////////////////////////////////////

    override fun onCreate() {
        super.onCreate()
        Log.i(TAG, "onCreate")

        // Application Singleton pattern
        instance = this

        initAdMobs()
    }

    override fun onTerminate() {
        Log.i(TAG, "onTerminate")

        foodRepository.close()

        super.onTerminate()
    }

    ////////////////////////////////////////////
    // Private Methods /////////////////////////
    ////////////////////////////////////////////

    private fun initAdMobs() {
        MobileAds.initialize(this) {
            Log.i(TAG, "MobileAds.initialied")
        }
    }

}