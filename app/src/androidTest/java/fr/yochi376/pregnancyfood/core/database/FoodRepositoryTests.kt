package fr.yochi376.pregnancyfood.core.database

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import fr.yochi376.pregnancyfood.core.database.repository.FoodRepository
import fr.yochi376.pregnancyfood.core.model.FoodGroup
import fr.yochi376.pregnancyfood.core.model.FoodStatus
import org.junit.After
import org.junit.Assert
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.IOException
import java.util.concurrent.locks.ReentrantLock

@RunWith(AndroidJUnit4::class)
class FoodRepositoryTests {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private lateinit var repository: FoodRepository

    ////////////////////////////////////////////
    // Lifecycle ///////////////////////////////
    ////////////////////////////////////////////

    @Before
    fun createDb() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        repository = FoodRepository(context)
    }

    @After
    @Throws(IOException::class)
    fun closeDb() {
        repository.close()
    }

    ////////////////////////////////////////////
    // Tests ///////////////////////////////////
    ////////////////////////////////////////////

    @Test
    fun test_getAllFoods() {
        val lock = ReentrantLock()
        val condition = lock.newCondition()

        repository.getAllFoodsAsync { foods ->
            Assert.assertEquals(1296, foods.size)
            condition.signal()
        }

        condition.await()
    }

    ////////////////////////////////////////////
    // Tests ///////////////////////////////////
    ////////////////////////////////////////////

    @Test
    fun test_getFoodsByStatus_Safe() =
        test_getFoodByStatus(FoodStatus.SAFE)

    @Test
    fun test_getFoodsByStatus_Warning() =
        test_getFoodByStatus(FoodStatus.CAUTION)

    @Test
    fun test_getFoodsByStatus_Prohibited() =
        test_getFoodByStatus(FoodStatus.PROHIBITED)

    private fun test_getFoodByStatus(status: FoodStatus) {
        val lock = ReentrantLock()
        val condition = lock.newCondition()

        repository.getFoodsByStatusAsync(status) { foods ->
            foods.forEach { food ->
                if (food.status != status.key) {
                    Assert.fail()
                    condition.signal()
                }
            }
            condition.signal()
        }

        condition.await()
    }

    ////////////////////////////////////////////
    // Tests ///////////////////////////////////
    ////////////////////////////////////////////

    @Test
    fun test_getFoodsByGroup_Biscuits() =
        test_getFoodByGroup(FoodGroup.BISCUITS)

    @Test
    fun test_getFoodsByGroup_Fishes() =
        test_getFoodByGroup(FoodGroup.FISHES)

    @Test
    fun test_getFoodsByGroup_Meat() =
        test_getFoodByGroup(FoodGroup.MEAT)

    private fun test_getFoodByGroup(group: FoodGroup) {
        val lock = ReentrantLock()
        val condition = lock.newCondition()

        repository.getFoodsByGroupAsync(group) { foods ->
            foods.forEach { food ->
                if (food.group != group.key) {
                    Assert.fail()
                    condition.signal()
                }
            }
            condition.signal()
        }

        condition.await()
    }

}