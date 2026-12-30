package et.bibleworld.app.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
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
        composeRule.onNodeWithText("Continue").performClick()
    }

    @Test
    fun firstLaunchShowsAmharicOnboardingAndDisabledContinue() {
        launchApp()
        composeRule.onNodeWithText("የመጽሐፍ ቅዱስ ዓለም").assertIsDisplayed()
        composeRule.onNodeWithText("ጀምር").assertIsNotEnabled()
    }

    @Test
    fun age17RequiresGuardianAcknowledgementBeforeContinuing() {
        launchApp()
        composeRule.onNodeWithText("English").performClick()
        composeRule.onNodeWithText("Ages 16–17 • Advanced youth").performClick()
        composeRule.onNodeWithText("Parent or guardian guidance").assertIsDisplayed()
        composeRule.onNodeWithText("Continue").assertIsNotEnabled()

        composeRule.onNodeWithTag("guardian-acknowledgement").performClick()
        composeRule.onNodeWithText("Continue").assertIsEnabled()
        composeRule.onNodeWithText("Continue").performScrollTo().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("screen-title").assertTextEquals("Home")
    }

    @Test
    fun age18DoesNotRequireGuardianAcknowledgement() {
        launchApp()
        continueAsAdult()
        composeRule.onNodeWithTag("screen-title").assertTextEquals("Home")
    }

    @Test
    fun changingLanguageUpdatesHeaderAndNavigationTogether() {
        launchApp()
        continueAsAdult()
        composeRule.onNodeWithTag("app-brand-name").assertTextEquals("Bible World")
        composeRule.onNodeWithTag("screen-title").assertTextEquals("Home")

        composeRule.onNodeWithText("አማ").performClick()
        composeRule.onNodeWithTag("app-brand-name").assertTextEquals("የመጽሐፍ ቅዱስ ዓለም")
        composeRule.onNodeWithTag("screen-title").assertTextEquals("መነሻ")
        composeRule.onNodeWithTag("primary-nav-bible").assertIsDisplayed()
    }

    @Test
    fun profileNotificationsMessagesAndNavigationSettingsAreReachable() {
        launchApp()
        continueAsAdult()

        composeRule.onNodeWithTag("primary-nav-profile").performClick()
        composeRule.onNodeWithTag("screen-title").assertTextEquals("Profile")
        composeRule.onNodeWithTag("action-customize-navigation").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("screen-title").assertTextEquals("Navigation settings")
        composeRule.onNodeWithTag("navigation-settings-title").assertIsDisplayed()

        composeRule.onNodeWithTag("open-notifications").performClick()
        composeRule.onNodeWithTag("screen-title").assertTextEquals("Notifications")
        composeRule.onNodeWithTag("open-messages").performClick()
        composeRule.onNodeWithTag("screen-title").assertTextEquals("Messages")
    }

    @Test
    fun drawerContainsReservedFeatureDestinations() {
        launchApp()
        continueAsAdult()
        composeRule.onNodeWithTag("open-drawer").performClick()
        composeRule.onNodeWithTag("drawer-bible_studio").assertIsEnabled()
        composeRule.onNodeWithTag("drawer-music_studio").assertExists()
        composeRule.onNodeWithTag("drawer-privacy").assertExists()
    }
}
