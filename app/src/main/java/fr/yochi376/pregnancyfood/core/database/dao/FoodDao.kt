package fr.yochi376.pregnancyfood.core.database.dao

import androidx.room.Dao
import androidx.room.Query
import fr.yochi376.pregnancyfood.core.model.FoodModel

@Dao
interface FoodDao {

    @Query("SELECT * FROM ${FoodModel.TABLE_NAME} " +
            "ORDER BY name_en ASC")
    fun getAllFoods(): List<FoodModel>

    @Query("SELECT * FROM ${FoodModel.TABLE_NAME} " +
            "WHERE status LIKE :status " +
            "ORDER BY name_en ASC")
    fun getFoodsByStatus(status: Int): List<FoodModel>

    @Query("SELECT * FROM ${FoodModel.TABLE_NAME} " +
            "WHERE food_group LIKE :foodGroup " +
            "ORDER BY name_en ASC")
    fun getFoodsByGroup(foodGroup: String): List<FoodModel>

    @Query("SELECT * FROM ${FoodModel.TABLE_NAME} " +
            "WHERE status LIKE :status " +
            "AND food_group LIKE :foodGroup " +
            "ORDER BY name_en ASC")
    fun getFoodsBy(status: Int,
                   foodGroup: String): List<FoodModel>

}