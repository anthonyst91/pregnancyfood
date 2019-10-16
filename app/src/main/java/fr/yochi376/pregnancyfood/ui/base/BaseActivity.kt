package fr.yochi376.pregnancyfood.ui.base

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.annotation.CallSuper
import androidx.appcompat.app.AppCompatActivity

abstract class BaseActivity: AppCompatActivity() {

    ////////////////////////////////////////////
    // Lifecycle ///////////////////////////////
    ////////////////////////////////////////////

    @CallSuper
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        supportActionBar?.setDisplayHomeAsUpEnabled(showBackArrow())
    }

    @CallSuper
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (!showBackArrow()) {
            return super.onOptionsItemSelected(item)
        }
        when (item.itemId) {
            android.R.id.home -> {
                finish()
                return true
            }
        }
        return super.onOptionsItemSelected(item)
    }

    @CallSuper
    override fun onCreateOptionsMenu(menu: Menu) = true

    ////////////////////////////////////////////
    // Abstract Methods ////////////////////////
    ////////////////////////////////////////////

    open fun showBackArrow(): Boolean = false

}