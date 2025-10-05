package br.com.brasileirao.stats.app.stats.model

enum class TeamsEnum(val id: Int, val teamName: String) {
    ATLETICO_MG(1, "Atlético-MG"),
    BAHIA(2, "Bahia"),
    BOTAFOGO(3, "Botafogo"),
    RB_BRAGANTINO(4, "RB Bragantino"),
    CEARA(5, "Ceará"),
    CORINTHIANS(6, "Corinthians"),
    CRUZEIRO(7, "Cruzeiro"),
    FLAMENGO(8, "Flamengo"),
    FLUMINENSE(9, "Fluminense"),
    FORTALEZA(10, "Fortaleza"),
    GREMIO(11, "Grêmio"),
    INTERNACIONAL(12, "Internacional"),
    JUVENTUDE(13, "Juventude"),
    MIRASSOL(14, "Mirassol"),
    PALMEIRAS(15, "Palmeiras"),
    SANTOS(16, "Santos"),
    SAO_PAULO(17, "São Paulo"),
    SPORT(18, "Sport"),
    VASCO(19, "Vasco"),
    VITORIA(20, "Vitória");


    companion object {
        fun fromTeamName(name: String): TeamsEnum? {
            return entries.find { it.teamName == name }
        }
    }
}
