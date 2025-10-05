package br.com.brasileirao.stats.app.stats.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class TeamModel(
    val homeMatches: List<MatchModel>,
    val awayMatches: List<MatchModel>,
    val allMatches: List<MatchModel>,
    val name: String,
    val points: Int,
    val matchesPlayed: Int,
    val wins: Int,
    val draws: Int,
    val losses: Int,
    val goalsFor: Int,
    val goalsAgainst: Int,
    val goalDifference: Int,
    val kicks: Int,
    val saves: Int,
    val cornersTaken: Int,
    val cornersConceded: Int,
    val cornersInMatch: Int,
    val fouls: Int,
    val yellowCards: Int,
    val redCards: Int
) : Parcelable
