package fr.yochi376.pregnancyfood.ui.minerals

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MineralsViewModel : ViewModel() {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private val _text = MutableLiveData<String>().apply {
        value = "This is the list of minerals"
    }

    val text: LiveData<String> = _text

}