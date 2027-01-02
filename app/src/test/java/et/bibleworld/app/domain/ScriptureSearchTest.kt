package et.bibleworld.app.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ScriptureSearchTest {
    private val edition = "amh-historic-test-fixture"
    private val verses = listOf(
        ScriptureVerse(edition, "gen", 0, 1, 1, "ቤተሰብ፣ ትምህርት። ተጨማሪ ቃላት"),
        ScriptureVerse(edition, "gen", 0, 1, 2, "ሌላ ቃላት ቤተሰብ ትምህርት"),
        ScriptureVerse(edition, "exo", 1, 1, 1, "ቤተሰብ እና ትምህርት"),
        ScriptureVerse("other-edition", "gen", 0, 1, 1, "ቤተሰብ ትምህርት")
    )

    @Test
    fun findsAmharicWordsAcrossEthiopicPunctuation() {
        val hits = ScriptureSearchIndex(edition, verses).search("ቤተሰብ ትምህርት")
        assertEquals(3, hits.size)
        assertEquals(1, hits.first().verse.verse)
        assertTrue(hits.first().exactPhraseMatch)
    }

    @Test
    fun exactPhraseRanksAheadOfSeparatedTerms() {
        val hits = ScriptureSearchIndex(edition, verses).search("ሌላ ቃላት")
        assertEquals(1, hits.size)
        assertTrue(hits.single().exactPhraseMatch)
    }

    @Test
    fun filtersByBookAndDoesNotMixEditions() {
        val hits = ScriptureSearchIndex(edition, verses)
            .search("ቤተሰብ", bookId = "exo")
        assertEquals(1, hits.size)
        assertEquals("exo", hits.single().verse.bookId)
        assertFalse(hits.any { it.verse.editionId != edition })
    }

    @Test
    fun blankQueriesAndNonPositiveLimitsReturnNoResults() {
        val index = ScriptureSearchIndex(edition, verses)
        assertTrue(index.search("። ,  ").isEmpty())
        assertTrue(index.search("ቤተሰብ", limit = 0).isEmpty())
    }

    @Test
    fun resultLimitIsAppliedAfterStableCanonicalOrdering() {
        val hits = ScriptureSearchIndex(edition, verses).search("ቤተሰብ", limit = 2)
        assertEquals(2, hits.size)
        assertEquals(listOf("gen", "gen"), hits.map { it.verse.bookId })
        assertEquals(listOf(1, 2), hits.map { it.verse.verse })
    }
}
