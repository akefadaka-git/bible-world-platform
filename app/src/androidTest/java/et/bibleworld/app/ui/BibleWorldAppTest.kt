package et.bibleworld.app.ui

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isToggleable
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodes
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

        composeRule.onAllNodes(isToggleable()).onFirst().performClick()
        composeRule.onNodeWithText("Continue").assertIsEnabled()
        composeRule.onNodeWithText("Continue").performClick()
        composeRule.onNodeWithText("Learn, remember and grow").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("Bible World").assertIsDisplayed()
        composeRule.onNodeWithText("Home").assertIsDisplayed()
    }

    @Test
    fun age18DoesNotRequireGuardianAcknowledgement() {
        launchApp()
        continueAsAdult()
        composeRule.onAllNodes(hasText("Parent or guardian guidance")).assertCountEquals(0)
        composeRule.onNodeWithText("Learn, remember and grow").performScrollTo().assertIsDisplayed()
    }

    @Test
    fun changingLanguageUpdatesHeaderAndNavigationTogether() {
        launchApp()
        continueAsAdult()
        composeRule.onNodeWithText("Bible World").assertIsDisplayed()
        composeRule.onNodeWithText("Home").assertIsDisplayed()

        composeRule.onNodeWithText("አማ").performClick()
        composeRule.onNodeWithText("የመጽሐፍ ቅዱስ ዓለም").assertIsDisplayed()
        composeRule.onNodeWithText("መነሻ").assertIsDisplayed()
        composeRule.onNodeWithText("መጽሐፍ").assertIsDisplayed()
    }

    @Test
    fun profileNotificationsMessagesAndNavigationSettingsAreReachable() {
        launchApp()
        continueAsAdult()

        composeRule.onNodeWithText("Profile").performClick()
        composeRule.onNodeWithText("Your Bible World space").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("Customize navigation").performScrollTo().performClick()
        composeRule.onNodeWithText("Choose navigation style").assertIsDisplayed()
        composeRule.onNodeWithText("Mobile drawer").assertIsDisplayed()

        composeRule.onNodeWithText("♢").performClick()
        composeRule.onNodeWithText("Notification centre").assertIsDisplayed()
        composeRule.onNodeWithText("✉").performClick()
        composeRule.onNodeWithText("Message centre").assertIsDisplayed()
    }

    @Test
    fun drawerContainsReservedFeatureDestinations() {
        launchApp()
        continueAsAdult()
        composeRule.onNodeWithText("☰").performClick()
        composeRule.onNodeWithText("Bible Studio").assertIsDisplayed()
        composeRule.onNodeWithText("Music Studio").assertIsDisplayed()
        composeRule.onNodeWithText("Privacy & safety").assertIsDisplayed()
    }
}
