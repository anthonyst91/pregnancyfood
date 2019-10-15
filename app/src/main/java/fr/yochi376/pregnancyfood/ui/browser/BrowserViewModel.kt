package fr.yochi376.pregnancyfood.ui.browser

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import fr.yochi376.pregnancyfood.PFApplication
import fr.yochi376.pregnancyfood.core.database.repository.FoodRepository
import fr.yochi376.pregnancyfood.core.model.*

class BrowserViewModel: ViewModel() {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private val foodRepository: FoodRepository by lazy {
        PFApplication.getFoodRepository()
    }

    private val _foods = MutableLiveData<List<FoodModel>?>()

    val foods: LiveData<List<FoodModel>?> = _foods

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

        foodRepository.getFoodsBy(status, foodGroup) {
            val result = it.toMutableList()

            mineral?.let { m ->
                foodRepository.sortByMineralAsc(result, m)
            }

            vitamin?.let { v ->
                foodRepository.sortByVitaminAsc(result, v)
            }

            _foods.postValue(result)
        }
    }

}