package br.com.brasileirao.stats.app.stats.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class MatchModel(
    val year: Int,
    val round: Int,
    val homeTeam: String,
    val awayTeam: String,
    val homeGoals: Int,
    val awayGoals: Int,
    val homeKicks: Int,
    val awayKicks: Int,
    val homeSaves: Int,
    val awaySaves: Int,
    val homeCorners: Int,
    val awayCorners: Int,
    val homeFouls: Int,
    val awayFouls: Int,
    val homeYellowCards: Int,
    val awayYellowCards: Int,
    val homeRedCards: Int,
    val awayRedCards: Int
) : Parcelable
