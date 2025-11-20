package com.insa.gamelist

import com.insa.gamelist.models.Game
import org.junit.Test

import org.junit.Assert.*
import org.junit.Before
import org.junit.BeforeClass

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {

    private lateinit var g: Game

    @Before
    fun setUp() {
        g = Game(
            1,
            "Hades",
            "Roguelite",
            listOf("PS4", "PS5", "Xbox One", "Xbox X|S", "PC", "Switch"),
            "Supergiant Games",
            "Supergiant Games",
            1600293600,
            "image.png",
            "description",
            true
        )
    }

    @Test
    fun gameFavoriteTest(){
        assertTrue(g.isFavorite)
    }

    @Test
    fun gameIdTest(){
        assertEquals(1,g.id)
    }

    @Test
    fun gameTitleTest(){
        assertEquals("Hades",g.title)
    }
}