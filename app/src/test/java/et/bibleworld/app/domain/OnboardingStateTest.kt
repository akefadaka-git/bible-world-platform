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
    fun childAgeBandRequiresGuardianNoticeAcknowledgement() {
        val state = OnboardingState(ageBand = AgeBand.AGE_7_9)
        assertFalse(state.canContinue)

        val acknowledged = state.copy(guardianNoticeAcknowledged = true)
        assertTrue(acknowledged.canContinue)
    }

    @Test
    fun adultCanContinueWithoutGuardianAcknowledgement() {
        val state = OnboardingState(ageBand = AgeBand.AGE_26_PLUS)
        assertTrue(state.canContinue)
    }

    @Test
    fun teenAgeBandDoesNotUseChildGuardianGate() {
        val state = OnboardingState(ageBand = AgeBand.AGE_13_15)
        assertTrue(state.canContinue)
    }
}
