package org.example

class Game {
    private var totalScore:Int = 0
    fun roll(oneRoll:Int){
        totalScore += oneRoll
    }
    fun getTotalScore():Int{
        return totalScore
    }
}