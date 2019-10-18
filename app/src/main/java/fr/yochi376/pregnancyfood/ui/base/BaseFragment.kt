package fr.yochi376.pregnancyfood.ui.base

import androidx.fragment.app.Fragment
import fr.yochi376.pregnancyfood.ui.DashboardActivity

abstract class BaseFragment: Fragment() {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    val dashboard: DashboardActivity?
        get() = activity as DashboardActivity?

}