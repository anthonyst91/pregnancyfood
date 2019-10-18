package fr.yochi376.pregnancyfood.util.dialog

import android.app.Dialog
import android.os.Bundle
import android.webkit.WebView
import androidx.annotation.StringRes
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.DialogFragment

abstract class HtmlContentDialog : DialogFragment() {

    ////////////////////////////////////////////
    // Abstract Methods ////////////////////////
    ////////////////////////////////////////////

    abstract fun getHtmlFileName(): String

    @StringRes
    abstract fun getDialogTitleRes(): Int

    ////////////////////////////////////////////
    // Lifecycle ///////////////////////////////
    ////////////////////////////////////////////

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val webView = WebView(requireActivity())
        webView.loadUrl("file:///android_asset/${getHtmlFileName()}.html")

        return AlertDialog.Builder(requireActivity())
            .setTitle(getString(getDialogTitleRes()))
            .setView(webView)
            .setPositiveButton(android.R.string.ok) { dialog, _ -> dialog.dismiss() }
            .create()
    }

    fun show(activity: AppCompatActivity) {
        val fragmentManager = activity.supportFragmentManager
        val fragmentTransaction = fragmentManager.beginTransaction()
        val previousFragment = fragmentManager.findFragmentByTag(getHtmlFileName())
        if (previousFragment != null) {
            fragmentTransaction.remove(previousFragment)
        }
        fragmentTransaction.addToBackStack(null)

        show(fragmentTransaction, getHtmlFileName())
    }

}