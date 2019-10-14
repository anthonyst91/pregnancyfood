package fr.yochi376.pregnancyfood.ui.vitamins

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class VitaminsViewModel : ViewModel() {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private val _text = MutableLiveData<String>().apply {
        value = "This is the list of vitamins"
    }

    val text: LiveData<String> = _text

}