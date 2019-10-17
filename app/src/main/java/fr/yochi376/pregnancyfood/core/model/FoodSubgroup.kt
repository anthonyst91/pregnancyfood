package fr.yochi376.pregnancyfood.core.model

import androidx.annotation.StringRes
import fr.yochi376.pregnancyfood.R

enum class FoodSubgroup(val key: String,
                        @StringRes val nameRes: Int) {

    ALL("",
        R.string.group_all),

    GIBLETS("Abats",
        R.string.subgroup_giblet),

    OTHER_ANIMAL_FAT("Autres matieres grasses animales",
        R.string.subgroup_other_animal_fat),

    BUTTERS("Beurres et matieres grasses laitieres",
        R.string.subgroup_butters),

    BEERS("Bieres et similaires",
        R.string.subgroup_beers),

    RUSKS("Biscottes et pains non levés",
        R.string.subgroup_rusks),

    CRAKERS("Biscuits salés apéritifs",
        R.string.subgroup_crackers),

    BISCUITS("Biscuits secs sucrés",
        R.string.subgroup_biscuits),

    DRINKS_WT_ALOHOL("Boissons rafraîchissantes sans alcool",
        R.string.subgroup_drinks_wt_alcohol),

    BROTH("Bouillons prets à consommer",
        R.string.subgroup_broth),

    COFFEE("Café, thé, infusions, boissons au cacao",
        R.string.subgroup_coffee),

    CEREALS("céréales petit déjeuner et barres céréalieres",
        R.string.subgroup_cereals),

    DELICATESSEN("Charcuteries et salaisons",
        R.string.subgroup_delicatessen),

    CHOCOLAT("Chocolats et produits à base de chocolat",
        R.string.subgroup_chocolat),

    COCKTAILS("Cocktails",
        R.string.subgroup_cocktails),

    CANDIES("Confiseries non chocolatées",
        R.string.subgroup_candies),

    JAM("Confitures",
        R.string.subgroup_jam),

    CREAMS("Cremes et spécialités à base de creme",
        R.string.subgroup_creams),

    CRUSTACEAN("Crustacés et mollusques non transformés",
        R.string.subgroup_crustacean),

    MILKY_DESSERT("Desserts lactés frais ou UHT",
        R.string.subgroup_milky_dessert),

    WATER("Eaux",
        R.string.subgroup_water),

    ICE_CREAMS("Entremets et glaces",
        R.string.subgroup_ice_creams),

    FLOUR("Farines et amidons",
        R.string.subgroup_flour),

    HARD_CHEESE("Fromages affinés à pâte dure",
        R.string.subgroup_hard_cheese),

    FIRM_CHEESE("Fromages affinés à pâte ferme",
        R.string.subgroup_firm_cheese),

    SOFT_CHEESE("Fromages affinés à pâte molle",
        R.string.subgroup_soft_cheese),

    VEINED_CHEESE("Fromages affinés à pâte persillée",
        R.string.subgroup_veined_cheese),

    WHITE_CHEESE("Fromages blancs ultrafrais",
        R.string.subgroup_white_cheese),

    MOLTEN_CHEESE("Fromages fondus",
        R.string.subgroup_molten_cheese),

    UNRIPENED_CHEESE("Fromages non affinés et spécialités fromageres",
        R.string.subgroup_unripened_cheese),

    FRUIT_IN_SYRUP("Fruits au sirop/au jus, compotes",
        R.string.subgroup_fruit_in_syrup),

    FRESH_FRUIT("Fruits frais",
        R.string.subgroup_fresh_fruit),

    FRIED_FRUIT("Fruits séchés ou lyophilisés",
        R.string.subgroup_dried_fruit),

    CAKES("Gâteaux et pâtisseries",
        R.string.subgroup_cakes),

    CHESTNUT("Graines oléagineuses et châtaignes",
        R.string.subgroup_chestnut),

    SPICES("Herbes, épices et assaisonnements",
        R.string.subgroup_spices),

    OILS("Huiles et graisses végétales",
        R.string.subgroup_oils),

    JUICES("Jus et nectars",
        R.string.subgroup_juices),

    MILK("Laits",
        R.string.subgroup_milk),

    VEGETABLES("Légumes",
        R.string.subgroup_vegetables),

    DRIED_VEGETABLES("Légumes secs",
        R.string.subgroup_dried_vegetables),

    ALCOHOLS("Liqueurs et alcools",
        R.string.subgroup_alcohols),

    MARGARINES("Margarines et matieres grasses composées",
        R.string.subgroup_margarines),

    EGGS("Oeufs et dérivés",
        R.string.subgroup_eggs),

    BREADS("Pains",
        R.string.subgroup_breads),

    PASTAS("Pâtes et semoules",
        R.string.subgroup_pastas),

    PIZZAS("Pizzas, crepes et tartes salées",
        R.string.subgroup_pizzas),

    DISH_CEREALS("Plats à base de céréales ou pâtes",
        R.string.subgroup_dish_cereals),

    DISH_CHEESE("Plats à base de fromage",
        R.string.subgroup_dish_cheese),

    DISH_VEGETABLES("Plats à base de légumes ou légumineuses",
        R.string.subgroup_dish_vegetables),

    DISH_FISHES("Plats à base de poisson ou produits aquatiques",
        R.string.subgroup_dish_fishes),

    DISH_MEAT("Plats à base de viande ou volaille",
        R.string.subgroup_dish_meat),

    DISH_COMPOSED("Plats composés",
        R.string.subgroup_dish_composed),

    FISHES("Poissons et batraciens non transformés",
        R.string.subgroup_fishes),

    POTATOES("Pommes de terre et apparentés",
        R.string.subgroup_potatoes),

    DRINKS_NO_ALCOHOL("Préparations pour boissons sans alcool",
        R.string.subgroup_drinks_no_alcohol),

    PASTRY("Préparations pour pâtisseries",
        R.string.subgroup_pastry),

    SHELLFISHES("Produits à base de crustacés et mollusques",
        R.string.subgroup_shellfishes),

    FISH_BASED("Produits à base de poissons",
        R.string.subgroup_fish_based),

    RICE("Riz et autres graines",
        R.string.subgroup_rice),

    SALADS("Salades composées et crudités",
        R.string.subgroup_salads),

    SANDWICHS("Sandwichs",
        R.string.subgroup_sandwichs),

    SAUCES("Sauces salées et condiments",
        R.string.subgroup_sauces),

    SOUPS("Soupes et bouillons non reconstitués",
        R.string.subgroup_soups),

    SOUPS_READY("Soupes prêtes à consommer",
        R.string.subgroup_soups_ready),

    SUGAR("Sucres, miels, sirops",
        R.string.subgroup_sugar),

    MEATS("Viandes",
        R.string.subgroup_meats),

    BUNS("Viennoiseries et brioches",
        R.string.subgroup_buns),

    WINES("Vins",
        R.string.subgroup_wines),

    CHICKENS("Volailles",
        R.string.subgroup_chickens),

    YOGOURTS("Yaourts et spécialités laitieres type yaourts",
        R.string.subgroup_yogourts);

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    companion object {

        fun getByKey(key: String): FoodSubgroup {
            FoodSubgroup.values().forEach { subgroup ->
                if (subgroup.key == key) return subgroup
            }
            return FoodSubgroup.ALL
        }

    }

}