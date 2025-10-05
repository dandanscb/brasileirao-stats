package br.com.brasileirao.stats.app.stats.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.brasileirao.stats.app.stats.usecase.StatsUseCaseImpl
import br.com.brasileirao.stats.app.stats.usecase.StatsUseCaseState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StatsViewModel
@Inject
constructor(
    private val useCase: StatsUseCaseImpl
) : ViewModel() {

    private val finishedMatchesMutableViewState: MutableLiveData<StatsViewModelState.GetFinishedMatches> =
        MutableLiveData()
    val finishedMatchesViewState: LiveData<StatsViewModelState.GetFinishedMatches> =
        finishedMatchesMutableViewState

    private val clashesMutableViewState: MutableLiveData<StatsViewModelState.GetRoundMatches> =
        MutableLiveData()
    val clashesViewState: LiveData<StatsViewModelState.GetRoundMatches> =
        clashesMutableViewState

    fun getFinishedMatches() {
        viewModelScope.launch {
            val result = useCase.getFinishedMatches()
            handleFinishedMatches(result)
        }
    }

    fun getRoundMatches(round: Int) {
        viewModelScope.launch {
            val result = useCase.getRoundMatches(round)
            handleRoundMatches(result)
        }
    }

    private fun handleFinishedMatches(result: StatsUseCaseState.GetFinishedMatches) {
        when (result) {
            is StatsUseCaseState.GetFinishedMatches.Success -> {
                finishedMatchesMutableViewState.value =
                    StatsViewModelState.GetFinishedMatches.Success(result.matches)
            }

            is StatsUseCaseState.GetFinishedMatches.NoData -> {
                finishedMatchesMutableViewState.value = StatsViewModelState.GetFinishedMatches.NoData
            }
        }
    }

    private fun handleRoundMatches(result: StatsUseCaseState.GetRoundMatches) {
        when (result) {
            is StatsUseCaseState.GetRoundMatches.Success -> {
                clashesMutableViewState.value =
                    StatsViewModelState.GetRoundMatches.Success(result.clashes)
            }

            is StatsUseCaseState.GetRoundMatches.NoData -> {
                clashesMutableViewState.value = StatsViewModelState.GetRoundMatches.NoData
            }
        }
    }
}
