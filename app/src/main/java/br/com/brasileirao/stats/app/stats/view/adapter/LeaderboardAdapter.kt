package br.com.brasileirao.stats.app.stats.view.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import br.com.brasileirao.stats.R
import br.com.brasileirao.stats.app.stats.model.TeamModel

class LeaderboardAdapter(
    private val teamList: List<TeamModel>
) : RecyclerView.Adapter<LeaderboardAdapter.LeaderboardViewHolder>() {

    inner class LeaderboardViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTeam: TextView = itemView.findViewById(R.id.tvTeam)
        val tvPoints: TextView = itemView.findViewById(R.id.tvPoints)
        val tvMatches: TextView = itemView.findViewById(R.id.tvMatches)
        val tvWins: TextView = itemView.findViewById(R.id.tvWins)
        val tvDraws: TextView = itemView.findViewById(R.id.tvDraws)
        val tvLosses: TextView = itemView.findViewById(R.id.tvLosses)
        val tvGoalsFor: TextView = itemView.findViewById(R.id.tvGoalsFor)
        val tvGoalsAgainst: TextView = itemView.findViewById(R.id.tvGoalsAgainst)
        val tvGoalsDifference: TextView = itemView.findViewById(R.id.tvGoalsDifference)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LeaderboardViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.adapter_leaderboard_item, parent, false)
        return LeaderboardViewHolder(view)
    }

    override fun onBindViewHolder(holder: LeaderboardViewHolder, position: Int) {
        val model = teamList[position]
        holder.tvTeam.text = model.name
        holder.tvPoints.text = model.points.toString()
        holder.tvMatches.text = model.matchesPlayed.toString()
        holder.tvWins.text = model.wins.toString()
        holder.tvDraws.text = model.draws.toString()
        holder.tvLosses.text = model.losses.toString()
        holder.tvGoalsFor.text = model.goalsFor.toString()
        holder.tvGoalsAgainst.text = model.goalsAgainst.toString()
        holder.tvGoalsDifference.text = model.goalDifference.toString()
    }

    override fun getItemCount(): Int = teamList.size
}