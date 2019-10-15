package fr.yochi376.pregnancyfood.core.database.repository

import android.content.Context
import fr.yochi376.pregnancyfood.core.database.FoodDatabase
import fr.yochi376.pregnancyfood.core.database.dao.FoodDao
import fr.yochi376.pregnancyfood.core.model.*
import fr.yochi376.pregnancyfood.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class FoodRepository(context: Context) {

    ////////////////////////////////////////////
    // Constants ///////////////////////////////
    ////////////////////////////////////////////

    companion object {

        private const val TAG = "FoodRepository"

    }

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private var database: FoodDatabase = FoodDatabase.getInstance(context)

    private var foodDao: FoodDao

    ////////////////////////////////////////////
    // Constructors ////////////////////////////
    ////////////////////////////////////////////

    init {
        foodDao = database.foodDao()
    }

    ////////////////////////////////////////////
    // Lifecycle ///////////////////////////////
    ////////////////////////////////////////////

    fun close() {
        database.close()
    }

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    fun getAllFoods(listener: (List<FoodModel>) -> Unit) {
        Log.d(TAG, "getAllFood")

        CoroutineScope(Dispatchers.IO).launch {
            val result = foodDao.getAllFoods()
            withContext(Dispatchers.Main) {
                listener.invoke(result)
            }
        }
    }

    fun getFoodsByStatus(status: FoodStatus,
                         listener: (List<FoodModel>) -> Unit) {
        Log.d(TAG, "getFoodsByStatus: $status")

        if (status == FoodStatus.ALL) {
            getAllFoods(listener)

        } else {
            CoroutineScope(Dispatchers.IO).launch {
                val result = foodDao.getFoodsByStatus(status.key)
                withContext(Dispatchers.Main) {
                    listener.invoke(result)
                }
            }
        }
    }

    fun getFoodsByGroup(group: FoodGroup,
                        listener: (List<FoodModel>) -> Unit) {
        Log.d(TAG, "getFoodsByGroup: $group")

        if (group == FoodGroup.ALL) {
            getAllFoods(listener)

        } else {
            CoroutineScope(Dispatchers.IO).launch {
                val result = foodDao.getFoodsByGroup(group.key)
                withContext(Dispatchers.Main) {
                    listener.invoke(result)
                }
            }
        }
    }

    fun getFoodsBy(status: FoodStatus,
                   group: FoodGroup,
                   listener: (List<FoodModel>) -> Unit) {
        Log.d(TAG, "getFoodsBy.status: $status, group: $group")

        when {
            group == FoodGroup.ALL -> getFoodsByStatus(status, listener)

            status == FoodStatus.ALL -> getFoodsByGroup(group, listener)
            
            else -> CoroutineScope(Dispatchers.IO).launch {
                val result = foodDao.getFoodsBy(status.key, group.key)
                withContext(Dispatchers.Main) {
                    listener.invoke(result)
                }
            }
        }
    }

    ////////////////////////////////////////////
    // Sort Methods ////////////////////////////
    ////////////////////////////////////////////

    fun sortByMineralAsc(list: MutableList<FoodModel>,
                         mineral: Mineral) {
        //TODO order asc
    }

    fun sortByVitaminAsc(list: MutableList<FoodModel>,
                         vitamin: Vitamin) {
        //TODO order asc
    }

}