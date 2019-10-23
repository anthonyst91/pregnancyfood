package fr.yochi376.pregnancyfood.core.database.repository

import android.content.Context
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.core.database.FoodDatabase
import fr.yochi376.pregnancyfood.core.database.dao.FoodDao
import fr.yochi376.pregnancyfood.core.model.*
import fr.yochi376.pregnancyfood.util.Log
import fr.yochi376.pregnancyfood.util.SearchUtils
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class FoodRepository(val context: Context) {

    ////////////////////////////////////////////
    // Constants ///////////////////////////////
    ////////////////////////////////////////////

    companion object {

        private const val TAG = "FoodRepository"

    }

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private val database: FoodDatabase by lazy {
        FoodDatabase.getInstance(context)
    }

    private val foodDao: FoodDao by lazy {
        database.foodDao()
    }

    private val language: String by lazy {
        context.getString(R.string.config_language)
    }

    ////////////////////////////////////////////
    // Lifecycle ///////////////////////////////
    ////////////////////////////////////////////

    fun close() {
        database.close()
    }

    ////////////////////////////////////////////
    // Business Methods - Asynchronous /////////
    ////////////////////////////////////////////

    fun getFoodByIdAsync(foodId: String,
                         listener: (FoodModel?) -> Unit) {
        Log.d(TAG, "getFoodByIdAsync: $foodId")

        CoroutineScope(Dispatchers.IO).launch {
            val result = foodDao.getFoodById(foodId)
            withContext(Dispatchers.Main) {
                listener.invoke(result)
            }
        }
    }

    fun getAllFoodsAsync(listener: (List<FoodModel>) -> Unit) {
        Log.d(TAG, "getAllFoodsAsync")

        CoroutineScope(Dispatchers.IO).launch {
            val result =
                if (language == "fr") foodDao.getAllFoodsFrench()
                else foodDao.getAllFoodsEnglish()
            withContext(Dispatchers.Main) {
                listener.invoke(result)
            }
        }
    }

    fun getFoodsByStatusAsync(status: FoodStatus,
                              listener: (List<FoodModel>) -> Unit) {
        Log.d(TAG, "getFoodsByStatusAsync: $status")

        if (status == FoodStatus.ALL) {
            getAllFoodsAsync(listener)

        } else {
            CoroutineScope(Dispatchers.IO).launch {
                val result =
                    if (language == "fr") foodDao.getFoodsByStatusFrench(status.key)
                    else foodDao.getFoodsByStatusEnglish(status.key)
                withContext(Dispatchers.Main) {
                    listener.invoke(result)
                }
            }
        }
    }

    fun getFoodsByGroupAsync(group: FoodGroup,
                             listener: (List<FoodModel>) -> Unit) {
        Log.d(TAG, "getFoodsByGroupAsync: $group")

        if (group == FoodGroup.ALL) {
            getAllFoodsAsync(listener)

        } else {
            CoroutineScope(Dispatchers.IO).launch {
                val result =
                    if (language == "fr") foodDao.getFoodsByGroupFrench(group.key)
                    else foodDao.getFoodsByGroupEnglish(group.key)
                withContext(Dispatchers.Main) {
                    listener.invoke(result)
                }
            }
        }
    }

    fun getFoodsByAsync(status: FoodStatus,
                        group: FoodGroup,
                        listener: (List<FoodModel>) -> Unit) {
        Log.d(TAG, "getFoodsByAsync.status: $status, group: $group")

        when {
            group == FoodGroup.ALL -> getFoodsByStatusAsync(status, listener)

            status == FoodStatus.ALL -> getFoodsByGroupAsync(group, listener)

            else -> CoroutineScope(Dispatchers.IO).launch {
                val result =
                    if (language == "fr") foodDao.getFoodsByFrench(status.key, group.key)
                    else foodDao.getFoodsByEnglish(status.key, group.key)
                withContext(Dispatchers.Main) {
                    listener.invoke(result)
                }
            }
        }
    }

    ////////////////////////////////////////////
    // Business Methods - Synchronous //////////
    ////////////////////////////////////////////

    fun getAllFoodsContaining(searchedText: String?): List<FoodModel> {
        Log.d(TAG, "getAllFoodsContaining.searchedText: $searchedText")

        return if (searchedText.isNullOrEmpty()) {
            if (language == "fr") foodDao.getAllFoodsFrench()
            else foodDao.getAllFoodsEnglish()

        } else {
            if (language == "fr") foodDao.getAllFoodsContainingFrench(searchedText)
            else foodDao.getAllFoodsContainingEnglish(searchedText)
        }
    }

    ////////////////////////////////////////////
    // Sort Methods ////////////////////////////
    ////////////////////////////////////////////

    fun sortByMineralAsc(list: MutableList<FoodModel>,
                         mineral: Mineral) {
        list.sortWith(Comparator { m1, m2 ->
            when (mineral) {
                Mineral.SODIUM -> m2.getSodiumValue().compareTo(m1.getSodiumValue())
                Mineral.MAGNESIUM -> m2.getMagnesiumValue().compareTo(m1.getMagnesiumValue())
                Mineral.PHOSPHORUS -> m2.getPhosphorusValue().compareTo(m1.getPhosphorusValue())
                Mineral.POTASSIUM -> m2.getPotassiumValue().compareTo(m1.getPotassiumValue())
                Mineral.CALCIUM -> m2.getCalciumValue().compareTo(m1.getCalciumValue())
                Mineral.MANGANESE -> m2.getManganeseValue().compareTo(m1.getManganeseValue())
                Mineral.IRON -> m2.getIronValue().compareTo(m1.getIronValue())
                Mineral.COPPER -> m2.getCopperValue().compareTo(m1.getCopperValue())
                Mineral.ZINC -> m2.getZincValue().compareTo(m1.getZincValue())
                Mineral.SELENIUM -> m2.getSeleniumValue().compareTo(m1.getSeleniumValue())
                Mineral.IODINE -> m2.getIodineValue().compareTo(m1.getIodineValue())
            }.toInt()
        })
    }

    fun sortByVitaminAsc(list: MutableList<FoodModel>,
                         vitamin: Vitamin) {
        list.sortWith(Comparator { v1, v2 ->
            when (vitamin) {
                Vitamin.A1 -> v2.getVitaminA1Value().compareTo(v1.getVitaminA1Value())
                Vitamin.A2 -> v2.getVitaminA2Value().compareTo(v1.getVitaminA2Value())
                Vitamin.B1 -> v2.getVitaminB1Value().compareTo(v1.getVitaminB1Value())
                Vitamin.B2 -> v2.getVitaminB2Value().compareTo(v1.getVitaminB2Value())
                Vitamin.B3 -> v2.getVitaminB3Value().compareTo(v1.getVitaminB3Value())
                Vitamin.B5 -> v2.getVitaminB5Value().compareTo(v1.getVitaminB5Value())
                Vitamin.B6 -> v2.getVitaminB6Value().compareTo(v1.getVitaminB6Value())
                Vitamin.B9 -> v2.getVitaminB9Value().compareTo(v1.getVitaminB9Value())
                Vitamin.B12 -> v2.getVitaminB12Value().compareTo(v1.getVitaminB12Value())
                Vitamin.C -> v2.getVitaminCValue().compareTo(v1.getVitaminCValue())
                Vitamin.D -> v2.getVitaminDValue().compareTo(v1.getVitaminDValue())
                Vitamin.E -> v2.getVitaminEValue().compareTo(v1.getVitaminEValue())
                Vitamin.K1 -> v2.getVitaminK1Value().compareTo(v1.getVitaminK1Value())
                Vitamin.K2 -> v2.getVitaminK2Value().compareTo(v1.getVitaminK2Value())
            }.toInt()
        })
    }

    fun filterFoodsAsync(list: List<FoodModel>,
                         _searchedText: String,
                         resultListener: (List<FoodModel>) -> Unit) {
        CoroutineScope(Dispatchers.IO).launch {
            val searchedText = SearchUtils.filterSpecialChars(_searchedText)

            val result = mutableListOf<FoodModel>()
            list.forEach { food ->
                if (food.getFoodName(context).contains(searchedText, true)) {
                    result.add(food)
                }
            }
            withContext(Dispatchers.Main) {
                resultListener.invoke(result)
            }
        }
    }

}