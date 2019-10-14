package fr.yochi376.pregnancyfood.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class HomeViewModel : ViewModel() {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private val _text = MutableLiveData<String>().apply {
        value = "This is the home page"
    }

    val text: LiveData<String> = _text

}