package fr.yochi376.pregnancyfood.core.model

enum class FoodStatus(val key: String) {
    SAFE("OK"),
    WARNING("ATTENTION"),
    PROHIBITED("INTERDIT")
}