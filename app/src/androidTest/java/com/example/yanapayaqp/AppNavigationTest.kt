package com.example.yanapayaqp

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AppNavigationTest {

    @get:Rule
    val rule = createAndroidComposeRule<MainActivity>()

    private fun waitForTag(tag: String, timeoutMs: Long = 15_000) {
        rule.waitUntil(timeoutMs) {
            rule.onAllNodesWithTag(tag).fetchSemanticsNodes().isNotEmpty()
        }
    }

    @Test
    fun homeToExploreSearchAndOpenDetail() {
        waitForTag("tab_explore")
        rule.onNodeWithTag("tab_home").assertIsSelected()

        rule.onNodeWithTag("tab_explore").performClick()
        waitForTag("search_field")

        rule.onNodeWithTag("search_field").performTextInput("misti")
        waitForTag("place_misti")
        rule.waitUntil(5_000) {
            rule.onAllNodesWithTag("place_plaza_armas").fetchSemanticsNodes().isEmpty()
        }

        rule.onNodeWithTag("place_misti").performClick()
        waitForTag("detail_screen")

        rule.activityRule.scenario.onActivity { it.onBackPressedDispatcher.onBackPressed() }
        waitForTag("search_field")
        rule.onNodeWithTag("place_misti").assertIsDisplayed()
    }

    @Test
    fun bottomTabsNavigate() {
        waitForTag("tab_map")

        rule.onNodeWithTag("tab_map").performClick()
        rule.onNodeWithTag("tab_map").assertIsSelected()

        rule.onNodeWithTag("tab_favorites").performClick()
        rule.onNodeWithTag("tab_favorites").assertIsSelected()

        rule.onNodeWithTag("tab_home").performClick()
        rule.onNodeWithTag("tab_home").assertIsSelected()
    }
}
