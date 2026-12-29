package et.bibleworld.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import et.bibleworld.app.domain.AgeBand
import et.bibleworld.app.domain.AppLanguage
import et.bibleworld.app.domain.OnboardingState
import et.bibleworld.app.ui.theme.ArnaGold
import et.bibleworld.app.ui.theme.ArnaGreen

private enum class AppTab {
    HOME, BIBLE, PLAY, GROUPS, PROFILE
}

@Composable
fun BibleWorldApp() {
    var language by rememberSaveable { mutableStateOf(AppLanguage.AMHARIC) }
    var ageBand by rememberSaveable { mutableStateOf<AgeBand?>(null) }
    var guardianAcknowledged by rememberSaveable { mutableStateOf(false) }
    var onboardingComplete by rememberSaveable { mutableStateOf(false) }
    var selectedTab by rememberSaveable { mutableStateOf(AppTab.HOME) }

    if (!onboardingComplete) {
        OnboardingScreen(
            language = language,
            onLanguageChange = { language = it },
            ageBand = ageBand,
            onAgeBandChange = { ageBand = it; guardianAcknowledged = false },
            guardianAcknowledged = guardianAcknowledged,
            onGuardianAcknowledgedChange = { guardianAcknowledged = it },
            onContinue = { onboardingComplete = true }
        )
    } else {
        MainShell(
            language = language,
            onLanguageChange = { language = it },
            selectedTab = selectedTab,
            onTabSelected = { selectedTab = it }
        )
    }
}

@Composable
private fun OnboardingScreen(
    language: AppLanguage,
    onLanguageChange: (AppLanguage) -> Unit,
    ageBand: AgeBand?,
    onAgeBandChange: (AgeBand) -> Unit,
    guardianAcknowledged: Boolean,
    onGuardianAcknowledgedChange: (Boolean) -> Unit,
    onContinue: () -> Unit
) {
    val am = language == AppLanguage.AMHARIC
    val canContinue = OnboardingState(
        language = language,
        ageBand = ageBand,
        guardianNoticeAcknowledged = guardianAcknowledged
    ).canContinue

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 28.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BrandMark()
            Button(onClick = {
                onLanguageChange(if (am) AppLanguage.ENGLISH else AppLanguage.AMHARIC)
            }) {
                Text(if (am) "English" else "አማርኛ")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = if (am) "ወደ ቃሉ ዓለም እንኳን በደህና መጡ" else "Welcome to Bible World",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = if (am)
                "መጽሐፍ ቅዱስን በመማር፣ በጨዋታ እና በጋራ ጉዞ ያግኙ።"
            else
                "Discover the Bible through learning, games and shared journeys.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onBackground
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = if (am) "ለማን ነው?" else "Choose an age group",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold
                )
                AgeBand.entries.forEach { band ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .selectable(
                                selected = ageBand == band,
                                onClick = { onAgeBandChange(band) },
                                role = Role.RadioButton
                            )
                            .padding(vertical = 3.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = ageBand == band,
                            onClick = null
                        )
                        Text(
                            text = band.label(am),
                            modifier = Modifier.padding(start = 8.dp),
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }
        }

        if (ageBand?.requiresGuardian == true) {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.14f)
                ),
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = if (am) "የወላጅ/አሳዳጊ መመሪያ" else "Parent or guardian guidance",
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (am)
                            "ለልጆች የሚሆን መለያ ከመፍጠር በፊት የወላጅ/አሳዳጊ ቁጥጥር ያስፈልጋል። ይህ የመጀመሪያ ማሳያ ብቻ ነው፤ ፈቃድ አይሰበስብም።"
                        else
                            "A parent or guardian must supervise any child account setup. This is only an onboarding preview and does not collect consent.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(
                            checked = guardianAcknowledged,
                            onCheckedChange = onGuardianAcknowledgedChange
                        )
                        Text(
                            text = if (am) "መመሪያውን ተረድቻለሁ" else "I understand this guidance"
                        )
                    }
                }
            }
        }

        Button(
            onClick = onContinue,
            enabled = canContinue,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (am) "ጀምር" else "Continue")
        }

        Text(
            text = if (am)
                "በዚህ ደረጃ የግል መረጃ ወይም የመለያ ዝርዝር አይሰበሰብም።"
            else
                "No personal details or account credentials are collected in this foundation build.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.72f)
        )
    }
}

@Composable
private fun MainShell(
    language: AppLanguage,
    onLanguageChange: (AppLanguage) -> Unit,
    selectedTab: AppTab,
    onTabSelected: (AppTab) -> Unit
) {
    val am = language == AppLanguage.AMHARIC
    Scaffold(
        bottomBar = {
            NavigationBar {
                AppTab.entries.forEach { tab ->
                    NavigationBarItem(
                        selected = selectedTab == tab,
                        onClick = { onTabSelected(tab) },
                        icon = { Text(tab.icon) },
                        label = { Text(tab.label(am)) }
                    )
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                BrandMark(compact = true)
                Button(onClick = {
                    onLanguageChange(if (am) AppLanguage.ENGLISH else AppLanguage.AMHARIC)
                }) {
                    Text(if (am) "English" else "አማርኛ")
                }
            }
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = selectedTab.title(am),
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                when (selectedTab) {
                    AppTab.HOME -> HomeContent(am)
                    AppTab.BIBLE -> PlaceholderContent(
                        if (am) "መጽሐፍ ቅዱስ" else "Bible",
                        if (am) "66ቱን መጻሕፍት በቀላሉ ለማሰስ የሚያግዝ አንባቢ በሚቀጥለው ደረጃ ይገነባል።" else "A reader for all 66 books will be built in the next stage."
                    )
                    AppTab.PLAY -> PlaceholderContent(
                        if (am) "ጨዋታዎች" else "Games",
                        if (am) "የጥያቄ፣ የማዛመድ እና የታሪክ ጨዋታዎች መሠረት።" else "The foundation for quizzes, matching and story games."
                    )
                    AppTab.GROUPS -> PlaceholderContent(
                        if (am) "ቡድኖች" else "Groups",
                        if (am) "ቤተሰብ፣ ጓደኞች፣ ቤተ ክርስቲያን እና ክፍል ቡድኖች።" else "Family, friends, church and classroom groups."
                    )
                    AppTab.PROFILE -> PlaceholderContent(
                        if (am) "መገለጫ" else "Profile",
                        if (am) "የቋንቋ እና የተደራሽነት ቅንብሮች በቀጣይ ይጨመራሉ።" else "Language and accessibility settings will be expanded next."
                    )
                }
            }
        }
    }
}

