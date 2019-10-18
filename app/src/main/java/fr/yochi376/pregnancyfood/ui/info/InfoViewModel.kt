package fr.yochi376.pregnancyfood.ui.info

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class InfoViewModel : ViewModel() {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private val _text = MutableLiveData<String>().apply {
        value = "This is the list of information"
    }

    val text: LiveData<String> = _text

}