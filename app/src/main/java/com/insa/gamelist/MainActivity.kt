package com.insa.gamelist

import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.LocaleList
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatDelegate
import com.insa.gamelist.adapters.GameAdapter
import com.insa.gamelist.databinding.ActivityMainBinding
import com.insa.gamelist.models.Game
import com.insa.gamelist.utils.DataManager
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private var _binding: ActivityMainBinding? = null
    private val binding
        get() = _binding!!
    private var games : List<Game>? = DataManager.games
    private lateinit var gameAdapter: GameAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityMainBinding.inflate(layoutInflater)
        loadLocale()
        setContentView(binding.root)

        /* GameAdapter */
        gameAdapter = GameAdapter(games ?: emptyList(), ListFragment())
    }

    /* Creation of the menu */
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        val inflater : MenuInflater = menuInflater
        inflater.inflate(R.menu.game_menu, menu)
        return true
    }

    /* Actions to do when an item is clicked in menu */
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            /* Change the theme to dark mode */
            R.id.dark_theme -> {
                if (gameAdapter.isNightMode(this)) {
                    Toast.makeText(this, "Le mode sombre est déjà activé", Toast.LENGTH_SHORT)
                        .show()
                } else {
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                    Toast.makeText(this, "Mode sombre activé", Toast.LENGTH_SHORT).show()
                }
                true
            }
            /* Change the theme to light mode */
            R.id.light_theme -> {
                if (!gameAdapter.isNightMode(this)) {
                    Toast.makeText(this, "Le mode clair est déjà activé", Toast.LENGTH_SHORT)
                        .show()
                } else {
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                    Toast.makeText(this, "Mode clair activé", Toast.LENGTH_SHORT).show()
                }
                true
            }
            /* Change language to French */
            R.id.french -> {
                if (resources.configuration.locales.get(0).language == "fr") {
                    Toast.makeText(this, "La langue est déjà en français", Toast.LENGTH_SHORT).show()
                } else{
                    setLocale("fr")
                    recreate()
                    Toast.makeText(this, "Langue changée en français", Toast.LENGTH_SHORT).show()
                }
                true
            }
            /* Change language to English */
            R.id.english -> {
                if (resources.configuration.locales.get(0).language == "en") {
                    Toast.makeText(this, "La langue est déjà en anglais", Toast.LENGTH_SHORT).show()
                } else {
                    setLocale("en")
                    recreate()
                    Toast.makeText(this, "Langue changée en anglais", Toast.LENGTH_SHORT).show()
                }
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun setLocale(localeToSet: String) {
        val localeListToSet = LocaleList(Locale(localeToSet))
        LocaleList.setDefault(localeListToSet)

        resources.configuration.setLocales(localeListToSet)
        resources.updateConfiguration(resources.configuration, resources.displayMetrics)

        val sharedPref = getSharedPreferences("Settings", Context.MODE_PRIVATE).edit()
        sharedPref.putString("locale_to_set", localeToSet)
        sharedPref.apply()
    }

    private fun loadLocale() {
        val sharedPref = getSharedPreferences("Settings", Context.MODE_PRIVATE)
        val localeToSet: String = sharedPref.getString("locale_to_set", "")!!
        setLocale(localeToSet)
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}
