package com.insa.gamelist

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SearchView
import android.widget.Toast
import com.insa.gamelist.adapters.GameAdapter
import com.insa.gamelist.databinding.ListFragmentBinding
import com.insa.gamelist.utils.DataManager
import com.insa.gamelist.utils.DataManager.games

class ListFragment : Fragment() {
    private var _binding : ListFragmentBinding? = null
    private val binding
        get() = _binding!!
    private lateinit var gameAdapter: GameAdapter
    private lateinit var gameSearchView: SearchView
    private lateinit var sharedFavorites : SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        sharedFavorites = requireActivity().getSharedPreferences("FavoriteGames", Context.MODE_PRIVATE)
    }

    /* Save the favorite state of a game with SharedPreferences */
    fun saveFavoriteState(gameId: Int, isFavorite: Boolean){
        with(sharedFavorites.edit()){
            putBoolean(gameId.toString(), isFavorite)
            apply()
        }
    }

    /* Retrieve the favorite state of a game with SharedPreferences */
    fun getFavoriteState(gameId: Int): Boolean {
        return sharedFavorites.getBoolean(gameId.toString(), false)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = ListFragmentBinding.inflate(layoutInflater)
        val view = inflater.inflate(R.layout.list_fragment, container, false)
        gameSearchView = view.findViewById(R.id.game_search_view)

        /* -- List of games -- */
        DataManager.readFile(requireContext())

        /* -- GameAdapter -- */
        gameAdapter = GameAdapter(games ?: emptyList(), this)
        binding.gamesRecyclerView.adapter = gameAdapter

        /* Sort games */
        fun sortGames() {
            if (binding.titleBox.isChecked && binding.favoriteBox.isChecked) {
                val sortedGames = games?.sortedWith(compareBy { it.title })?.filter { it.isFavorite }
                gameAdapter.updateGames(sortedGames ?: emptyList())
                Toast.makeText(context, "Tri par titre et favoris", Toast.LENGTH_SHORT).show()
            } else if (binding.titleBox.isChecked) {
                 val sortedGames = games?.sortedWith(compareBy { it.title })
                gameAdapter.updateGames(sortedGames ?: emptyList())
                Toast.makeText(context, "Tri par titre", Toast.LENGTH_SHORT).show()
            } else if (binding.favoriteBox.isChecked) {
                val sortedGames = games?.filter { it.isFavorite }
                gameAdapter.updateGames(sortedGames ?: emptyList())
                Toast.makeText(context, "Tri par favoris", Toast.LENGTH_SHORT).show()
            } else {
                gameAdapter.updateGames(games ?: emptyList())
                Toast.makeText(context, "Tri par défaut", Toast.LENGTH_SHORT).show()
            }
        }

        /* Sort games by title */
        binding.favoriteBox.setOnCheckedChangeListener { _, _ ->
            sortGames()
        }

        /* Sort games by favorite */
        binding.titleBox.setOnCheckedChangeListener { _, _ ->
            sortGames()
        }

        /* Display number of games in search bar */
        binding.gameSearchView.queryHint = resources.getString(R.string.queryHintSV, games?.size.toString())

        /* Search bar */
        binding.gameSearchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                gameSearchView.clearFocus()
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                val filteredGames = games?.filter { game ->
                    game.title.contains(newText ?: "", ignoreCase = true)
                } ?: emptyList()

                gameAdapter.updateGames(filteredGames)
                return true
            }
        })
        return binding.root
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}