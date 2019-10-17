package fr.yochi376.pregnancyfood.core.model

import android.content.Context
import androidx.annotation.StringRes
import fr.yochi376.pregnancyfood.R

enum class RiskInfo (val id: Int,
                     @StringRes val nameRes: Int) {

    NONE(
        -1,
        R.string.risk_info_none),

    WELL_DONE(
        1,
        R.string.risk_info_well_done),

    WELL_DONE_IF_RAW_MILK(
        2,
        R.string.risk_info_well_done_if_raw_milk),

    WELL_DONE_MERINGUE(
        3,
        R.string.risk_info_well_done_meringue),

    WELL_DONE_MEAT(
        4,
        R.string.risk_info_well_done_meat),

    WASH_BEFORE(
        5,
        R.string.risk_info_wash_before),

    WASH_BEFORE_WELL_DONE(
        6,
        R.string.risk_info_wash_before_well_done),

    WASH_BEFORE_LIMIT(
        7,
        R.string.risk_info_wash_before_limit),

    NOT_RECOM_STATINS(
        8,
        R.string.risk_info_not_recom_statins),

    NOT_RECOM_DURING_PREG(
        9,
        R.string.risk_info_not_recom_during_preg),

    CONSUMPTION_WITH_MODERATION(
        10,
        R.string.risk_info_consumption_with_moderation),

    EAT_FRESH_AND_PASTEURIZED(
        11,
        R.string.risk_info_eat_fresh_and_pasterized),

    EAT_PASTEURIZED(
        12,
        R.string.risk_info_eat_pasterized),

    EAT_PASTEURIZED_WELL_DONE(
        13,
        R.string.risk_info_eat_pasterized_well_done),

    EAT_PASTEURIZED_LIMIT_WINE(
        14,
        R.string.risk_info_eat_pasterized_limit_wine),

    EAT_QUICKLY(
        15,
        R.string.risk_info_eat_quickly),

    EAT_INDUSTRIAL(
        16,
        R.string.risk_info_eat_industrial),

    AVOID_IN_EARLY_PREGNANCY(
        17,
        R.string.risk_info_avoid_early_pregnancy),

    AVOID_CONSUMPTION_RAW_HAM(
        18,
        R.string.risk_info_avoid_raw_ham),

    AVOID_ALCOHOL(
        19,
        R.string.risk_info_avoid_alcohol),

    AVOID_MAYONNAISE(
        20,
        R.string.risk_info_avoid_mayonnaise),

    AVOID_RAW_MEAT(
        21,
        R.string.risk_info_avoid_raw_meat),

    LIMIT_CONSUMPTION(
        22,
        R.string.risk_info_limit_consumption),

    LIMIT_CONSUMPTION_ASPARTAME(
        23,
        R.string.risk_info_limit_aspartame),

    LIMIT_CAFFEINE(
        24,
        R.string.risk_info_limit_caffeine),

    LIMIT_VITAMIN_A(
        25,
        R.string.risk_info_limit_vitamin_a),

    LIMIT_DECAFFEINATED(
        26,
        R.string.risk_info_limit_decaffeinated),

    LIMIT_HEAVY_METALS(
        27,
        R.string.risk_info_limit_heavy_metals),

    LIMIT_SOJA(
        28,
        R.string.risk_info_limit_soja),

    LIMIT_PLANTS(
        29,
        R.string.risk_info_limit_plants),

    PRIVILEGE_INDUSTRIAL_ICECREAMS(
        30,
        R.string.risk_info_privilege_ice),

    RAW_EGGS(
        31,
        R.string.risk_info_raw_eggs),

    CHECK_COMPOSITION(
        32,
        R.string.risk_info_check_composition),

    CHECK_EGGS_FRESHNESS_WELL_DONE(
        33,
        R.string.risk_info_check_eggs_freshness_well_done),

    CHECK_FRESHNESS_WELL_DONE(
        34,
        R.string.risk_info_check_freshness_well_done);


    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    companion object {

        fun getReadableValueFor(context: Context,
                                food: FoodModel): String =
            context.getString(getRiskInfoForId(food.info).nameRes)

        private fun getRiskInfoForId(id: Int): RiskInfo {
            values().forEach { info ->
                if (info.id == id) {
                    return info
                }
            }
            return NONE
        }

    }

}
