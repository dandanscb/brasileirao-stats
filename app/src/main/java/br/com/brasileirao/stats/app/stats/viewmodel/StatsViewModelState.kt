package br.com.brasileirao.stats.app.stats.viewmodel

import br.com.brasileirao.stats.app.matches.model.ClashesModel
import br.com.brasileirao.stats.app.stats.model.MatchesModel

sealed class StatsViewModelState {

    sealed class GetFinishedMatches : StatsViewModelState() {
        data class Success(val matches: MatchesModel) : GetFinishedMatches()
        object NoData : GetFinishedMatches()
    }

    sealed class GetRoundMatches : StatsViewModelState() {
        data class Success(val clashes: List<ClashesModel>) : GetRoundMatches()
        object NoData : GetRoundMatches()
    }
}
