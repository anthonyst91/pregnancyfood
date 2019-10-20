package fr.yochi376.pregnancyfood.ui.browser

import fr.yochi376.pregnancyfood.ui.base.BaseViewModel
import fr.yochi376.pregnancyfood.util.Log

class BrowserViewModel: BaseViewModel() {

    ////////////////////////////////////////////
    // Constants ///////////////////////////////
    ////////////////////////////////////////////

    companion object {

        private const val TAG = "BrowserViewModel"

    }

    ////////////////////////////////////////////
    // Implementation //////////////////////////
    ////////////////////////////////////////////

    override fun onFoodsLoaded() {
        Log.d(TAG, "onFoodsLoaded.apply searched text: ${_searchedText.value}")
        filterFoods(_searchedText.value)
    }

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    fun filterFoods(searchedText: String?): Boolean {
        _searchedText.value = searchedText

        if (searchedText == null || searchedText.isBlank()) {
            _foods.postValue(originFoods)

        } else {
            originFoods?.let { origin ->
                foodRepository.filterFoodsAsync(origin, searchedText) { result ->
                    _foods.postValue(result)
                }
            }
        }
        return true
    }

}