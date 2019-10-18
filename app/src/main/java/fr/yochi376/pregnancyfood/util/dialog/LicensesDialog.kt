package fr.yochi376.pregnancyfood.util.dialog

import fr.yochi376.pregnancyfood.R

class LicensesDialog : HtmlContentDialog() {

    ////////////////////////////////////////////
    // Implementation //////////////////////////
    ////////////////////////////////////////////

    override fun getHtmlFileName() = "open_source_licenses"

    override fun getDialogTitleRes() = R.string.open_source_licenses

}