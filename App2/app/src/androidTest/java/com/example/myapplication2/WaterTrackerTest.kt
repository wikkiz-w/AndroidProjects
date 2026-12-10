package com.example.myapplication2

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class WaterTrackerTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Before
    fun setUp() {
        composeTestRule.setContent {
            MaterialTheme {
                WaterTracker()
            }
        }
    }


    @Test
    fun addWaterTest() {
        composeTestRule.onNodeWithText("+250 мл")
            .assertExists()
            .performClick()

        composeTestRule.onNodeWithTag("water_count")
            .assertTextEquals("250 мл")

        composeTestRule.onNodeWithText("+250 мл")
            .performClick()

        composeTestRule.onNodeWithTag("water_count")
            .assertTextEquals("500 мл")
    }


    @Test
    fun finishDayTest() {
        composeTestRule.onNodeWithText("+250 мл")
            .performClick()

        composeTestRule.onNodeWithText("Завершить день")
            .assertExists()
            .performClick()

        composeTestRule.onNodeWithTag("water_count")
            .assertTextEquals("0 мл")
    }


    @Test
    fun daysCountTest() {
        composeTestRule.onNodeWithTag("days_count")
            .assertTextEquals("Дней подряд: 0")

        repeat(2) {
            repeat(6) {
                composeTestRule.onNodeWithText("+250 мл")
                    .performClick()
            }

            composeTestRule.onNodeWithText("Завершить день")
                .performClick()
        }

        composeTestRule.onNodeWithTag("days_count")
            .assertTextEquals("Дней подряд: 2")

        composeTestRule.onNodeWithText("+250 мл")
            .performClick()

        composeTestRule.onNodeWithText("Завершить день")
            .performClick()

        composeTestRule.onNodeWithTag("days_count")
            .assertTextEquals("Дней подряд: 0")
    }
}