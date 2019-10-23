package fr.yochi376.pregnancyfood.core.model

import android.os.Parcelable
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import kotlinx.android.parcel.Parcelize

@Parcelize
data class AdviceModel(@StringRes val advice: Int,
                       @DrawableRes val image: Int): Parcelable