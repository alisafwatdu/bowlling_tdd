package org.example
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class GameTest {

    @Test
    fun `roll zero should return zero`(){
        val game = Game()
        game.roll(0)
        val actual = game.getTotalScore()
        val expected = 0
        assertEquals(expected, actual)
    }

    @Test
    fun `roll one should return one `(){
        val game = Game()
        game.roll(1)
        val actual = game.getTotalScore()
        val expected = 1
        assertEquals(expected, actual)
    }
}