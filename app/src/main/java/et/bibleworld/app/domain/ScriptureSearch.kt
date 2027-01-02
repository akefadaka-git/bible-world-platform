package et.bibleworld.app.domain

import java.text.Normalizer
import java.util.Locale

/** A verse from one explicitly identified Scripture edition. */
data class ScriptureVerse(
    val editionId: String,
    val bookId: String,
    val bookOrder: Int,
    val chapter: Int,
    val verse: Int,
    val text: String
)

data class ScriptureSearchHit(
    val verse: ScriptureVerse,
    val exactPhraseMatch: Boolean
)

/**
 * Conservative Amharic/Latin normalization. NFC combines canonically
 * equivalent Unicode sequences; punctuation becomes a word boundary.
 * No transliteration, stemming, or letter substitution is performed.
 */
object ScriptureTextNormalizer {
    private val punctuation = Regex("[\\p{P}\\p{S}]")
    private val whitespace = Regex("\\s+")

    fun normalize(value: String): String =
        whitespace.replace(
            punctuation.replace(
                Normalizer.normalize(value, Normalizer.Form.NFC)
                    .lowercase(Locale.ROOT),
                " "
            ),
            " "
        ).trim()
}

/** A deterministic, edition-scoped full-text verse search index. */
class ScriptureSearchIndex(
    private val editionId: String,
    verses: List<ScriptureVerse>
) {
    private val verses = verses
        .filter { it.editionId == editionId && it.text.isNotBlank() }
        .sortedWith(compareBy<ScriptureVerse> { it.bookOrder }
            .thenBy { it.chapter }
            .thenBy { it.verse })

    fun search(
        query: String,
        bookId: String? = null,
        limit: Int = 50
    ): List<ScriptureSearchHit> {
        if (limit <= 0) return emptyList()

        val normalizedQuery = ScriptureTextNormalizer.normalize(query)
        if (normalizedQuery.isBlank()) return emptyList()

        val terms = normalizedQuery.split(' ').filter(String::isNotBlank)
        if (terms.isEmpty()) return emptyList()

        return verses.asSequence()
            .filter { bookId == null || it.bookId == bookId }
            .mapNotNull { verse ->
                val normalizedText = ScriptureTextNormalizer.normalize(verse.text)
                val words = normalizedText.split(' ').toSet()
                if (!terms.all { it in words }) {
                    null
                } else {
                    ScriptureSearchHit(verse, normalizedText.contains(normalizedQuery))
                }
            }
            .sortedWith(
                compareByDescending<ScriptureSearchHit> { it.exactPhraseMatch }
                    .thenBy { it.verse.bookOrder }
                    .thenBy { it.verse.chapter }
                    .thenBy { it.verse.verse }
            )
            .take(limit)
            .toList()
    }

    fun verseCount(): Int = verses.size
}
