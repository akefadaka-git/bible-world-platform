package et.bibleworld.app.domain

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class OnboardingStateTest {
    @Test
    fun defaultsToAmharicAndRequiresAnAgeBand() {
        val state = OnboardingState()
        assertTrue(state.language == AppLanguage.AMHARIC)
        assertFalse(state.canContinue)
    }

    @Test
    fun minorAgeBandRequiresGuardianNoticeAcknowledgement() {
        val state = OnboardingState(ageBand = AgeBand.AGE_13_15)
        assertFalse(state.canContinue)

        val acknowledged = state.copy(guardianNoticeAcknowledged = true)
        assertTrue(acknowledged.canContinue)
    }

    @Test
    fun age17RequiresGuardianAcknowledgement() {
        val state = OnboardingState(ageBand = AgeBand.AGE_16_17)
        assertFalse(state.canContinue)
        assertTrue(state.copy(guardianNoticeAcknowledged = true).canContinue)
    }

    @Test
    fun age18DoesNotRequireGuardianAcknowledgement() {
        val state = OnboardingState(ageBand = AgeBand.AGE_18_25)
        assertTrue(state.canContinue)
    }

    @Test
    fun adultCanContinueWithoutGuardianAcknowledgement() {
        val state = OnboardingState(ageBand = AgeBand.AGE_26_PLUS)
        assertTrue(state.canContinue)
    }

    @Test
    fun youngAdultDoesNotUseMinorGuardianGate() {
        val state = OnboardingState(ageBand = AgeBand.AGE_19_25)
        assertTrue(state.canContinue)
    }
}
