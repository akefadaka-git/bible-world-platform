package et.bibleworld.app.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.unit.Density
import et.bibleworld.app.domain.ScriptureSearchIndex
import et.bibleworld.app.domain.ScriptureVerse
import et.bibleworld.app.ui.theme.BibleWorldTheme
import org.junit.Assert.assertTrue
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

        composeRule.onNodeWithTag("guardian-acknowledgement").performScrollTo().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("guardian-acknowledgement").assertIsOn()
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
        composeRule.onNodeWithText("በየቀኑ ተማር፣ አስታውስ፣ እደግ").assertIsDisplayed()
        composeRule.onNodeWithTag("primary-nav-bible").assertIsDisplayed()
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
        composeRule.onNodeWithText("Explore").assertIsDisplayed()
        composeRule.onNodeWithText("Bible & Study").assertIsDisplayed()
        composeRule.onAllNodesWithTag("drawer-bible").assertCountEquals(0)
        composeRule.onNodeWithTag("drawer-section-scripture").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("drawer-bible").assertIsDisplayed()
        composeRule.onNodeWithTag("drawer-section-scripture").performClick()
        composeRule.waitForIdle()
        composeRule.onAllNodesWithTag("drawer-bible").assertCountEquals(0)
        composeRule.onNodeWithTag("drawer-section-community").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("drawer-groups").assertIsDisplayed()
        composeRule.onNodeWithTag("drawer-family").assertIsDisplayed()
        composeRule.onNodeWithTag("drawer-section-account").performScrollTo().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("drawer-privacy").performScrollTo().assertIsDisplayed()
        composeRule.onAllNodesWithTag("drawer-bible_studio").assertCountEquals(0)
        composeRule.onAllNodesWithTag("drawer-music_studio").assertCountEquals(0)
        composeRule.onAllNodesWithTag("drawer-notifications").assertCountEquals(0)
        composeRule.onAllNodesWithTag("drawer-messages").assertCountEquals(0)
        composeRule.onAllNodesWithTag("drawer-navigation_settings").assertCountEquals(0)
        composeRule.onNodeWithTag("drawer-privacy").performScrollTo().assertIsDisplayed()
    }

    @Test
    fun systemFontScaleIncreasesRenderedTextSize() {
        val fontScale = mutableFloatStateOf(1.0f)
        composeRule.setContent {
            val currentDensity = LocalDensity.current
            CompositionLocalProvider(
                LocalDensity provides Density(currentDensity.density, fontScale.floatValue)
            ) {
                BibleWorldTheme {
                    Text(
                        text = "Bible World readable text",
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.testTag("font-scale-probe")
                    )
                }
            }
        }

        composeRule.waitForIdle()
        val standardHeight = composeRule.onNodeWithTag("font-scale-probe")
            .fetchSemanticsNode().size.height

        composeRule.runOnIdle { fontScale.floatValue = 1.5f }
        composeRule.waitForIdle()
        val enlargedHeight = composeRule.onNodeWithTag("font-scale-probe")
            .fetchSemanticsNode().size.height

        assertTrue(
            "Text should grow when Android font scale increases from 1.0 to 1.5; " +
                "standard=$standardHeight px, enlarged=$enlargedHeight px",
            enlargedHeight > standardHeight
        )
    }

    private fun assertBrandMarksDisplayedInHeaderAndDrawer() {
        val brandMarks = composeRule.onAllNodesWithTag("bible-world-logo")
        brandMarks.get(0).assertIsDisplayed()

        composeRule.onNodeWithTag("open-drawer").performClick()
        composeRule.waitForIdle()
        val drawerAndHeaderMarks = composeRule.onAllNodesWithTag("bible-world-logo")
        drawerAndHeaderMarks.get(0).assertIsDisplayed()
        drawerAndHeaderMarks.get(1).assertIsDisplayed()

        composeRule.onNodeWithTag("drawer-home").performClick()
        composeRule.waitForIdle()
    }
    
    @Test
    fun verseSearchDisplaysResultsFromAnInjectedEditionIndex() {
        val testOnlyIndex = ScriptureSearchIndex(
            editionId = "synthetic-ui-test",
            verses = listOf(
                ScriptureVerse(
                    editionId = "synthetic-ui-test",
                    bookId = "gen",
                    bookOrder = 0,
                    chapter = 1,
                    verse = 1,
                    text = "የፈተና ሰው ቃል"
                )
            )
        )
        composeRule.setContent {
            BibleWorldTheme {
                BibleReaderScreen(
                    am = false,
                    scriptureIndex = testOnlyIndex,
                    scriptureEditionLabel = "Synthetic UI test fixture only"
                )
            }
        }
        composeRule.onNodeWithTag("reader-verse-search").assertIsEnabled().performTextInput("ፈተና")
        composeRule.onNodeWithTag("reader-verse-search-action").assertIsEnabled().performClick()
        composeRule.onNodeWithText("Genesis 1:1").assertIsDisplayed()
        composeRule.onNodeWithText("የፈተና ሰው ቃል").assertIsDisplayed()
    }

    @Test
    fun verseSearchShowsExplicitUnavailableStateWithoutApprovedEdition() {
        composeRule.setContent {
            BibleWorldTheme {
                BibleReaderScreen(am = false)
            }
        }
        composeRule.onNodeWithTag("reader-verse-search-unavailable").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithTag("reader-verse-search").assertIsNotEnabled()
        composeRule.onNodeWithTag("reader-verse-search-action").assertIsNotEnabled()
        composeRule.onNodeWithTag("reader-verse-search-status").assertIsDisplayed()
        composeRule.onNodeWithText("Selected edition: No approved Amharic edition installed").assertIsDisplayed()
    }

    @Test
    fun bibleReaderSearchBookmarksFavoritesAndNotesWork() {
        val context = androidx.test.platform.app.InstrumentationRegistry.getInstrumentation().targetContext
        context.getSharedPreferences("bible_world_reader", 0).edit().clear().commit()
        composeRule.setContent {
            BibleWorldTheme {
                BibleReaderScreen(am = false)
            }
        }
        composeRule.onNodeWithText("66-book catalogue").assertIsDisplayed()
        composeRule.onNodeWithTag("reader-book-title").assertTextEquals("Genesis")

        composeRule.onNodeWithTag("reader-search").performTextInput("John")
        composeRule.onNodeWithTag("reader-book-result-jhn").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("reader-book-title").assertTextEquals("John")

        composeRule.onNodeWithTag("reader-bookmark").performClick()
        composeRule.onNodeWithTag("reader-tab-bookmarks").performClick()
        composeRule.onNodeWithText("John 1").assertIsDisplayed()

        composeRule.onNodeWithTag("reader-tab-read").performClick()
        composeRule.onNodeWithTag("reader-favorite").performClick()
        composeRule.onNodeWithTag("reader-tab-favorites").performClick()
        composeRule.onNodeWithText("John 1").assertIsDisplayed()

        composeRule.onNodeWithTag("reader-tab-read").performClick()
        composeRule.onNodeWithTag("reader-note").performScrollTo().performTextInput("Study note for John")
        composeRule.onNodeWithTag("reader-save-note").performScrollTo().performClick()
        composeRule.onNodeWithTag("reader-tab-notes").performScrollTo().performClick()
        composeRule.onNodeWithText("Study note for John").assertIsDisplayed()
        composeRule.onNodeWithTag("reader-saved-reference-John-1").performScrollTo().assertIsDisplayed()
    }

}
