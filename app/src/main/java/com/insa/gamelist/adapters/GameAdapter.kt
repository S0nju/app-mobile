package com.insa.gamelist.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.FragmentActivity
import androidx.navigation.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.insa.gamelist.ListFragment
import com.insa.gamelist.ListFragmentDirections
import com.insa.gamelist.R
import com.insa.gamelist.extensions.load
import com.insa.gamelist.models.Game

class GameAdapter(private var games: List<Game>, private val listFragment: ListFragment) : RecyclerView.Adapter<GameAdapter.ViewHolder>(){

    inner class ViewHolder(itemView : View) : RecyclerView.ViewHolder(itemView) {
        val gameIdTv : TextView = itemView.findViewById(R.id.gameId)
        val gameTitleTv : TextView = itemView.findViewById(R.id.gameTitle)
        val gameImageIv : ImageView = itemView.findViewById(R.id.gameImage)
        val favoriteIconIv : ImageView = itemView.findViewById(R.id.favorite_icon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val gameView = inflater.inflate(R.layout.a_game_layout, parent, false)
        return ViewHolder(gameView)
    }

    override fun getItemCount(): Int = games.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val game = games[position]
        holder.gameIdTv.text = game.id.toString()
        holder.gameTitleTv.text = game.title
        holder.gameImageIv.load(game.image)

        /* Retrieve the favorite state of the game */
        game.isFavorite = listFragment.getFavoriteState(game.id)

        /* Set the favorite icon */
        if (isNightMode(holder.itemView.context)) {
            if (game.isFavorite) {
                holder.favoriteIconIv.setImageResource(R.drawable.heart_filled_white)
            } else {
                holder.favoriteIconIv.setImageResource(R.drawable.heart_white)
            }
        }else{
            if (game.isFavorite) {
                holder.favoriteIconIv.setImageResource(R.drawable.heart_filled)
            } else {
                holder.favoriteIconIv.setImageResource(R.drawable.heart)
            }
        }

        /* Show details when clicking on a game */
        holder.itemView.setOnClickListener {
            val action = ListFragmentDirections.actionListFragmentToDetailFragment(game.id-1)
            holder.itemView.findNavController().navigate(action)
        }

        /* Add or remove a game from favorites */
        holder.favoriteIconIv.setOnClickListener {
            game.isFavorite = !game.isFavorite
            listFragment.saveFavoriteState(game.id, game.isFavorite) // Save the favorite state for the game
            notifyItemChanged(position)
            if (game.isFavorite) Toast.makeText(holder.itemView.context, "${game.title} a été ajouté aux favoris", Toast.LENGTH_SHORT).show()
            else Toast.makeText(holder.itemView.context, "${game.title} a été retiré des favoris", Toast.LENGTH_SHORT).show()
        }
    }

    /* Update the list of games */
    fun updateGames(newGames : List<Game>) {
        games = newGames
        notifyDataSetChanged()
    }

    /* Check if dark mode is already enabled or not */
    fun isNightMode(context : Context) : Boolean{
        val nightModeFlags = context.resources.configuration.uiMode and android.content.res.Configuration.UI_MODE_NIGHT_MASK
        return nightModeFlags == android.content.res.Configuration.UI_MODE_NIGHT_YES
    }
}