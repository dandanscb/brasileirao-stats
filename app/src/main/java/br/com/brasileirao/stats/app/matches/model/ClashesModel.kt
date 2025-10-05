package br.com.brasileirao.stats.app.matches.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class ClashesModel(
    val homeName: String,
    val awayName: String,
) : Parcelable
