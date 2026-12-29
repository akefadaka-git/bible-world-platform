package et.bibleworld.app.ui

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isToggleable
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import et.bibleworld.app.ui.theme.BibleWorldTheme
import org.junit.Rule
import org.junit.Test

class BibleWorldAppTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun firstLaunchShowsAmharicOnboardingAndDisabledContinue() {
        composeRule.setContent {
            BibleWorldTheme {
                BibleWorldApp()
            }
        }

        composeRule.onNodeWithText("የመጽሐፍ ቅዱስ ዓለም").assertIsDisplayed()
        composeRule.onNodeWithText("ጀምር").assertIsNotEnabled()
    }

    @Test
    fun age17RequiresGuardianAcknowledgementBeforeContinuing() {
        composeRule.setContent {
            BibleWorldTheme {
                BibleWorldApp()
            }
        }

        composeRule.onNodeWithText("English").performClick()
        composeRule.onNodeWithText("Ages 16–17 • Advanced youth").performClick()
        composeRule.onNodeWithText("Parent or guardian guidance").assertIsDisplayed()
        composeRule.onNodeWithText("Continue").assertIsNotEnabled()

        composeRule.onNode(isToggleable()).performClick()
        composeRule.onNodeWithText("Continue").assertIsEnabled()
        composeRule.onNodeWithText("Continue").performClick()
        composeRule.onNodeWithText("Learn, remember and grow").assertIsDisplayed()
    }

    @Test
    fun age18DoesNotRequireGuardianAcknowledgement() {
        composeRule.setContent {
            BibleWorldTheme {
                BibleWorldApp()
            }
        }

        composeRule.onNodeWithText("English").performClick()
        composeRule.onNodeWithText("Ages 18–25 • Young adults").performClick()
        composeRule.onAllNodes(hasText("Parent or guardian guidance")).assertCountEquals(0)
        composeRule.onNodeWithText("Continue").assertIsEnabled()
        composeRule.onNodeWithText("Continue").performClick()
        composeRule.onNodeWithText("Learn, remember and grow").assertIsDisplayed()
    }
}
