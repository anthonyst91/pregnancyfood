package fr.yochi376.pregnancyfood.core.model

import android.media.audiofx.DynamicsProcessing
import androidx.annotation.StringRes
import fr.yochi376.pregnancyfood.R

enum class RiskInfo (@StringRes val nameRes: Int) {

    WELL_DONE(
        R.string.risk_info_well_done),

    WELL_DONE_IF_RAW_MILK(
        R.string.risk_info_well_done_if_raw_milk),

    WELL_DONE_MERINGUE(
        R.string.risk_info_well_done_meringue),

    WELL_DONE_MEAT(
        R.string.risk_info_well_done_meat),

    WASH_BEFORE(
        R.string.risk_info_wash_before),

    WASH_BEFORE_WELL_DONE(
        R.string.risk_info_wash_before_well_done),

    WASH_BEFORE_LIMIT(
        R.string.risk_info_wash_before_limit)
};

/*Consommation déconseillée (présence de statines)
Consommation déconseillée pendant la grossesse
Consommer avec modération
Consommer frais et pasteurisé
Consommer pasteurisé
Consommer pasteurisé, bien cuire
Consommer pasteurisé, limiter la consommation (vin)
Consommer rapidement
Consommer si industriel
Eviter en début de grossesse
Eviter la consommation (présence de jambon cru)
Eviter la consommation d'alcool
Eviter la consommation de mayonnaise maison
Eviter la consommation de viande crue
Limiter la consommation
Limiter la consommation (aspartame)
Limiter la consommation (caféine)
Limiter la consommation (forte concentration de vitamine A)
Limiter la consommation (produits décaféinés)
Limiter la consommation (présence de métaux lourds)
Limiter la consommation (soja: problèmes hormonaux)
Limiter la consommation (suivant origine des plantes)
Privilégier les glaces industrielles
Présence d'oeufs crus
Vérifier la composition
Vérifier la fraicheur des oeufs, bien cuire
Vérifier la fraicheur, bien cuire */