package fr.yochi376.pregnancyfood.ui.info

import android.os.Bundle
import android.view.HapticFeedbackConstants
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProviders
import com.google.android.gms.ads.AdRequest
import fr.yochi376.pregnancyfood.R
import fr.yochi376.pregnancyfood.ui.base.BaseFragment
import fr.yochi376.pregnancyfood.util.IntentFactory
import kotlinx.android.synthetic.main.fragment_info.*

class InfoFragment : BaseFragment() {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private lateinit var infoViewModel: InfoViewModel

    ////////////////////////////////////////////
    // Lifecycle ///////////////////////////////
    ////////////////////////////////////////////

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        infoViewModel =
            ViewModelProviders.of(this).get(InfoViewModel::class.java)
    }

    override fun onCreateView(inflater: LayoutInflater,
                              container: ViewGroup?,
                              savedInstanceState: Bundle?): View? =
        inflater.inflate(R.layout.fragment_info, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initAds()
        initListeners()
    }

    ////////////////////////////////////////////
    // Private Methods /////////////////////////
    ////////////////////////////////////////////

    private fun initAds() {
        val adRequest = AdRequest.Builder().build()
        ad_view.loadAd(adRequest)
    }

    private fun initListeners() {
        cv_ciqual.setOnClickListener {
            it.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)

            context?.let {
                getString(R.string.info_ciqual_url).run {
                    startActivity(IntentFactory.getBrowseIntent(this))
                }
            }
        }

        cv_contact.setOnClickListener {
            it.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)

            context?.let {
                getString(R.string.info_email).run {
                    startActivity(IntentFactory.getEmailIntent(it, this))
                }
            }
        }
    }

}