package com.example.spotify_activity

import org.junit.Assert.assertEquals
import org.junit.Test

class CalculatorUniTest {
    @Test
    fun addTest(){
        //Given calculator class
        val calculator = Calculator()
        //When adding two numbers
        val result = calculator.add(2, 3)
        //Then
        assertEquals(5, result)
    }
}