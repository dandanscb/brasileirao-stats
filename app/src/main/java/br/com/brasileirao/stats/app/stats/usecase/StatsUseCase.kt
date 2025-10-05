package br.com.brasileirao.stats.app.stats.usecase

interface StatsUseCase {

    suspend fun getFinishedMatches(): StatsUseCaseState.GetFinishedMatches

    suspend fun getRoundMatches(round: Int): StatsUseCaseState.GetRoundMatches
}
