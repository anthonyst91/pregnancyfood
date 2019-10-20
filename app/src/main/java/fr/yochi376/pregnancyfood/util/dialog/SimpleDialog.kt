package fr.yochi376.pregnancyfood.util.dialog

import android.app.Dialog
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.DialogFragment

class SimpleDialog(private val title: String,
                   private val message: String,
                   private val cancelButton: Boolean = false,
                   private val onPositiveButtonClicked: () -> Unit): DialogFragment() {

    ////////////////////////////////////////////
    // Lifecycle ///////////////////////////////
    ////////////////////////////////////////////

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(requireActivity())
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton(android.R.string.ok) { dialog, _ -> run {
                onPositiveButtonClicked.invoke()
                dialog.dismiss()
            }}

        if (cancelButton) {
            builder.setNegativeButton(android.R.string.cancel) { dialog, _ -> dialog.dismiss() }
        }

        return builder.create()
    }

    fun show(activity: AppCompatActivity) {
        val fragmentManager = activity.supportFragmentManager
        val fragmentTransaction = fragmentManager.beginTransaction()
        val previousFragment = fragmentManager.findFragmentByTag(javaClass.simpleName)
        if (previousFragment != null) {
            fragmentTransaction.remove(previousFragment)
        }
        fragmentTransaction.addToBackStack(null)

        show(fragmentTransaction, javaClass.simpleName)
    }

}