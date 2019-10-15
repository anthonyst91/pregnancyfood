package fr.yochi376.pregnancyfood.core.database.dao

import androidx.room.Dao
import androidx.room.Query
import fr.yochi376.pregnancyfood.core.model.FoodModel

@Dao
interface FoodDao {

    @Query("SELECT * FROM ${FoodModel.TABLE_NAME} " +
            "ORDER BY col_8_en ASC")
    fun getAllFoods(): List<FoodModel>

    @Query("SELECT * FROM ${FoodModel.TABLE_NAME} " +
            "WHERE col_1 LIKE :status " +
            "ORDER BY col_8_en ASC")
    fun getFoodsByStatus(status: String): List<FoodModel>

    @Query("SELECT * FROM ${FoodModel.TABLE_NAME} " +
            "WHERE col_4 LIKE :group " +
            "ORDER BY col_8_en ASC")
    fun getFoodsByGroup(group: String): List<FoodModel>

    @Query("SELECT * FROM ${FoodModel.TABLE_NAME} " +
            "WHERE col_1 LIKE :status " +
            "AND col_4 LIKE :group " +
            "ORDER BY col_8_en ASC")
    fun getFoodsBy(status: String,
                   group: String): List<FoodModel>

}