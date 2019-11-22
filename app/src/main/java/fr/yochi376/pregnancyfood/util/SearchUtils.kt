package fr.yochi376.pregnancyfood.util

object SearchUtils {

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    fun filterSpecialChars(searchedText: String): String {
        return searchedText.replace("œ", "oe", true)
    }

}