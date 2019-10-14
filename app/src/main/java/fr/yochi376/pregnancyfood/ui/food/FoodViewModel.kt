package fr.yochi376.pregnancyfood.ui.food

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class FoodViewModel : ViewModel() {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private val _text = MutableLiveData<String>().apply {
        value = "This is the list of food"
    }

    val text: LiveData<String> = _text

}