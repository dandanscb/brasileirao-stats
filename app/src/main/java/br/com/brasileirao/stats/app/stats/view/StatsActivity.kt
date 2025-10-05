package br.com.brasileirao.stats.app.stats.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.com.brasileirao.stats.R
import br.com.brasileirao.stats.app.stats.model.MatchesModel
import br.com.brasileirao.stats.app.stats.view.adapter.LeaderboardAdapter
import br.com.brasileirao.stats.app.stats.viewmodel.StatsViewModel
import br.com.brasileirao.stats.app.stats.viewmodel.StatsViewModelFactory
import br.com.brasileirao.stats.app.stats.viewmodel.StatsViewModelState

class StatsActivity : AppCompatActivity() {
    private var viewModel: StatsViewModel? = null
    private var roundMatchesCache: MatchesModel? = null
    private lateinit var leaderboard: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_leaderboard)
        leaderboard = findViewById(R.id.rvLeaderboard)
        initViewModel()
        initObservable()
    }

    private fun initViewModel() {
        val factory = StatsViewModelFactory()
        viewModel = ViewModelProvider(this, factory)[StatsViewModel::class.java]
        viewModel?.getFinishedMatches()
    }

    private fun initObservable() {
        viewModel?.finishedMatchesViewState?.observe(this) {
            when (it) {
                is StatsViewModelState.GetFinishedMatches.Success -> {
                    roundMatchesCache = it.matches

                    leaderboard.layoutManager = LinearLayoutManager(this)
                    leaderboard.adapter = LeaderboardAdapter(it.matches.teams)
                }

                is StatsViewModelState.GetFinishedMatches.NoData -> {
                    // not used yet
                }
            }
        }
    }
}
