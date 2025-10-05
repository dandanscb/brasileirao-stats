package br.com.brasileirao.stats.app.stats.repository.mapper

import br.com.brasileirao.stats.app.stats.model.MatchModel
import br.com.brasileirao.stats.app.stats.model.MatchesModel
import br.com.brasileirao.stats.app.stats.model.TeamModel
import br.com.brasileirao.stats.app.stats.model.TeamsEnum
import br.com.brasileirao.stats.app.stats.repository.response.MatchResponse
import kotlin.collections.forEach

object StatsMapperImpl {

    fun convertMatchesResponseToRoundMatchesModel(response: List<MatchResponse>): MatchesModel {
        if (response.isEmpty()) {
            return MatchesModel(
                teams = mutableListOf(),
                matches = 0,
                rounds = 0
            )
        } else {
            val biggestRound: Int = response.maxByOrNull { it.rodada }?.rodada ?: 0

            val matchesByTeam: Map<TeamsEnum, List<MatchResponse>> =
                TeamsEnum.entries.associateWith { team ->
                    response.filter { it.time_casa == team.teamName || it.time_fora == team.teamName }
                }


            val teams: List<TeamModel> = matchesByTeam.map { (team, matches) ->
                var goalsFor = 0
                var goalsAgainst = 0
                var kicks = 0
                var saves = 0
                var cornersTaken = 0
                var cornersConceded = 0
                var fouls = 0
                var yellowCards = 0
                var redCards = 0
                var wins = 0
                var draws = 0
                var losses = 0
                var gamesPostponed = 0

                val homeMatches = mutableListOf<MatchModel>()
                val awayMatches = mutableListOf<MatchModel>()
                val allMatches: List<MatchModel> =
                    matches.map { convertMatchResponseToMatchModel(it) }

                matches.forEach { match ->
                    if (match.gols_casa == null || match.gols_fora == null) {
                        gamesPostponed += 1
                    }

                    when (team.teamName) {
                        match.time_casa -> {
                            goalsFor += match.gols_casa ?: 0
                            goalsAgainst += match.gols_fora ?: 0
                            kicks += match.chutes_casa ?: 0
                            saves += match.defesa_casa ?: 0
                            cornersTaken += match.escanteio_casa ?: 0
                            cornersConceded += match.escanteio_fora ?: 0
                            fouls += match.faltas_casa ?: 0
                            yellowCards += match.amarelo_casa ?: 0
                            redCards += match.vermelho_casa ?: 0

                            match.gols_casa?.let { goalsHome ->
                                match.gols_fora?.let { goalsAway ->
                                    if (goalsHome > goalsAway) {
                                        wins += 1
                                    } else if (goalsHome == goalsAway) {
                                        draws += 1
                                    } else {
                                        losses += 1
                                    }
                                }
                            }
                            homeMatches.add(convertMatchResponseToMatchModel(match))


                        }

                        match.time_fora -> {
                            goalsFor += match.gols_fora ?: 0
                            goalsAgainst += match.gols_casa ?: 0
                            kicks += match.chutes_fora ?: 0
                            saves += match.defesa_fora ?: 0
                            cornersTaken += match.escanteio_fora ?: 0
                            cornersConceded += match.escanteio_casa ?: 0
                            fouls += match.faltas_fora ?: 0
                            yellowCards += match.amarelo_fora ?: 0
                            redCards += match.vermelho_fora ?: 0

                            match.gols_casa?.let { goalsHome ->
                                match.gols_fora?.let { goalsAway ->
                                    if (goalsHome < goalsAway) {
                                        wins += 1
                                    } else if (goalsHome == goalsAway) {
                                        draws += 1
                                    } else {
                                        losses += 1
                                    }
                                }
                            }

                            awayMatches.add(convertMatchResponseToMatchModel(match))
                        }
                    }
                }

                val points = wins * 3 + draws

                TeamModel(
                    homeMatches = homeMatches,
                    awayMatches = awayMatches,
                    allMatches = allMatches,
                    name = team.teamName,
                    points = points,
                    matchesPlayed = matches.size - gamesPostponed,
                    wins = wins,
                    draws = draws,
                    losses = losses,
                    goalsFor = goalsFor,
                    goalsAgainst = goalsAgainst,
                    goalDifference = goalsFor - goalsAgainst,
                    kicks = kicks,
                    saves = saves,
                    cornersTaken = cornersTaken,
                    cornersConceded = cornersConceded,
                    cornersInMatch = cornersTaken + cornersConceded,
                    fouls = fouls,
                    yellowCards = yellowCards,
                    redCards = redCards
                )
            }

            return MatchesModel(
                teams = teams.sortedWith(
                    compareByDescending<TeamModel> { it.points }
                        .thenByDescending { it.wins }
                        .thenByDescending { it.goalDifference }
                ),
                matches = response.size,
                rounds = biggestRound
            )
        }
    }

    private fun convertMatchResponseToMatchModel(response: MatchResponse) =
        MatchModel(
            year = response.ano,
            round = response.rodada,
            homeTeam = response.time_casa,
            awayTeam = response.time_fora,
            homeGoals = response.gols_casa ?: 0,
            awayGoals = response.gols_fora ?: 0,
            homeKicks = response.chutes_casa ?: 0,
            awayKicks = response.chutes_fora ?: 0,
            homeSaves = response.defesa_casa ?: 0,
            awaySaves = response.defesa_fora ?: 0,
            homeCorners = response.escanteio_casa ?: 0,
            awayCorners = response.escanteio_fora ?: 0,
            homeFouls = response.faltas_casa ?: 0,
            awayFouls = response.faltas_fora ?: 0,
            homeYellowCards = response.amarelo_casa ?: 0,
            awayYellowCards = response.amarelo_fora ?: 0,
            homeRedCards = response.vermelho_casa ?: 0,
            awayRedCards = response.vermelho_fora ?: 0
        )
}
