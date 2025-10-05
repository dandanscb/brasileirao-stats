package br.com.brasileirao.stats.app.matches.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.RecyclerView
import br.com.brasileirao.stats.R
import br.com.brasileirao.stats.app.stats.viewmodel.StatsViewModel
import br.com.brasileirao.stats.app.stats.viewmodel.StatsViewModelFactory
import br.com.brasileirao.stats.app.stats.viewmodel.StatsViewModelState

class MatchesActivity : AppCompatActivity() {
    private var viewModel: StatsViewModel? = null
    private lateinit var clashesRv: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_leaderboard)
        clashesRv = findViewById(R.id.rvLeaderboard)
        initViewModel()
        initObservable()
    }

    private fun initViewModel() {
        val factory = StatsViewModelFactory()
        viewModel = ViewModelProvider(this, factory)[StatsViewModel::class.java]
        viewModel?.getRoundMatches(20)
    }

    private fun initObservable() {
        viewModel?.clashesViewState?.observe(this) {
            when (it) {
                is StatsViewModelState.GetRoundMatches.Success -> {
                    // not used yet
                }

                is StatsViewModelState.GetRoundMatches.NoData -> {
                    // not used yet
                }
            }
        }
    }
}