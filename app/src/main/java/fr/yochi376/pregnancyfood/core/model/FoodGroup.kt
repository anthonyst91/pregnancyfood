package fr.yochi376.pregnancyfood.core.model

import androidx.annotation.ColorRes
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import fr.yochi376.pregnancyfood.R

enum class FoodGroup(val key: String,
                     @StringRes val nameRes: Int,
                     @DrawableRes val icon1Res: Int,
                     @DrawableRes val icon2Res: Int,
                     @DrawableRes val icon3Res: Int,
                     @ColorRes val bgColor: Int) {

    ALL("",
        R.string.group_all,
        R.drawable.ic_groceries,
        0,
        0,
        R.color.tile_color_gray),

    MEAT("Viandes et charcuteries",
        R.string.group_meat,
        R.drawable.ic_steak,
        R.drawable.ic_ham,
        R.drawable.ic_meat,
        R.color.tile_color_yellow),

    FISHES("Poissons et crustacés",
        R.string.group_fishes,
        R.drawable.ic_fish,
        R.drawable.ic_octopus,
        R.drawable.ic_shrimp,
        R.color.tile_color_blue),

    COOKED_DISHES("Plats cuisinés",
        R.string.group_cooked_dishes,
        R.drawable.ic_pasta,
        R.drawable.ic_pizza,
        R.drawable.ic_pot,
        R.color.tile_color_cyan),

    FRUITS("Fruits",
        R.string.group_fruits,
        R.drawable.ic_apple,
        R.drawable.ic_blueberries,
        R.drawable.ic_pineapple,
        R.color.tile_color_purple),

    VEGETABLES("Légumes",
        R.string.group_vegetables,
        R.drawable.ic_carrot,
        R.drawable.ic_broccoli,
        R.drawable.ic_eggplant,
        R.color.tile_color_gray),

    DAIRY("Produits laitiers",
        R.string.group_dairy,
        R.drawable.ic_cheese,
        R.drawable.ic_dairy,
        R.drawable.ic_milk,
        R.color.tile_color_green),

    EGGS("Oeufs",
        R.string.group_eggs,
        R.drawable.ic_egg,
        R.drawable.ic_boiled_egg,
        R.drawable.ic_eggs,
        R.color.tile_color_red),

    SEEDS("Légumineuses et graines",
        R.string.group_seeds,
        R.drawable.ic_hazelnut,
        R.drawable.ic_pistachio,
        R.drawable.ic_seeds,
        R.color.tile_color_orange),

    DRINKS("Boissons",
        R.string.group_drinks,
        R.drawable.ic_can,
        R.drawable.ic_coffee,
        R.drawable.ic_pint,
        R.color.tile_color_blue),

    BISCUITS("Biscuits, céréales et sucreries",
        R.string.group_biscuits,
        R.drawable.ic_biscuit,
        R.drawable.ic_candy,
        R.drawable.ic_cereals,
        R.color.tile_color_green),

    SPICES("Herbes et épices",
        R.string.group_spices,
        R.drawable.ic_chili,
        R.drawable.ic_salt,
        R.drawable.ic_pepper,
        R.color.tile_color_yellow),

    SAUCES("Sauces et graisses",
        R.string.group_sauces,
        R.drawable.ic_mustard,
        R.drawable.ic_ketchup,
        R.drawable.ic_oil,
        R.color.tile_color_purple);

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    companion object {

        fun getByKey(key: String): FoodGroup {
            FoodGroup.values().forEach { group ->
                if (group.key == key) return group
            }
            return FoodGroup.ALL
        }

    }

}