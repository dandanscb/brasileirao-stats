package br.com.brasileirao.stats.commons.network

import br.com.brasileirao.stats.app.stats.repository.response.MatchResponse
import retrofit2.Call
import retrofit2.http.GET

interface ApiService {

    @GET("jogos/")
    fun getMatches(): Call<List<MatchResponse>>
}
