package fr.yochi376.pregnancyfood.ui.base

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import fr.yochi376.pregnancyfood.PFApplication
import fr.yochi376.pregnancyfood.core.database.repository.FoodRepository
import fr.yochi376.pregnancyfood.core.model.*
import fr.yochi376.pregnancyfood.util.Log

@Suppress("PropertyName")
abstract class BaseViewModel: ViewModel() {

    ////////////////////////////////////////////
    // Constants ///////////////////////////////
    ////////////////////////////////////////////

    companion object {

        private const val TAG = "BaseViewModel"

    }

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    protected  val foodRepository: FoodRepository by lazy {
        PFApplication.getFoodRepository()
    }

    protected  var originFoods: List<FoodModel>? = null

    protected val _foods = MutableLiveData<List<FoodModel>?>()
    val foods: LiveData<List<FoodModel>?> = _foods

    protected val _searchedText = MutableLiveData<String?>().apply { value = "" }

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    fun loadFoods(foodGroup: FoodGroup = FoodGroup.ALL,
                  mineral: Mineral? = null,
                  vitamin: Vitamin? = null) {
        // Get only safe food when filtered by mineral / vitamin
        val status = when {
            mineral != null || vitamin != null -> FoodStatus.SAFE
            else -> FoodStatus.ALL
        }

        foodRepository.getFoodsByAsync(status, foodGroup) {
            val result = it.toMutableList()

            mineral?.let { m ->
                foodRepository.sortByMineralAsc(result, m)
            }

            vitamin?.let { v ->
                foodRepository.sortByVitaminAsc(result, v)
            }

            originFoods = result

            Log.d(TAG, "loadFoods.done")
            onFoodsLoaded()
        }
    }

    ////////////////////////////////////////////
    // Abstract Methods ////////////////////////
    ////////////////////////////////////////////

    /**
     * Method called on foods loaded
     */
    abstract fun onFoodsLoaded()

}