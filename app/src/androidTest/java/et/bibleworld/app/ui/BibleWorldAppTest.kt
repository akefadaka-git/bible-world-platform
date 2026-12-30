package et.bibleworld.app.ui

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import et.bibleworld.app.ui.theme.BibleWorldTheme
import org.junit.Rule
import org.junit.Test

class BibleWorldAppTest {
    @get:Rule
    val composeRule = createComposeRule()

    private fun launchApp() {
        composeRule.setContent {
            BibleWorldTheme {
                BibleWorldApp()
            }
        }
    }

    private fun continueAsAdult() {
        composeRule.onNodeWithText("English").performClick()
        composeRule.onNodeWithText("Ages 18–25 • Young adults").performClick()
        composeRule.onNodeWithText("Continue").assertIsEnabled()
        composeRule.onNodeWithText("Continue").performScrollTo().performClick()
        composeRule.waitForIdle()
    }

    @Test
    fun firstLaunchAndAge17GuardianGate() {
        launchApp()
        composeRule.onNodeWithText("የመጽሐፍ ቅዱስ ዓለም").assertIsDisplayed()
        composeRule.onNodeWithText("ጀምር").assertIsNotEnabled()

        composeRule.onNodeWithText("English").performClick()
        composeRule.onNodeWithText("Ages 16–17 • Advanced youth").performClick()
        composeRule.onNodeWithText("Parent or guardian guidance").assertIsDisplayed()
        composeRule.onNodeWithText("Continue").assertIsNotEnabled()

        composeRule.onNodeWithTag("guardian-acknowledgement").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Continue").assertIsEnabled()
        composeRule.onNodeWithText("Continue").performScrollTo().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("screen-title").assertTextEquals("Home")
    }

    @Test
    fun age18BypassesGuardianGateAndLanguageSwitchStaysSynchronized() {
        launchApp()
        continueAsAdult()
        composeRule.onNodeWithTag("screen-title").assertTextEquals("Home")
        composeRule.onNodeWithTag("app-brand-name").assertTextEquals("Bible World")
        assertBrandMarksDisplayedInHeaderAndDrawer()

        composeRule.onNodeWithText("አማ").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("app-brand-name").assertTextEquals("የመጽሐፍ ቅዱስ ዓለም")
        assertBrandMarksDisplayedInHeaderAndDrawer()
        composeRule.onNodeWithTag("screen-title").assertTextEquals("መነሻ")
        composeRule.onNodeWithTag("primary-nav-bible").assertIsDisplayed()
    }

    private fun assertBrandMarksDisplayedInHeaderAndDrawer() {
        val brandMarks = composeRule.onAllNodesWithTag("bible-world-logo")
        brandMarks.assertCountEquals(1)
        brandMarks.get(0).assertIsDisplayed()

        composeRule.onNodeWithTag("open-drawer").performClick()
        composeRule.waitForIdle()
        val drawerAndHeaderMarks = composeRule.onAllNodesWithTag("bible-world-logo")
        drawerAndHeaderMarks.assertCountEquals(2)
        drawerAndHeaderMarks.get(0).assertIsDisplayed()
        drawerAndHeaderMarks.get(1).assertIsDisplayed()

        composeRule.onNodeWithTag("drawer-home").performClick()
        composeRule.waitForIdle()
    }

    @Test
    fun profileSettingsInboxAndReservedDrawerDestinationsAreReachable() {
        launchApp()
        continueAsAdult()

        composeRule.onNodeWithTag("primary-nav-profile").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("screen-title").assertTextEquals("Profile")
        composeRule.onNodeWithTag("action-customize-navigation").performScrollTo().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("screen-title").assertTextEquals("Navigation settings")
        composeRule.onNodeWithTag("navigation-settings-title").assertIsDisplayed()

        composeRule.onNodeWithTag("open-notifications").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("screen-title").assertTextEquals("Notifications")
        composeRule.onNodeWithTag("open-messages").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("screen-title").assertTextEquals("Messages")

        composeRule.onNodeWithTag("open-drawer").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("drawer-bible_studio").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithTag("drawer-music_studio").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithTag("drawer-privacy").performScrollTo().assertIsDisplayed()
    }
}
