package fr.yochi376.pregnancyfood.ui.details

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import fr.yochi376.pregnancyfood.PFApplication
import fr.yochi376.pregnancyfood.core.model.FoodModel
import fr.yochi376.pregnancyfood.core.model.Mineral
import fr.yochi376.pregnancyfood.core.model.Vitamin

class FoodDetailsViewModel: ViewModel() {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private val _foodModel = MutableLiveData<FoodModel?>()
    val foodModel: LiveData<FoodModel?> = _foodModel

    private val _highlightMineral = MutableLiveData<Mineral?>()
    val highlightMineral: LiveData<Mineral?> = _highlightMineral

    private var _highlightVitamin = MutableLiveData<Vitamin?>()
    val highlightVitamin: LiveData<Vitamin?> = _highlightVitamin

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    fun init(foodModel: FoodModel,
             highlightMineral: Mineral? = null,
             highlightVitamin: Vitamin? = null) {
        _foodModel.value = foodModel
        _highlightMineral.value = highlightMineral
        _highlightVitamin.value = highlightVitamin
    }

    fun init(foodId: String,
             highlightMineral: Mineral? = null,
             highlightVitamin: Vitamin? = null) {
        PFApplication.getFoodRepository().getFoodByIdAsync(foodId) { food ->
            _foodModel.postValue(food)
        }

        _highlightMineral.value = highlightMineral
        _highlightVitamin.value = highlightVitamin
    }

}