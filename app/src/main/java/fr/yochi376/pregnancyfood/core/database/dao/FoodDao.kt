package fr.yochi376.pregnancyfood.core.database.dao

import androidx.room.Dao
import androidx.room.Query
import fr.yochi376.pregnancyfood.core.model.FoodModel

@Dao
interface FoodDao {

    @Query("SELECT * FROM ${FoodModel.TABLE_NAME}")
    fun getAllFoods(): List<FoodModel>

    @Query("SELECT * FROM ${FoodModel.TABLE_NAME} " +
            "WHERE col_1 LIKE :status")
    fun getFoodsByStatus(status: String): List<FoodModel>

    @Query("SELECT * FROM ${FoodModel.TABLE_NAME} " +
            "WHERE col_4 LIKE :group")
    fun getFoodsByGroup(group: String): List<FoodModel>

}