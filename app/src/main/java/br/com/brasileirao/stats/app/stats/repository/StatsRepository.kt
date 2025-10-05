package br.com.brasileirao.stats.app.stats.repository

import br.com.brasileirao.stats.app.stats.model.MatchesModel

interface StatsRepository {

    suspend fun getFinishedMatches(): MatchesModel?
}
