package fr.yochi376.pregnancyfood.core.database.dao

import androidx.room.Dao
import androidx.room.Query
import fr.yochi376.pregnancyfood.core.model.FoodModel

@Dao
interface FoodDao {

    ////////////////////////////////////////////
    // Business Methods - No language //////////
    ////////////////////////////////////////////

    @Query("SELECT * FROM ${FoodModel.TABLE_NAME} " +
            "WHERE food_id LIKE :foodId")
    fun getFoodById(foodId: String): FoodModel?

    ////////////////////////////////////////////
    // Business Methods - English //////////////
    ////////////////////////////////////////////

    @Query("SELECT * FROM ${FoodModel.TABLE_NAME} " +
            "ORDER BY name_en ASC")
    fun getAllFoodsEnglish(): List<FoodModel>

    @Query("SELECT * FROM ${FoodModel.TABLE_NAME} " +
            "WHERE name_en LIKE '%' || :searchedText || '%' " +
            "ORDER BY name_en ASC")
    fun getAllFoodsContainingEnglish(searchedText: String): List<FoodModel>

    @Query("SELECT * FROM ${FoodModel.TABLE_NAME} " +
            "WHERE status LIKE :status " +
            "ORDER BY name_en ASC")
    fun getFoodsByStatusEnglish(status: Int): List<FoodModel>

    @Query("SELECT * FROM ${FoodModel.TABLE_NAME} " +
            "WHERE food_group LIKE :foodGroup " +
            "ORDER BY name_en ASC")
    fun getFoodsByGroupEnglish(foodGroup: String): List<FoodModel>

    @Query("SELECT * FROM ${FoodModel.TABLE_NAME} " +
            "WHERE status LIKE :status " +
            "AND food_group LIKE :foodGroup " +
            "ORDER BY name_en ASC")
    fun getFoodsByEnglish(status: Int,
                          foodGroup: String): List<FoodModel>

    ////////////////////////////////////////////
    // Business Methods - French ///////////////
    ////////////////////////////////////////////

    @Query("SELECT * FROM ${FoodModel.TABLE_NAME} " +
            "ORDER BY name_fr ASC")
    fun getAllFoodsFrench(): List<FoodModel>

    @Query("SELECT * FROM ${FoodModel.TABLE_NAME} " +
            "WHERE name_fr LIKE '%' || :searchedText || '%' " +
            "ORDER BY name_fr ASC")
    fun getAllFoodsContainingFrench(searchedText: String): List<FoodModel>

    @Query("SELECT * FROM ${FoodModel.TABLE_NAME} " +
            "WHERE status LIKE :status " +
            "ORDER BY name_fr ASC")
    fun getFoodsByStatusFrench(status: Int): List<FoodModel>

    @Query("SELECT * FROM ${FoodModel.TABLE_NAME} " +
            "WHERE food_group LIKE :foodGroup " +
            "ORDER BY name_fr ASC")
    fun getFoodsByGroupFrench(foodGroup: String): List<FoodModel>

    @Query("SELECT * FROM ${FoodModel.TABLE_NAME} " +
            "WHERE status LIKE :status " +
            "AND food_group LIKE :foodGroup " +
            "ORDER BY name_fr ASC")
    fun getFoodsByFrench(status: Int,
                         foodGroup: String): List<FoodModel>

}