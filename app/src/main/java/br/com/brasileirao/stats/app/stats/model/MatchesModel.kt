package br.com.brasileirao.stats.app.stats.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class MatchesModel(
    val teams: List<TeamModel>,
    val matches: Int,
    val rounds: Int
) : Parcelable
