package br.com.brasileirao.stats.app.stats.repository

import br.com.brasileirao.stats.app.stats.model.MatchesModel
import br.com.brasileirao.stats.app.stats.repository.mapper.StatsMapperImpl
import br.com.brasileirao.stats.app.stats.repository.response.MatchResponse
import br.com.brasileirao.stats.commons.network.ApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class StatsRepositoryImpl @Inject constructor(private val apiService: ApiService) :
    StatsRepository {

    override suspend fun getFinishedMatches(): MatchesModel? {
        return try {
            val matchesResponses: List<MatchResponse>? = withContext(Dispatchers.IO) {
                apiService.getMatches().execute().body()
            }
            matchesResponses?.let {
                StatsMapperImpl.convertMatchesResponseToRoundMatchesModel(it)
            } ?: run {
                null
            }
        } catch (e: Exception) {
            null
        }
    }
}