@Composable
private fun BrandMark(compact: Boolean = false) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        androidx.compose.foundation.layout.Box(
            modifier = Modifier
                .size(if (compact) 38.dp else 48.dp)
                .background(ArnaGreen, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text("ዓ", color = androidx.compose.ui.graphics.Color.White, fontWeight = FontWeight.Bold)
        }
        Column(modifier = Modifier.padding(start = 10.dp)) {
            Text(
                text = "የመጽሐፍ ቅዱስ ዓለም",
                fontWeight = FontWeight.Bold,
                fontSize = if (compact) 15.sp else 17.sp
            )
            if (!compact) {
                Text("Bible World", style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}

@Composable
private fun HomeContent(am: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary)
    ) {
        Column(
            modifier = Modifier.padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = if (am) "በየቀኑ ተማር፣ አስታውስ፣ አድግ" else "Learn, remember and grow",
                color = MaterialTheme.colorScheme.onPrimary,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = if (am) "በቃሉ ውስጥ አዲስ ጉዞ ዛሬ ይጀምር።" else "Begin a new journey through the Bible today.",
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
    Text(
        text = if (am) "ፈጣን መዳረሻ" else "Quick access",
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.SemiBold
    )
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        QuickCard("📖", if (am) "አንብብ" else "Read", Modifier.weight(1f))
        QuickCard("🎯", if (am) "ተጫወት" else "Play", Modifier.weight(1f))
    }
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        QuickCard("👨‍👩‍👧", if (am) "ቤተሰብ" else "Family", Modifier.weight(1f))
        QuickCard("🏆", if (am) "ውጤቶች" else "Progress", Modifier.weight(1f))
    }
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.16f)
        )
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Text(
                text = if (am) "የመማር ጉዞህ" else "Your learning journey",
                fontWeight = FontWeight.Bold
            )
            Text(
                text = if (am) "የጨዋታ እና የንባብ እድገትህ እዚህ ይታያል።" else "Your reading and game progress will appear here."
            )
        }
    }
}

@Composable
private fun QuickCard(icon: String, label: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(icon, fontSize = 25.sp)
            Text(label, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun PlaceholderContent(title: String, description: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(title, fontWeight = FontWeight.Bold, color = ArnaGreen)
            Spacer(modifier = Modifier.height(8.dp))
            Text(description)
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "M1 • Foundation",
                color = ArnaGold,
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}

private val AppTab.icon: String
    get() = when (this) {
        AppTab.HOME -> "⌂"
        AppTab.BIBLE -> "▤"
        AppTab.PLAY -> "▶"
        AppTab.GROUPS -> "◎"
        AppTab.PROFILE -> "●"
    }

private fun AppTab.label(am: Boolean): String = when (this) {
    AppTab.HOME -> if (am) "መነሻ" else "Home"
    AppTab.BIBLE -> if (am) "መጽሐፍ" else "Bible"
    AppTab.PLAY -> if (am) "ጨዋታ" else "Play"
    AppTab.GROUPS -> if (am) "ቡድኖች" else "Groups"
    AppTab.PROFILE -> if (am) "መገለጫ" else "Profile"
}

private fun AppTab.title(am: Boolean): String = when (this) {
    AppTab.HOME -> if (am) "መነሻ" else "Home"
    AppTab.BIBLE -> if (am) "መጽሐፍ ቅዱስ" else "The Bible"
    AppTab.PLAY -> if (am) "የቃሉ ጨዋታዎች" else "Bible games"
    AppTab.GROUPS -> if (am) "በጋራ መማር" else "Learn together"
    AppTab.PROFILE -> if (am) "የእኔ መገለጫ" else "My profile"
}

private fun AgeBand.label(am: Boolean): String = when (this) {
    AgeBand.AGE_4_6 -> if (am) "4–6 ዓመት • ትንንሽ አሳሾች" else "Ages 4–6 • Little explorers"
    AgeBand.AGE_7_9 -> if (am) "7–9 ዓመት • ወጣት ተማሪዎች" else "Ages 7–9 • Young learners"
    AgeBand.AGE_10_12 -> if (am) "10–12 ዓመት • የመጽሐፍ ቅዱስ አሳሾች" else "Ages 10–12 • Bible adventurers"
    AgeBand.AGE_13_15 -> if (am) "13–15 ዓመት • ታዳጊ ተመራማሪዎች" else "Ages 13–15 • Teen scholars"
    AgeBand.AGE_16_17 -> if (am) "16–17 ዓመት • የላቁ ወጣቶች" else "Ages 16–17 • Advanced youth"
    AgeBand.AGE_18_25 -> if (am) "18–25 ዓመት • ወጣት አዋቂዎች" else "Ages 18–25 • Young adults"
    AgeBand.AGE_26_PLUS -> if (am) "26+ ዓመት • አዋቂዎች" else "Ages 26+ • Adults"
}
