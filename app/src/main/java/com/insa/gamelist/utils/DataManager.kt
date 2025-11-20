package com.insa.gamelist.utils

import android.content.Context
import android.util.Log
import com.insa.gamelist.R
import com.insa.gamelist.models.Game
import com.squareup.moshi.JsonAdapter
import com.squareup.moshi.Moshi
import com.squareup.moshi.Types
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import java.io.BufferedReader
import java.io.IOException
import java.io.InputStreamReader

object DataManager {
    // TODO : Uncomment before implementing the readFile method
    // TODO : add the attribute games
    var games: List<Game> ?= listOf()

    fun readFile(context : Context){

        val moshi = Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .build()
        val type = Types.newParameterizedType(List::class.java, Game::class.java)
        val jsonAdapter : JsonAdapter<List<Game>> = moshi.adapter(type)

        try {
            val inputStream = context.resources.openRawResource(R.raw.gamelist)
            val inputStreamReader = InputStreamReader(inputStream)
            val bufferedReader = BufferedReader(inputStreamReader)

            var line = bufferedReader.readLine()
            val stringBuilder = StringBuilder()

            while (line != null){
                stringBuilder.append(line)
                line = bufferedReader.readLine()
            }
            val jsonString = stringBuilder.toString()
            // TODO : initialize games from jsonString
            games = jsonAdapter.fromJson(jsonString)
        }
        catch (e : IOException){
            e.printStackTrace()
        }
    }

    //TODO : function getGame(pos:Int)
    fun getGame(pos: Int) : Game ?{
        return games?.get(pos)
    }
}