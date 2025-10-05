package br.com.brasileirao.stats.app.stats.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import br.com.brasileirao.stats.app.stats.repository.StatsRepositoryImpl
import br.com.brasileirao.stats.app.stats.usecase.StatsUseCaseImpl
import br.com.brasileirao.stats.commons.network.ApiServiceImpl

class StatsViewModelFactory : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return StatsViewModel(
            useCase = StatsUseCaseImpl(
                repository = StatsRepositoryImpl(
                    apiService = ApiServiceImpl()
                )
            )
        ) as T
    }
}
