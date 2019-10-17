package fr.yochi376.pregnancyfood.core.database

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import fr.yochi376.pregnancyfood.core.database.dao.FoodDao
import fr.yochi376.pregnancyfood.core.model.FoodGroup
import fr.yochi376.pregnancyfood.core.model.FoodStatus
import org.junit.After
import org.junit.Assert
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.IOException

@RunWith(AndroidJUnit4::class)
class FoodDatabaseTests {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private lateinit var db: FoodDatabase

    private lateinit var foodDao: FoodDao

    ////////////////////////////////////////////
    // Lifecycle ///////////////////////////////
    ////////////////////////////////////////////

    @Before
    fun createDb() {
        val context = ApplicationProvider.getApplicationContext<Context>()

        db = FoodDatabase.getInstance(context)

        foodDao = db.foodDao()
    }

    @After
    @Throws(IOException::class)
    fun closeDb() {
        db.close()
    }

    ////////////////////////////////////////////
    // Tests ///////////////////////////////////
    ////////////////////////////////////////////

    @Test
    fun test_getAllFoods() {
        val foods = foodDao.getAllFoodsEnglish()
        Assert.assertEquals(1296, foods.size)
    }

    ////////////////////////////////////////////
    // Tests ///////////////////////////////////
    ////////////////////////////////////////////

    @Test
    fun test_getFoodsByStatus_Safe() {
        val foods = foodDao.getFoodsByStatusEnglish(FoodStatus.SAFE.key)
        foods.forEach { food ->
            if (food.status != FoodStatus.SAFE.key) Assert.fail()
        }
    }

    @Test
    fun test_getFoodsByStatus_Warning() {
        val foods = foodDao.getFoodsByStatusEnglish(FoodStatus.CAUTION.key)
        foods.forEach { food ->
            if (food.status != FoodStatus.CAUTION.key) Assert.fail()
        }
    }

    @Test
    fun test_getFoodsByStatus_Prohibited() {
        val foods = foodDao.getFoodsByStatusEnglish(FoodStatus.PROHIBITED.key)
        foods.forEach { food ->
            if (food.status != FoodStatus.PROHIBITED.key) Assert.fail()
        }
    }

    ////////////////////////////////////////////
    // Tests ///////////////////////////////////
    ////////////////////////////////////////////

    @Test
    fun test_getFoodsByGroup_Biscuits() {
        val foods = foodDao.getFoodsByGroupEnglish(FoodGroup.BISCUITS.key)
        foods.forEach { food ->
            if (food.group != FoodGroup.BISCUITS.key) Assert.fail()
        }
    }

    @Test
    fun test_getFoodsByGroup_Fishes() {
        val foods = foodDao.getFoodsByGroupEnglish(FoodGroup.FISHES.key)
        foods.forEach { food ->
            if (food.group != FoodGroup.FISHES.key) Assert.fail()
        }
    }

    @Test
    fun test_getFoodsByGroup_Meat() {
        val foods = foodDao.getFoodsByGroupEnglish(FoodGroup.MEAT.key)
        foods.forEach { food ->
            if (food.group != FoodGroup.MEAT.key) Assert.fail()
        }
    }

}