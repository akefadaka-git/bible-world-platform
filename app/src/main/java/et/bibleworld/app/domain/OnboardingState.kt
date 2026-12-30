package et.bibleworld.app.domain

enum class AppLanguage {
    AMHARIC,
    ENGLISH
}

enum class AgeBand(val requiresGuardian: Boolean) {
    AGE_4_6(true),
    AGE_7_9(true),
    AGE_10_12(true),
    AGE_13_15(true),
    AGE_16_17(true),
    AGE_18_25(false),
    AGE_26_PLUS(false)
}

data class OnboardingState(
    val language: AppLanguage = AppLanguage.AMHARIC,
    val ageBand: AgeBand? = null,
    val guardianNoticeAcknowledged: Boolean = false
) {
    val canContinue: Boolean
        get() = ageBand != null &&
            (!ageBand.requiresGuardian || guardianNoticeAcknowledged)
}
