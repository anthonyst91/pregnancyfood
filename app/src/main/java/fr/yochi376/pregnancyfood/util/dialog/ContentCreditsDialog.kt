package fr.yochi376.pregnancyfood.util.dialog

import fr.yochi376.pregnancyfood.R

class ContentCreditsDialog : HtmlContentDialog() {

    ////////////////////////////////////////////
    // Implementation //////////////////////////
    ////////////////////////////////////////////

    override fun getHtmlFileName() = "content_credentials"

    override fun getDialogTitleRes() = R.string.content_credits

}