package fr.yochi376.pregnancyfood.core.model

import android.annotation.SuppressLint
import android.content.Context
import android.os.Parcelable
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.squareup.moshi.Json
import fr.yochi376.pregnancyfood.R
import kotlinx.android.parcel.Parcelize
import java.lang.Exception

/**
 * Columns not handled yet:
 * - col_7 ORIGFDCD
 * - col_36 -> col_49 (included)
 */
@Entity(tableName = FoodModel.TABLE_NAME)
@Parcelize
data class FoodModel(

    ////////////////////////////////////////////
    // General attributes //////////////////////
    ////////////////////////////////////////////

    /**
     * The food ID from Ciqual table (ORIGFDCD)
     * Example: 24523
     *
     */
    @PrimaryKey
    @ColumnInfo(name = "food_id")
    @field:Json(name = "food_id")
    val foodId: String,

    /**
     * The name of this food (french)
     * Example: Beurre léger (60%-62% MG)
     */
    @ColumnInfo(name = "name_fr")
    @field:Json(name = "name_fr")
    val nameFr: String,

    /**
     * The name of this food (english)
     * Example: Butter light (60%-62% fat)
     */
    @ColumnInfo(name = "name_en")
    @field:Json(name = "name_en")
    val nameEn: String,

    /**
     * The status of this food
     * 1: OK, 2: CAUTION, 3: PROHIBITED
     * @see fr.yochi376.pregnancyfood.core.model.FoodStatus
     */
    @ColumnInfo(name = "status")
    @field:Json(name = "status")
    val status: Int,

    /**
     * The risks of this food
     * Example: Toxoplasmosis
     * @see fr.yochi376.pregnancyfood.core.model.Risk
     */
    @ColumnInfo(name = "risk")
    @field:Json(name = "risk")
    val risk: Int,

    /**
     * Extra information about this food
     * Example: Do not eat rare
     * @see fr.yochi376.pregnancyfood.core.model.RiskInfo
     */
    @ColumnInfo(name = "info")
    @field:Json(name = "info")
    val info: Int,

    /**
     * The group of this food
     * Example: Drinks
     * @see fr.yochi376.pregnancyfood.core.model.FoodGroup
     */
    @ColumnInfo(name = "food_group")
    @field:Json(name = "food_group")
    val group: String,

    /**
     * The group id of this food
     * Example: 08.2
     */
    @ColumnInfo(name = "group_id")
    @field:Json(name = "group_id")
    val groupId: String,

    /**
     * The sub-group of this food
     * Example: Beers
     */
    @ColumnInfo(name = "subgroup")
    @field:Json(name = "subgroup")
    val subGroup: String,

    ////////////////////////////////////////////
    // Minerals attributes /////////////////////
    ////////////////////////////////////////////

    /**
     * Amount of sodium in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "sodium")
    @field:Json(name = "sodium")
    val sodium: String,

    /**
     * Amount of magnesium in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "magnesium")
    @field:Json(name = "magnesium")
    val magnesium: String,

    /**
     * Amount of phosphorus in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "phosphorus")
    @field:Json(name = "phosphorus")
    val phosphorus: String,

    /**
     * Amount of potassium in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "potassium")
    @field:Json(name = "potassium")
    val potassium: String,

    /**
     * Amount of calcium in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "calcium")
    @field:Json(name = "calcium")
    val calcium: String,

    /**
     * Amount of manganese in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "manganese")
    @field:Json(name = "manganese")
    val manganese: String,

    /**
     * Amount of iron in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "iron")
    @field:Json(name = "iron")
    val iron: String,

    /**
     * Amount of copper in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "copper")
    @field:Json(name = "copper")
    val copper: String,

    /**
     * Amount of zinc in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "zinc")
    @field:Json(name = "zinc")
    val zinc: String,

    /**
     * Amount of selenium in this food
     * Unit: μg/100g
     */
    @ColumnInfo(name = "selenium")
    @field:Json(name = "selenium")
    val selenium: String,

    /**
     * Amount of iodine in this food
     * Unit: μg/100g
     */
    @ColumnInfo(name = "iodine")
    @field:Json(name = "iodine")
    val iodine: String,

    ////////////////////////////////////////////
    // Vitamins attributes /////////////////////
    ////////////////////////////////////////////

    /**
     * Amount of D vitamin in this food
     * Unit: μg/100g
     */
    @ColumnInfo(name = "vitaminD")
    @field:Json(name = "vitaminD")
    val vitaminD: String,

    /**
     * Amount of E vitamin in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "vitaminE")
    @field:Json(name = "vitaminE")
    val vitaminE: String,

    /**
     * Amount of K1 vitamin in this food
     * Unit: μg/100g
     */
    @ColumnInfo(name = "vitaminK1")
    @field:Json(name = "vitaminK1")
    val vitaminK1: String,

    /**
     * Amount of K2 vitamin in this food
     * Unit: μg/100g
     */
    @ColumnInfo(name = "vitaminK2")
    @field:Json(name = "vitaminK2")
    val vitaminK2: String,

    /**
     * Amount of C vitamin in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "vitaminC")
    @field:Json(name = "vitaminC")
    val vitaminC: String,

    /**
     * Amount of B1 (thiamin) vitamin in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "vitaminB1")
    @field:Json(name = "vitaminB1")
    val vitaminB1: String,

    /**
     * Amount of B2 (riboflavin) vitamin in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "vitaminB2")
    @field:Json(name = "vitaminB2")
    val vitaminB2: String,

    /**
     * Amount of B3 (PP / niacin) vitamin in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "vitaminB3")
    @field:Json(name = "vitaminB3")
    val vitaminB3: String,

    /**
     * Amount of B5 (pantothenic acid) vitamin in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "vitaminB5")
    @field:Json(name = "vitaminB5")
    val vitaminB5: String,

    /**
     * Amount of B6 vitamin in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "vitaminB6")
    @field:Json(name = "vitaminB6")
    val vitaminB6: String,

    /**
     * Amount of B12 vitamin in this food
     * Unit: μg/100g
     */
    @ColumnInfo(name = "vitaminB12")
    @field:Json(name = "vitaminB12")
    val vitaminB12: String,

    /**
     * Amount of B9 (total folates) vitamin in this food
     * Unit: μg/100g
     */
    @ColumnInfo(name = "vitaminB9")
    @field:Json(name = "vitaminB9")
    val vitaminB9: String,

    ////////////////////////////////////////////
    // Energy attributes ///////////////////////
    ////////////////////////////////////////////

    /**
     * Amount of energy in this food
     * Unit: kJ/100g
     */
    @ColumnInfo(name = "energyKj")
    @field:Json(name = "energyKj")
    val energyKj: String,

    /**
     * Amount of energy in this food
     * Unit: kcal/100g
     */
    @ColumnInfo(name = "energyKcal")
    @field:Json(name = "energyKcal")
    val energyKcal: String,

    /**
     * Amount of energy in this food (Jones's factor)
     * Unit: kJ/100g
     */
    @ColumnInfo(name = "energyJonesKj")
    @field:Json(name = "energyJonesKj")
    val energyJonesKj: String,

    /**
     * Amount of energy in this food (Jones's factor)
     * Unit: kcal/100g
     */
    @ColumnInfo(name = "energyJonesKcal")
    @field:Json(name = "energyJonesKcal")
    val energyJonesKcal: String,

    ////////////////////////////////////////////
    // Other components attributes /////////////
    ////////////////////////////////////////////

    /**
     * Amount of protein in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "protein")
    @field:Json(name = "protein")
    val protein: String,

    /**
     * Amount of raw protein in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "rawProtein")
    @field:Json(name = "rawProtein")
    val rawProtein: String,

    /**
     * Amount of carbohydrates in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "carbohydrates")
    @field:Json(name = "carbohydrates")
    val carbohydrates: String,

    /**
     * Amount of sugar in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "sugar")
    @field:Json(name = "sugar")
    val sugar: String,

    /**
     * Amount of starch in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "starch")
    @field:Json(name = "starch")
    val starch: String,

    /**
     * Amount of total polyols in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "totalPolyols")
    @field:Json(name = "totalPolyols")
    val totalPolyols: String,

    /**
     * Amount of fiber in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "fiber")
    @field:Json(name = "fiber")
    val fiber: String,

    /**
     * Amount of water in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "water")
    @field:Json(name = "water")
    val water: String,

    /**
     * Amount of lipids in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "lipids")
    @field:Json(name = "lipids")
    val lipids: String,

    /**
     * Amount of saturated fatty acids in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "saturatedFattyAcids")
    @field:Json(name = "saturatedFattyAcids")
    val saturatedFattyAcids: String,

    /**
     * Amount of monounsaturated fatty acids in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "monounsaturatedFattyAcids")
    @field:Json(name = "monounsaturatedFattyAcids")
    val monounsaturatedFattyAcids: String,

    /**
     * Amount of polyunsaturated fatty acids in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "polyunsaturatedFattyAcids")
    @field:Json(name = "polyunsaturatedFattyAcids")
    val polyunsaturatedFattyAcids: String,

    /**
     * Amount of retinol in this food
     * Unit: μg/100g
     */
    @ColumnInfo(name = "retinol")
    @field:Json(name = "retinol")
    val retinol: String,

    /**
     * Amount of beta carotene in this food
     * Unit: μg/100g
     */
    @ColumnInfo(name = "betaCarotene")
    @field:Json(name = "betaCarotene")
    val betaCarotene: String,

    /**
     * Amount of alcohol in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "alcohol")
    @field:Json(name = "alcohol")
    val alcohol: String,

    /**
     * Amount of organic acids in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "organicAcids")
    @field:Json(name = "organicAcids")
    val organicAcids: String,

    /**
     * Amount of cholesterol in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "cholesterol")
    @field:Json(name = "cholesterol")
    val cholesterol: String,

    ////////////////////////////////////////////
    // Unused fields ///////////////////////////
    ////////////////////////////////////////////

    @ColumnInfo(name = "col_36")
    @field:Json(name = "col_36")
    val col36: String,

    @ColumnInfo(name = "col_37")
    @field:Json(name = "col_37")
    val col37: String,

    @ColumnInfo(name = "col_38")
    @field:Json(name = "col_38")
    val col38: String,

    @ColumnInfo(name = "col_39")
    @field:Json(name = "col_39")
    val col39: String,

    @ColumnInfo(name = "col_40")
    @field:Json(name = "col_40")
    val col40: String,

    @ColumnInfo(name = "col_41")
    @field:Json(name = "col_41")
    val col41: String,

    @ColumnInfo(name = "col_42")
    @field:Json(name = "col_42")
    val col42: String,

    @ColumnInfo(name = "col_43")
    @field:Json(name = "col_43")
    val col43: String,

    @ColumnInfo(name = "col_44")
    @field:Json(name = "col_44")
    val col44: String,

    @ColumnInfo(name = "col_45")
    @field:Json(name = "col_45")
    val col45: String,

    @ColumnInfo(name = "col_46")
    @field:Json(name = "col_46")
    val col46: String,

    @ColumnInfo(name = "col_47")
    @field:Json(name = "col_47")
    val col47: String,

    @ColumnInfo(name = "col_48")
    @field:Json(name = "col_48")
    val col48: String,

    @ColumnInfo(name = "col_49")
    @field:Json(name = "col_49")
    val col49: String

): Parcelable {

    ////////////////////////////////////////////
    // Constants ///////////////////////////////
    ////////////////////////////////////////////

    companion object {

        internal const val TABLE_NAME = "food"

    }

    ////////////////////////////////////////////
    // Getters/Setters /////////////////////////
    ////////////////////////////////////////////

    fun getFoodStatus(): FoodStatus = FoodStatus.getByKey(status)

    fun getFoodGroup(): FoodGroup = when (group) {
        FoodGroup.BISCUITS.key -> FoodGroup.BISCUITS
        FoodGroup.MEAT.key -> FoodGroup.MEAT
        FoodGroup.FISHES.key -> FoodGroup.FISHES
        FoodGroup.COOKED_DISHES.key -> FoodGroup.COOKED_DISHES
        FoodGroup.FRUITS.key -> FoodGroup.FRUITS
        FoodGroup.VEGETABLES.key -> FoodGroup.VEGETABLES
        FoodGroup.DAIRY.key -> FoodGroup.DAIRY
        FoodGroup.EGGS.key -> FoodGroup.EGGS
        FoodGroup.SEEDS.key -> FoodGroup.SEEDS
        FoodGroup.DRINKS.key -> FoodGroup.DRINKS
        FoodGroup.SPICES.key -> FoodGroup.SPICES
        FoodGroup.SAUCES.key -> FoodGroup.SAUCES
        else -> FoodGroup.COOKED_DISHES
    }

    @SuppressLint("DefaultLocale")
    fun getFoodName(context: Context): String {
        val name = when (context.resources.getString(R.string.config_language)) {
            "fr" -> nameFr
            else -> nameEn
        }
        return name.capitalize()
    }

    fun getSodiumValue(): Float = sodium.getFloatValue()

    fun getMagnesiumValue(): Float = magnesium.getFloatValue()

    fun getPhosphorusValue(): Float = phosphorus.getFloatValue()

    fun getPotassiumValue(): Float = potassium.getFloatValue()

    fun getCalciumValue(): Float = calcium.getFloatValue()

    fun getManganeseValue(): Float = manganese.getFloatValue()

    fun getIronValue(): Float = iron.getFloatValue()

    fun getCopperValue(): Float = copper.getFloatValue()

    fun getZincValue(): Float = zinc.getFloatValue()

    fun getSeleniumValue(): Float = selenium.getFloatValue()

    fun getIodineValue(): Float = iodine.getFloatValue()

    fun getVitaminB1Value(): Float = vitaminB1.getFloatValue()

    fun getVitaminB2Value(): Float = vitaminB2.getFloatValue()

    fun getVitaminB3Value(): Float = vitaminB3.getFloatValue()

    fun getVitaminB5Value(): Float = vitaminB5.getFloatValue()

    fun getVitaminB6Value(): Float = vitaminB6.getFloatValue()

    fun getVitaminB9Value(): Float = vitaminB9.getFloatValue()

    fun getVitaminB12Value(): Float = vitaminB12.getFloatValue()

    fun getVitaminCValue(): Float = vitaminC.getFloatValue()

    fun getVitaminDValue(): Float = vitaminD.getFloatValue()

    fun getVitaminEValue(): Float = vitaminE.getFloatValue()

    fun getVitaminK1Value(): Float = vitaminK1.getFloatValue()

    fun getVitaminK2Value(): Float = vitaminK2.getFloatValue()

    ////////////////////////////////////////////
    // Private Methods /////////////////////////
    ////////////////////////////////////////////

    private fun String.getFloatValue(): Float = try {
        replace(" ", "", true)
            .replace(",", ".", true)
            .replace("<", "", true)
            .replace("-", "", true)
            .replace("traces", "", true)
            .toFloat()
    } catch (e: Exception) {
        0f
    }

}
