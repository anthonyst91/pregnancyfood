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
 * - col_5 ORIGGPCD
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
    @ColumnInfo(name = "col_7")
    @field:Json(name = "col_7")
    val foodId: String,

    /**
     * The name of this food (french)
     * Example: Beurre léger (60%-62% MG)
     */
    @ColumnInfo(name = "col_8")
    @field:Json(name = "col_8")
    val nameFr: String,

    /**
     * The name of this food (english)
     * Example: Butter light (60%-62% fat)
     */
    @ColumnInfo(name = "col_8_en")
    @field:Json(name = "col_8_en")
    val nameEn: String,

    /**
     * The status of this food
     * Example: OK, ATTENTION, INTERDIT
     */
    @ColumnInfo(name = "col_1")
    @field:Json(name = "col_1")
    val status: String,

    /**
     * The risks of this food
     * Example: Toxoplasmose
     */
    @ColumnInfo(name = "col_2")
    @field:Json(name = "col_2")
    val risk: String,

    /**
     * Extra information about this food
     * Example: Do not eat rare
     */
    @ColumnInfo(name = "col_3")
    @field:Json(name = "col_3")
    val info: String,

    /**
     * The group of this food
     * Example: Drinks
     */
    @ColumnInfo(name = "col_4")
    @field:Json(name = "col_4")
    val group: String,

    /**
     * The sub-group of this food
     * Example: Beers
     */
    @ColumnInfo(name = "col_6")
    @field:Json(name = "col_6")
    val subGroup: String,

    ////////////////////////////////////////////
    // Minerals attributes /////////////////////
    ////////////////////////////////////////////

    /**
     * Amount of sodium in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "col_9")
    @field:Json(name = "col_9")
    val sodium: String,

    /**
     * Amount of magnesium in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "col_10")
    @field:Json(name = "col_10")
    val magnesium: String,

    /**
     * Amount of phosphorus in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "col_11")
    @field:Json(name = "col_11")
    val phosphorus: String,

    /**
     * Amount of potassium in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "col_12")
    @field:Json(name = "col_12")
    val potassium: String,

    /**
     * Amount of calcium in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "col_13")
    @field:Json(name = "col_13")
    val calcium: String,

    /**
     * Amount of manganese in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "col_14")
    @field:Json(name = "col_14")
    val manganese: String,

    /**
     * Amount of iron in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "col_15")
    @field:Json(name = "col_15")
    val iron: String,

    /**
     * Amount of copper in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "col_16")
    @field:Json(name = "col_16")
    val copper: String,

    /**
     * Amount of zinc in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "col_17")
    @field:Json(name = "col_17")
    val zinc: String,

    /**
     * Amount of selenium in this food
     * Unit: μg/100g
     */
    @ColumnInfo(name = "col_18")
    @field:Json(name = "col_18")
    val selenium: String,

    /**
     * Amount of iodine in this food
     * Unit: μg/100g
     */
    @ColumnInfo(name = "col_19")
    @field:Json(name = "col_19")
    val iodine: String,

    ////////////////////////////////////////////
    // Vitamins attributes /////////////////////
    ////////////////////////////////////////////

    /**
     * Amount of D vitamin in this food
     * Unit: μg/100g
     */
    @ColumnInfo(name = "col_52")
    @field:Json(name = "col_52")
    val vitaminD: String,

    /**
     * Amount of E vitamin in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "col_53")
    @field:Json(name = "col_53")
    val vitaminE: String,

    /**
     * Amount of K1 vitamin in this food
     * Unit: μg/100g
     */
    @ColumnInfo(name = "col_54")
    @field:Json(name = "col_54")
    val vitaminK1: String,

    /**
     * Amount of K2 vitamin in this food
     * Unit: μg/100g
     */
    @ColumnInfo(name = "col_55")
    @field:Json(name = "col_55")
    val vitaminK2: String,

    /**
     * Amount of C vitamin in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "col_56")
    @field:Json(name = "col_56")
    val vitaminC: String,

    /**
     * Amount of B1 (thiamin) vitamin in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "col_57")
    @field:Json(name = "col_57")
    val vitaminB1: String,

    /**
     * Amount of B2 (riboflavin) vitamin in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "col_58")
    @field:Json(name = "col_58")
    val vitaminB2: String,

    /**
     * Amount of B3 (PP / niacin) vitamin in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "col_59")
    @field:Json(name = "col_59")
    val vitaminB3: String,

    /**
     * Amount of B5 (pantothenic acid) vitamin in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "col_60")
    @field:Json(name = "col_60")
    val vitaminB5: String,

    /**
     * Amount of B6 vitamin in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "col_61")
    @field:Json(name = "col_61")
    val vitaminB6: String,

    /**
     * Amount of B12 vitamin in this food
     * Unit: μg/100g
     */
    @ColumnInfo(name = "col_62")
    @field:Json(name = "col_62")
    val vitaminB12: String,

    /**
     * Amount of B9 (total folates) vitamin in this food
     * Unit: μg/100g
     */
    @ColumnInfo(name = "col_63")
    @field:Json(name = "col_63")
    val vitaminB9: String,

    ////////////////////////////////////////////
    // Energy attributes ///////////////////////
    ////////////////////////////////////////////

    /**
     * Amount of energy in this food
     * Unit: kJ/100g
     */
    @ColumnInfo(name = "col_24")
    @field:Json(name = "col_24")
    val energyKj: String,

    /**
     * Amount of energy in this food
     * Unit: kcal/100g
     */
    @ColumnInfo(name = "col_25")
    @field:Json(name = "col_25")
    val energyKcal: String,

    /**
     * Amount of energy in this food (Jones's factor)
     * Unit: kJ/100g
     */
    @ColumnInfo(name = "col_27")
    @field:Json(name = "col_27")
    val energyJonesKj: String,

    /**
     * Amount of energy in this food (Jones's factor)
     * Unit: kcal/100g
     */
    @ColumnInfo(name = "col_28")
    @field:Json(name = "col_28")
    val energyJonesKcal: String,

    ////////////////////////////////////////////
    // Other components attributes /////////////
    ////////////////////////////////////////////

    /**
     * Amount of protein in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "col_20")
    @field:Json(name = "col_20")
    val protein: String,

    /**
     * Amount of raw protein in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "col_21")
    @field:Json(name = "col_21")
    val rawProtein: String,

    /**
     * Amount of carbohydrates in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "col_22")
    @field:Json(name = "col_22")
    val carbohydrates: String,

    /**
     * Amount of sugar in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "col_23")
    @field:Json(name = "col_23")
    val sugar: String,

    /**
     * Amount of starch in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "col_26")
    @field:Json(name = "col_26")
    val starch: String,

    /**
     * Amount of total polyols in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "col_29")
    @field:Json(name = "col_29")
    val totalPolyols: String,

    /**
     * Amount of fiber in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "col_30")
    @field:Json(name = "col_30")
    val fiber: String,

    /**
     * Amount of water in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "col_31")
    @field:Json(name = "col_31")
    val water: String,

    /**
     * Amount of lipids in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "col_32")
    @field:Json(name = "col_32")
    val lipids: String,

    /**
     * Amount of saturated fatty acids in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "col_33")
    @field:Json(name = "col_33")
    val saturatedFattyAcids: String,

    /**
     * Amount of monounsaturated fatty acids in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "col_34")
    @field:Json(name = "col_34")
    val monounsaturatedFattyAcids: String,

    /**
     * Amount of polyunsaturated fatty acids in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "col_35")
    @field:Json(name = "col_35")
    val polyunsaturatedFattyAcids: String,

    /**
     * Amount of retinol in this food
     * Unit: μg/100g
     */
    @ColumnInfo(name = "col_50")
    @field:Json(name = "col_50")
    val retinol: String,

    /**
     * Amount of beta carotene in this food
     * Unit: μg/100g
     */
    @ColumnInfo(name = "col_51")
    @field:Json(name = "col_51")
    val betaCarotene: String,

    /**
     * Amount of alcohol in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "col_64")
    @field:Json(name = "col_64")
    val alcohol: String,

    /**
     * Amount of organic acids in this food
     * Unit: g/100g
     */
    @ColumnInfo(name = "col_65")
    @field:Json(name = "col_65")
    val organicAcids: String,

    /**
     * Amount of cholesterol in this food
     * Unit: mg/100g
     */
    @ColumnInfo(name = "col_66")
    @field:Json(name = "col_66")
    val cholesterol: String,

    ////////////////////////////////////////////
    // Unused fields ///////////////////////////
    ////////////////////////////////////////////

    @ColumnInfo(name = "col_5")
    @field:Json(name = "col_5")
    val col5: String,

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

    fun getFoodStatus(): FoodStatus = when (status) {
        FoodStatus.SAFE.key -> FoodStatus.SAFE
        FoodStatus.CAUTION.key -> FoodStatus.CAUTION
        else -> FoodStatus.PROHIBITED
    }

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
