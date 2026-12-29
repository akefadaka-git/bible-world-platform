package et.bibleworld.app.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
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
}
