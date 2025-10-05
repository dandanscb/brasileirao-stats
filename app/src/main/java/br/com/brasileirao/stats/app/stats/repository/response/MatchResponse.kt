package br.com.brasileirao.stats.app.stats.repository.response

data class MatchResponse(
    val id: Int,
    val ano: Int,
    val rodada: Int,
    val time_casa: String,
    val time_fora: String,
    val gols_casa: Int?,
    val gols_fora: Int?,
    val chutes_casa: Int?,
    val chutes_fora: Int?,
    val defesa_casa: Int?,
    val defesa_fora: Int?,
    val escanteio_casa: Int?,
    val escanteio_fora: Int?,
    val faltas_casa: Int?,
    val faltas_fora: Int?,
    val amarelo_casa: Int?,
    val amarelo_fora: Int?,
    val vermelho_casa: Int?,
    val vermelho_fora: Int?
)
