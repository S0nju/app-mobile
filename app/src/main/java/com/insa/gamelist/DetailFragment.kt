package com.insa.gamelist

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.insa.gamelist.adapters.ConsoleAdapter
import com.insa.gamelist.adapters.GameAdapter
import com.insa.gamelist.databinding.DetailGameFragmentBinding
import com.insa.gamelist.extensions.load
import com.insa.gamelist.models.Game
import com.insa.gamelist.utils.DataManager
import java.text.SimpleDateFormat

class DetailFragment : Fragment() {
    private var _binding: DetailGameFragmentBinding? = null
    private val navArgs by navArgs<DetailFragmentArgs>()
    private val binding
        get() = _binding!!
    private var currentGameIndex: Int = 0
    private lateinit var gameAdapter: GameAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = DetailGameFragmentBinding.inflate(layoutInflater)

        val gameSelected = DataManager.getGame(navArgs.gameID)
        val sdf = SimpleDateFormat("dd/MM/yyyy")
        val date = sdf.format(gameSelected?.timestamp?.times(1000))
        val currentLanguage = resources.configuration.locales.get(0).language

        binding.detailGameTitle.text = gameSelected?.title
        gameSelected?.let { binding.detailGameImage.load(it.image) }
        binding.detailGameDate.text = resources.getString(R.string.detailGameDate, date)
        binding.detailGameGenre.text =
            resources.getString(R.string.detailGameGenre, gameSelected?.type)
        binding.detailGameEditor.text =
            resources.getString(R.string.detailGameEditor, gameSelected?.editor)
        binding.detailGameDescription.text = resources.getString(R.string.detailGameDescription, gameSelected?.description)
        binding.detailGameDev.text =
            resources.getString(R.string.detailGameDev, gameSelected?.developer)

        /* GameAdapter */
        gameAdapter = GameAdapter(DataManager.games ?: emptyList(), ListFragment())

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val game = DataManager.getGame(navArgs.gameID)

        currentGameIndex = DataManager.games?.indexOfFirst { it.id == navArgs.gameID} ?: 0

        /* Display game consoles */
        val consoleRV = binding.detailGameConsoleRV
        consoleRV.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)

        /* Associate each console to its image */
        val consoleUrls = mapOf(
            "PC" to resources.getString(R.string.ic_pc_url),
            "Xbox One" to resources.getString(R.string.ic_xbox_one_url),
            "Xbox X|S" to resources.getString(R.string.ic_xbox_series_url),
            "PS4" to resources.getString(R.string.ic_ps4_url),
            "PS5" to resources.getString(R.string.ic_ps5_url),
            "Switch" to resources.getString(R.string.ic_switch_url)
        )

        val gameConsoles = game?.console?.map { console ->
            consoleUrls[console]
        } ?: emptyList()

        val consoleAdapter = ConsoleAdapter(gameConsoles)

        consoleRV.adapter = consoleAdapter

        /* Next button */
        binding.nextGameButton.setOnClickListener {
            getNextGame()?.let { nextGame ->
                val action = DetailFragmentDirections.actionDetailFragmentSelf(nextGame.id)
                view.findNavController().navigate(action)
            }
        }

        /* Previous button */
        binding.prevGameButton.setOnClickListener {
            getPreviousGame()?.let { previousGame ->
                val action = DetailFragmentDirections.actionDetailFragmentSelf(previousGame.id)
                view.findNavController().navigate(action)
            }
        }

        /* Disable the previous button if the user is on the first game */
        binding.prevGameButton.isEnabled = currentGameIndex >= 0

        /* Disable the next button if the user is on the last game */
        binding.nextGameButton.isEnabled = currentGameIndex < (DataManager.games?.size ?: 0) - 2

        /* Home button */
        binding.homeButton.setOnClickListener {
            val action = DetailFragmentDirections.actionDetailFragmentToListFragment()
            view.findNavController().navigate(action)
        }
    }

    /* Function to get the next game */
    private fun getNextGame(): Game? {
        // Check if there is a next game
        if (currentGameIndex < (DataManager.games?.size ?: 0)) {
            // Increase the current game index and return the next game
            currentGameIndex++
            return DataManager.games?.get(currentGameIndex)
        }
        return null
    }

    /* Function to get the previous game */
    private fun getPreviousGame(): Game? {
        // Check if there is a previous game
        if (currentGameIndex > 0) {
            // Decrease the current game index and return the previous game
            currentGameIndex--
            return DataManager.games?.get(currentGameIndex)
        }
        return null
    }
}