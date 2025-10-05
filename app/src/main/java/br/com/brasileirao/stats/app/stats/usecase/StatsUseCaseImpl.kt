package br.com.brasileirao.stats.app.stats.usecase

import br.com.brasileirao.stats.app.stats.repository.StatsRepositoryImpl
import javax.inject.Inject

class StatsUseCaseImpl @Inject constructor(private val repository: StatsRepositoryImpl) :
    StatsUseCase {

    override suspend fun getFinishedMatches(): StatsUseCaseState.GetFinishedMatches {
        val response = repository.getFinishedMatches()
        return response?.let {
            StatsUseCaseState.GetFinishedMatches.Success(it)
        } ?: run {
            StatsUseCaseState.GetFinishedMatches.NoData
        }
    }

    override suspend fun getRoundMatches(round: Int): StatsUseCaseState.GetRoundMatches {
//        val response = repository.getRoundMatches(round)
//        return response?.let {
//            StatsUseCaseState.GetRoundMatches.Success(it)
//        } ?: run {
//            StatsUseCaseState.GetRoundMatches.NoData
//        }
        return StatsUseCaseState.GetRoundMatches.NoData
    }
}
