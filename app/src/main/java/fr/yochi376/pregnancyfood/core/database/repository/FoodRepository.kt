package fr.yochi376.pregnancyfood.core.database.repository

import android.content.Context
import fr.yochi376.pregnancyfood.core.database.FoodDatabase
import fr.yochi376.pregnancyfood.core.database.dao.FoodDao
import fr.yochi376.pregnancyfood.core.model.FoodGroup
import fr.yochi376.pregnancyfood.core.model.FoodModel
import fr.yochi376.pregnancyfood.core.model.FoodStatus
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class FoodRepository(context: Context) {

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
        CoroutineScope(Dispatchers.IO).launch {
            val result = foodDao.getAllFoods()
            listener.invoke(result)
        }
    }

    fun getFoodsByStatus(status: FoodStatus,
                         listener: (List<FoodModel>) -> Unit) {
        CoroutineScope(Dispatchers.IO).launch {
            val result = foodDao.getFoodsByStatus(status.key)
            listener.invoke(result)
        }
    }

    fun getFoodsByGroup(group: FoodGroup,
                        listener: (List<FoodModel>) -> Unit) {
        CoroutineScope(Dispatchers.IO).launch {
            val result = foodDao.getFoodsByGroup(group.key)
            listener.invoke(result)
        }
    }

}