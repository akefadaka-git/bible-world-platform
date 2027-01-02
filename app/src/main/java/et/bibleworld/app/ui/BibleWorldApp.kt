package et.bibleworld.app.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Divider
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import et.bibleworld.app.R
import et.bibleworld.app.domain.AgeBand
import et.bibleworld.app.domain.AppLanguage
import et.bibleworld.app.domain.OnboardingState
import et.bibleworld.app.ui.theme.WorldGold
import et.bibleworld.app.ui.theme.WorldTeal
import kotlinx.coroutines.launch

private enum class NavigationMode { BOTTOM_BAR, DRAWER, SIDEBAR }

private enum class DrawerSection {
    EXPLORE, SCRIPTURE, PLAY_LEARN, COMMUNITY, ACCOUNT;

    fun label(am: Boolean): String = when (this) {
        EXPLORE -> if (am) "አስስ" else "Explore"
        SCRIPTURE -> if (am) "መጽሐፍ ቅዱስና ጥናት" else "Bible & Study"
        PLAY_LEARN -> if (am) "ጨዋታና እድገት" else "Play & Progress"
        COMMUNITY -> if (am) "ማኅበረሰብ" else "Community"
        ACCOUNT -> if (am) "መለያና ድጋፍ" else "Account & Support"
    }
}

private fun AppDestination.drawerSection(): DrawerSection = when (this) {
    AppDestination.HOME, AppDestination.SEARCH, AppDestination.DISCOVER -> DrawerSection.EXPLORE
    AppDestination.BIBLE, AppDestination.BOOKMARKS, AppDestination.READING_PLANS,
    AppDestination.AUDIO_BIBLE, AppDestination.DAILY_VERSE, AppDestination.PRAYER,
    AppDestination.DOWNLOADS -> DrawerSection.SCRIPTURE
    AppDestination.PLAY, AppDestination.GAME_STUDIO, AppDestination.PROGRESS,
    AppDestination.ACHIEVEMENTS, AppDestination.LEADERBOARD -> DrawerSection.PLAY_LEARN
    AppDestination.GROUPS, AppDestination.FAMILY, AppDestination.FRIENDS,
    AppDestination.CHURCH, AppDestination.CLASSROOM, AppDestination.EVENTS -> DrawerSection.COMMUNITY
    AppDestination.PROFILE, AppDestination.SETTINGS, AppDestination.PRIVACY,
    AppDestination.HELP, AppDestination.ABOUT -> DrawerSection.ACCOUNT
    AppDestination.NOTIFICATIONS, AppDestination.MESSAGES,
    AppDestination.NAVIGATION_SETTINGS -> DrawerSection.ACCOUNT
}

private enum class AppDestination(
    val icon: String,
    val available: Boolean = false
) {
    HOME("⌂", true),
    BIBLE("▤"),
    PLAY("▶"),
    GROUPS("◎"),
    PROFILE("●", true),
    NOTIFICATIONS("♢", true),
    MESSAGES("✉", true),
    SEARCH("⌕"),
    BOOKMARKS("☆"),
    READING_PLANS("▣"),
    AUDIO_BIBLE("♫"),
    DAILY_VERSE("✦"),
    PRAYER("☼"),
    PROGRESS("▥"),
    ACHIEVEMENTS("♜"),
    LEADERBOARD("♛"),
    FAMILY("⌂"),
    FRIENDS("♧"),
    CHURCH("⌘"),
    CLASSROOM("▦"),
    DISCOVER("◇"),
    DOWNLOADS("⇩"),
    GAME_STUDIO("⚑"),
    EVENTS("◷"),
    SETTINGS("⚙", true),
    NAVIGATION_SETTINGS("☷", true),
    PRIVACY("⬡"),
    HELP("?", true),
    ABOUT("ⓘ", true)
}

private fun AppDestination.label(am: Boolean): String = when (this) {
    AppDestination.HOME -> if (am) "መነሻ" else "Home"
    AppDestination.BIBLE -> if (am) "መጽሐፍ ቅዱስ" else "Bible"
    AppDestination.PLAY -> if (am) "ጨዋታዎች" else "Games"
    AppDestination.GROUPS -> if (am) "ቡድኖች" else "Groups"
    AppDestination.PROFILE -> if (am) "መገለጫ" else "Profile"
    AppDestination.NOTIFICATIONS -> if (am) "ማሳወቂያዎች" else "Notifications"
    AppDestination.MESSAGES -> if (am) "መልዕክቶች" else "Messages"
    AppDestination.SEARCH -> if (am) "ፈልግ" else "Search"
    AppDestination.BOOKMARKS -> if (am) "የተቀመጡ" else "Bookmarks"
    AppDestination.READING_PLANS -> if (am) "የንባብ ዕቅዶች" else "Reading plans"
    AppDestination.AUDIO_BIBLE -> if (am) "የድምፅ መጽሐፍ ቅዱስ" else "Audio Bible"
    AppDestination.DAILY_VERSE -> if (am) "የዕለቱ ቃል" else "Daily verse"
    AppDestination.PRAYER -> if (am) "ጸሎት" else "Prayer"
    AppDestination.PROGRESS -> if (am) "እድገት" else "Progress"
    AppDestination.ACHIEVEMENTS -> if (am) "ስኬቶች" else "Achievements"
    AppDestination.LEADERBOARD -> if (am) "ደረጃ ሰንጠረዥ" else "Leaderboard"
    AppDestination.FAMILY -> if (am) "ቤተሰብ" else "Family"
    AppDestination.FRIENDS -> if (am) "ጓደኞች" else "Friends"
    AppDestination.CHURCH -> if (am) "ቤተ ክርስቲያን" else "Church"
    AppDestination.CLASSROOM -> if (am) "ክፍል" else "Classroom"
    AppDestination.DISCOVER -> if (am) "አስስ" else "Discover"
    AppDestination.DOWNLOADS -> if (am) "የወረዱ" else "Downloads"
    AppDestination.GAME_STUDIO -> if (am) "ጨዋታ ስቱዲዮ" else "Game Studio"
    AppDestination.EVENTS -> if (am) "ዝግጅቶች" else "Events"
    AppDestination.SETTINGS -> if (am) "ቅንብሮች" else "Settings"
    AppDestination.NAVIGATION_SETTINGS -> if (am) "የአሰሳ ቅንብሮች" else "Navigation settings"
    AppDestination.PRIVACY -> if (am) "ግላዊነትና ደህንነት" else "Privacy & safety"
    AppDestination.HELP -> if (am) "እገዛ" else "Help"
    AppDestination.ABOUT -> if (am) "ስለ መተግበሪያው" else "About"
}

private fun AppDestination.description(am: Boolean): String =
    if (am) "ይህ ገጽ በቀጣይ የሚገነባ ነው። የዚህ ባህሪ አገልግሎት ሲጠናቀቅ እዚህ ይነቃል።"
    else "This destination is reserved in the app structure. Its feature will be enabled when its implementation and safety checks are complete."

@Composable
fun BibleWorldApp() {
    var language by rememberSaveable { mutableStateOf(AppLanguage.AMHARIC) }
    var ageBand by rememberSaveable { mutableStateOf<AgeBand?>(null) }
    var guardianAcknowledged by rememberSaveable { mutableStateOf(false) }
    var onboardingComplete by rememberSaveable { mutableStateOf(false) }
    var selectedDestination by rememberSaveable { mutableStateOf(AppDestination.HOME.name) }
    var navigationMode by rememberSaveable { mutableStateOf(NavigationMode.BOTTOM_BAR.name) }
    var destinationOrder by rememberSaveable { mutableStateOf(AppDestination.entries.map { it.name }) }
    var visibleDestinations by rememberSaveable { mutableStateOf(AppDestination.entries.map { it.name }) }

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
            selectedDestination = AppDestination.valueOf(selectedDestination),
            onDestinationSelected = { selectedDestination = it.name },
            navigationMode = NavigationMode.valueOf(navigationMode),
            onNavigationModeChange = { navigationMode = it.name },
            destinationOrder = destinationOrder,
            onDestinationOrderChange = { destinationOrder = it },
            visibleDestinations = visibleDestinations,
            onVisibleDestinationsChange = { visibleDestinations = it }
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
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState()).padding(horizontal = 24.dp, vertical = 28.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            BrandMark(am = am)
            Button(onClick = { onLanguageChange(if (am) AppLanguage.ENGLISH else AppLanguage.AMHARIC) }) {
                Text(if (am) "English" else "አማርኛ")
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(if (am) "ወደ ቃሉ ዓለም እንኳን በደህና መጡ" else "Welcome to Bible World",
            style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
        Text(if (am) "መጽሐፍ ቅዱስን በመማር፣ በጨዋታ እና በጋራ ጉዞ ያግኙ።" else "Discover the Bible through learning, games and shared journeys.",
            style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onBackground)
        Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(if (am) "ለማን ነው?" else "Choose an age group", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                AgeBand.entries.forEach { band ->
                    Row(
                        Modifier.fillMaxWidth().selectable(selected = ageBand == band, onClick = { onAgeBandChange(band) }, role = Role.RadioButton).padding(vertical = 3.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(selected = ageBand == band, onClick = null)
                        Text(band.label(am), Modifier.padding(start = 8.dp), style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        }
        if (ageBand?.requiresGuardian == true) {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.14f)), shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(16.dp)) {
                    Text(if (am) "የወላጅ/አሳዳጊ መመሪያ" else "Parent or guardian guidance", fontWeight = FontWeight.Bold)
                    Text(if (am) "ለልጆች የሚሆን መለያ ከመፍጠር በፊት የወላጅ/አሳዳጊ ቁጥጥር ያስፈልጋል። ይህ የመጀመሪያ ማሳያ ብቻ ነው፤ ፈቃድ አይሰበስብም።"
                        else "A parent or guardian must supervise any child account setup. This is only an onboarding preview and does not collect consent.",
                        style = MaterialTheme.typography.bodyMedium)
                    Row(
                        modifier = Modifier.fillMaxWidth()
                            .toggleable(
                                value = guardianAcknowledged,
                                role = Role.Checkbox,
                                onValueChange = onGuardianAcknowledgedChange
                            )
                            .testTag("guardian-acknowledgement"),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(checked = guardianAcknowledged, onCheckedChange = null)
                        Text(if (am) "መመሪያውን ተረድቻለሁ" else "I understand this guidance")
                    }
                }
            }
        }
        Button(onClick = onContinue, enabled = canContinue, modifier = Modifier.fillMaxWidth()) {
            Text(if (am) "ጀምር" else "Continue")
        }
        Text(if (am) "በዚህ ደረጃ የግል መረጃ ወይም የመለያ ዝርዝር አይሰበሰብም။"
        else "No personal details or account credentials are collected in this foundation build.",
            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.72f))
    }
}

@Composable
private fun MainShell(
    language: AppLanguage,
    onLanguageChange: (AppLanguage) -> Unit,
    selectedDestination: AppDestination,
    onDestinationSelected: (AppDestination) -> Unit,
    navigationMode: NavigationMode,
    onNavigationModeChange: (NavigationMode) -> Unit,
    destinationOrder: List<String>,
    onDestinationOrderChange: (List<String>) -> Unit,
    visibleDestinations: List<String>,
    onVisibleDestinationsChange: (List<String>) -> Unit
) {
    val am = language == AppLanguage.AMHARIC
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var expandedDrawerSections by rememberSaveable {
        mutableStateOf(setOf(DrawerSection.EXPLORE.name))
    }
    val ordered = destinationOrder.mapNotNull { name -> AppDestination.entries.firstOrNull { it.name == name } }
    val visible = ordered.filter { it.name in visibleDestinations }
    // Notifications and messages already have dedicated top-bar entry points;
    // navigation settings is reachable from Profile and Settings. Keep those
    // controls out of the general drawer to avoid duplicate destinations.
    val drawerDestinations = ordered.filterNot {
        it in setOf(AppDestination.NOTIFICATIONS, AppDestination.MESSAGES, AppDestination.NAVIGATION_SETTINGS)
    }
    val bottomDestinations = visible.take(5)
    val contentScrollState = rememberScrollState()
    LaunchedEffect(selectedDestination) { contentScrollState.scrollTo(0) }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    BrandMark(am = am)
                    Text(if (am) "ሁሉም መዳረሻዎች" else "All destinations", style = MaterialTheme.typography.titleMedium)
                }
                Divider()
                Column(Modifier.verticalScroll(rememberScrollState()).padding(horizontal = 10.dp)) {
                    DrawerSection.entries.forEach { section ->
                        val sectionDestinations = drawerDestinations.filter { it.drawerSection() == section }
                        if (sectionDestinations.isNotEmpty()) {
                            val expanded = section.name in expandedDrawerSections
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        expandedDrawerSections = if (expanded) {
                                            expandedDrawerSections - section.name
                                        } else {
                                            expandedDrawerSections + section.name
                                        }
                                    }
                                    .testTag("drawer-section-${section.name.lowercase()}")
                                    .padding(horizontal = 12.dp, vertical = 14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    section.label(am),
                                    modifier = Modifier.weight(1f),
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    if (expanded) "⌃" else "⌄",
                                    modifier = Modifier.testTag("drawer-section-chevron-${section.name.lowercase()}")
                                )
                            }
                            if (expanded) {
                                sectionDestinations.forEach { destination ->
                                    NavigationDrawerItem(
                                        label = { Text(destination.label(am)) },
                                        selected = selectedDestination == destination,
                                        onClick = {
                                            onDestinationSelected(destination)
                                            scope.launch { drawerState.close() }
                                        },
                                        icon = { Text(destination.icon) },
                                        modifier = Modifier.padding(start = 8.dp, top = 1.dp, bottom = 1.dp)
                                            .testTag("drawer-${destination.name.lowercase()}")
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    ) {
        Scaffold(
            topBar = {
                Column {
                    Row(
                        Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(onClick = { scope.launch { drawerState.open() } }, modifier = Modifier.testTag("open-drawer")) { Text("☰") }
                            BrandMark(compact = true, am = am)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Button(onClick = { onDestinationSelected(AppDestination.NOTIFICATIONS) }, modifier = Modifier.testTag("open-notifications")) { Text("♢") }
                            Button(onClick = { onDestinationSelected(AppDestination.MESSAGES) }, modifier = Modifier.testTag("open-messages")) { Text("✉") }
                            Button(onClick = { onLanguageChange(if (am) AppLanguage.ENGLISH else AppLanguage.AMHARIC) }) {
                                Text(if (am) "EN" else "አማ")
                            }
                        }
                    }
                    Text(selectedDestination.label(am), Modifier.padding(horizontal = 20.dp, vertical = 4.dp).testTag("screen-title"),
                        style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                }
            },
            bottomBar = {
                if (navigationMode == NavigationMode.BOTTOM_BAR) {
                    NavigationBar {
                        bottomDestinations.forEach { destination ->
                            NavigationBarItem(
                                selected = selectedDestination == destination,
                                onClick = { onDestinationSelected(destination) },
                                icon = { Text(destination.icon) },
                                label = { Text(destination.label(am), maxLines = 1) },
                                modifier = Modifier.testTag("primary-nav-${destination.name.lowercase()}")
                            )
                        }
                    }
                }
            }
        ) { padding ->
            Row(Modifier.fillMaxSize().padding(padding)) {
                if (navigationMode == NavigationMode.SIDEBAR) {
                    NavigationRail {
                        visible.filterNot { it in setOf(AppDestination.NOTIFICATIONS, AppDestination.MESSAGES, AppDestination.NAVIGATION_SETTINGS) }.take(7).forEach { destination ->
                            NavigationRailItem(
                                selected = selectedDestination == destination,
                                onClick = { onDestinationSelected(destination) },
                                icon = { Text(destination.icon) },
                                label = { Text(destination.label(am), maxLines = 1) }
                            )
                        }
                    }
                }
                Column(
                    Modifier.weight(1f).fillMaxSize().verticalScroll(contentScrollState).padding(horizontal = 18.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    when (selectedDestination) {
                        AppDestination.HOME -> HomeContent(am, onDestinationSelected)
                        AppDestination.BIBLE -> BibleReaderScreen(am, "READ")
                        AppDestination.BOOKMARKS -> BibleReaderScreen(am, "BOOKMARKS")
                        AppDestination.SEARCH -> BibleReaderScreen(am, "READ", true)
                        AppDestination.PROFILE -> ProfileContent(am, onDestinationSelected)
                        AppDestination.NOTIFICATIONS -> InboxContent(am, notifications = true)
                        AppDestination.MESSAGES -> InboxContent(am, notifications = false)
                        AppDestination.SETTINGS -> SettingsContent(am, onLanguageChange, navigationMode, onNavigationModeChange, onDestinationSelected)
                        AppDestination.NAVIGATION_SETTINGS -> NavigationSettingsContent(
                            am, navigationMode, onNavigationModeChange, ordered, visibleDestinations,
                            onDestinationOrderChange, onVisibleDestinationsChange
                        )
                        AppDestination.HELP -> PlaceholderContent(selectedDestination.label(am),
                            if (am) "እገዛ፣ መመሪያዎች እና የድጋፍ መረጃ በቀጣይ ይጨመራሉ።" else "Guides, support information and troubleshooting will appear here.")
                        AppDestination.ABOUT -> AboutContent(am)
                        else -> PlaceholderContent(selectedDestination.label(am), selectedDestination.description(am))
                    }
                }
            }
        }
    }
}

@Composable
private fun HomeContent(am: Boolean, onNavigate: (AppDestination) -> Unit) {
    Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary)) {
        Column(Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(if (am) "በየቀኑ ተማር፣ አስታውስ፣ እደግ" else "Learn, remember and grow",
                color = MaterialTheme.colorScheme.onPrimary, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(if (am) "በቃሉ ውስጥ አዲስ ጉዞ ዛሬ ይጀምር።" else "Begin a new journey through the Bible today.", color = MaterialTheme.colorScheme.onPrimary)
        }
    }
    Text(if (am) "ፈጣን መዳረሻ" else "Quick access", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        QuickCard("📖", if (am) "አንብብ" else "Read", Modifier.weight(1f)) { onNavigate(AppDestination.BIBLE) }
        QuickCard("🎯", if (am) "ተጫወት" else "Play", Modifier.weight(1f)) { onNavigate(AppDestination.PLAY) }
    }
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        QuickCard("👨‍👩‍👧", if (am) "ቤተሰብ" else "Family", Modifier.weight(1f)) { onNavigate(AppDestination.FAMILY) }
        QuickCard("🏆", if (am) "ውጤቶች" else "Progress", Modifier.weight(1f)) { onNavigate(AppDestination.PROGRESS) }
    }
    Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.16f))) {
        Column(Modifier.padding(18.dp)) {
            Text(if (am) "የመማር ጉዞህ" else "Your learning journey", fontWeight = FontWeight.Bold)
            Text(if (am) "የጨዋታ እና የንባብ እድገትህ እዚህ ይታያል።" else "Your reading and game progress will appear here.")
        }
    }
}

@Composable
private fun ProfileContent(am: Boolean, onNavigate: (AppDestination) -> Unit) {
    Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(22.dp)) {
        Row(Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(62.dp).background(WorldTeal, CircleShape), contentAlignment = Alignment.Center) {
                Text("ዓ", color = androidx.compose.ui.graphics.Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
            }
            Column(Modifier.padding(start = 14.dp)) {
                Text(if (am) "የግል ቦታዬ" else "Your Bible World space", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text(if (am) "የመማር መገለጫ • የመጀመሪያ ስሪት" else "Learning profile • foundation preview")
            }
        }
    }
    Text(if (am) "የጉዞ ማጠቃለያ" else "Your journey", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        MetricCard("0", if (am) "የተነበቡ ምዕራፎች" else "Chapters read", Modifier.weight(1f))
        MetricCard("0", if (am) "የተጫወቱ ጨዋታዎች" else "Games played", Modifier.weight(1f))
    }
    Text(if (am) "የመገለጫ አስተዳደር" else "Profile & account", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
    ActionRow("⚙", if (am) "ቅንብሮች" else "Settings", if (am) "ቋንቋ፣ ገጽታ እና ምርጫዎች" else "Language, appearance and preferences") { onNavigate(AppDestination.SETTINGS) }
    ActionRow("♢", if (am) "ማሳወቂያዎች" else "Notifications", if (am) "የማሳወቂያ ማዕከል" else "Your notification centre", testTag = "action-notifications") { onNavigate(AppDestination.NOTIFICATIONS) }
    ActionRow("✉", if (am) "መልዕክቶች" else "Messages", if (am) "የግንኙነት ማዕከል" else "Your communication centre", testTag = "action-messages") { onNavigate(AppDestination.MESSAGES) }
    ActionRow("☷", if (am) "አሰሳን አደራጅ" else "Customize navigation", if (am) "የታችኛው ትር፣ የጎን ምናሌ እና ቅደም ተከተል" else "Tabs, drawer, sidebar and destination order", testTag = "action-customize-navigation") { onNavigate(AppDestination.NAVIGATION_SETTINGS) }
    ActionRow("⬡", if (am) "ግላዊነትና ደህንነት" else "Privacy & safety", if (am) "የቤተሰብ እና የልጆች ደህንነት" else "Family and child-safety controls") { onNavigate(AppDestination.PRIVACY) }
}

@Composable
private fun InboxContent(am: Boolean, notifications: Boolean) {
    val title = if (notifications) { if (am) "የማሳወቂያ ማዕከል" else "Notification centre" } else { if (am) "የመልዕክት ማዕከል" else "Message centre" }
    Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(22.dp)) {
        Column(Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(if (notifications) "♢" else "✉", fontSize = 34.sp, color = WorldTeal)
            Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(if (notifications) {
                if (am) "አሁን ምንም ማሳወቂያ የለም። የንባብ እቅድ፣ የቤተሰብ ቡድን እና የመተግበሪያ ዝመናዎች ማሳወቂያ እዚህ ይታያሉ።"
                else "You're all caught up. Reading-plan reminders, family-group activity and app updates will appear here."
            } else {
                if (am) "የግል መልዕክት አገልግሎት ገና አልነቃም። በልጆች መለያ ላይ ያልተገደበ የግል ውይይት አይኖርም።"
                else "Messaging is not active yet. Unrestricted direct messaging will not be available on child accounts."
            })
            Text(if (am) "M1 • የመሠረት ገጽ" else "M1 • Foundation placeholder", color = WorldGold, style = MaterialTheme.typography.labelMedium)
        }
    }
}

@Composable
private fun SettingsContent(
    am: Boolean,
    onLanguageChange: (AppLanguage) -> Unit,
    mode: NavigationMode,
    onModeChange: (NavigationMode) -> Unit,
    onNavigate: (AppDestination) -> Unit
) {
    Text(if (am) "የቋንቋ ምርጫ" else "Language", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Button(onClick = { onLanguageChange(AppLanguage.AMHARIC) }) { Text("አማርኛ") }
        Button(onClick = { onLanguageChange(AppLanguage.ENGLISH) }) { Text("English") }
    }
    Text(if (am) "የአሰሳ ቅርጽ" else "Navigation layout", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
    NavigationMode.entries.forEach { option ->
        Row(Modifier.fillMaxWidth().selectable(selected = mode == option, onClick = { onModeChange(option) }, role = Role.RadioButton).padding(vertical = 5.dp), verticalAlignment = Alignment.CenterVertically) {
            RadioButton(selected = mode == option, onClick = null)
            Text(option.label(am), Modifier.padding(start = 8.dp))
        }
    }
    ActionRow("☷", if (am) "መዳረሻዎችን አደራጅ" else "Manage destinations", if (am) "አሳይ/ደብቅ እና ቅደም ተከተል ቀይር" else "Show, hide and reorder destinations") { onNavigate(AppDestination.NAVIGATION_SETTINGS) }
    ActionRow("⬡", if (am) "ግላዊነትና ደህንነት" else "Privacy & safety", if (am) "የደህንነት ቁጥጥሮች" else "Safety and privacy controls") { onNavigate(AppDestination.PRIVACY) }
    ActionRow("ⓘ", if (am) "ስለ መተግበሪያው" else "About", if (am) "የስሪት እና የፕሮጀክት መረጃ" else "Version and project information") { onNavigate(AppDestination.ABOUT) }
}

@Composable
private fun NavigationSettingsContent(
    am: Boolean,
    mode: NavigationMode,
    onModeChange: (NavigationMode) -> Unit,
    ordered: List<AppDestination>,
    visibleNames: List<String>,
    onOrderChange: (List<String>) -> Unit,
    onVisibleChange: (List<String>) -> Unit
) {
    Text(if (am) "የአሰሳ ቅርጽ" else "Choose navigation style", modifier = Modifier.testTag("navigation-settings-title"), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
    NavigationMode.entries.forEach { option ->
        Row(Modifier.fillMaxWidth().selectable(selected = mode == option, onClick = { onModeChange(option) }, role = Role.RadioButton).padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            RadioButton(selected = mode == option, onClick = null)
            Text(option.label(am), Modifier.padding(start = 8.dp))
        }
    }
    Text(if (am) "የመዳረሻ ቅደም ተከተልና ታይነት" else "Destination order and visibility", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
    Text(if (am) "ሁሉም ገጾች በምናሌው ውስጥ ይቆያሉ፤ የተደበቁ ገጾች ከታችኛው ትር/የጎን ዝርዝር ብቻ ይወገዳሉ።"
    else "Every page remains available in the full drawer. Hiding a destination only removes it from the primary navigation.")
    ordered.forEachIndexed { index, destination ->
        Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) {
            Row(Modifier.padding(horizontal = 10.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = destination.name in visibleNames, onCheckedChange = { checked ->
                    onVisibleChange(if (checked) visibleNames + destination.name else visibleNames - destination.name)
                })
                Column(Modifier.weight(1f).padding(start = 6.dp)) {
                    Text(destination.label(am), fontWeight = FontWeight.SemiBold)
                    Text(if (destination.available) { if (am) "ዝግጁ" else "Available" } else { if (am) "በልማት ላይ" else "Coming soon" },
                        style = MaterialTheme.typography.labelSmall, color = if (destination.available) WorldTeal else WorldGold)
                }
                Button(onClick = {
                    if (index > 0) {
                        val next = ordered.map { it.name }.toMutableList()
                        val moved = next.removeAt(index)
                        next.add(index - 1, moved)
                        onOrderChange(next)
                    }
                }, enabled = index > 0) { Text("↑") }
                Button(onClick = {
                    if (index < ordered.lastIndex) {
                        val next = ordered.map { it.name }.toMutableList()
                        val moved = next.removeAt(index)
                        next.add(index + 1, moved)
                        onOrderChange(next)
                    }
                }, enabled = index < ordered.lastIndex) { Text("↓") }
            }
        }
    }
}

@Composable
private fun AboutContent(am: Boolean) {
    PlaceholderContent(if (am) "የመጽሐፍ ቅዱስ ዓለም" else "Bible World",
        if (am) "አማርኛ-ቅድሚያ ያለው የመጽሐፍ ቅዱስ ትምህርትና ጨዋታ መድረክ። የመጽሐፍ ቅዱስ ጽሑፎች፣ ድምፆች እና ሚዲያዎች ተገቢ የማሰራጨት ፈቃድ ካላቸው ብቻ ይጨመራሉ።"
        else "An Amharic-first Bible learning and games platform. Bible texts, audio and media will only be added when redistribution rights are verified.")
}

@Composable
private fun MetricCard(value: String, label: String, modifier: Modifier = Modifier) {
    Card(modifier, shape = RoundedCornerShape(18.dp)) {
        Column(Modifier.padding(16.dp)) {
            Text(value, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = WorldTeal)
            Text(label, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun ActionRow(icon: String, title: String, description: String, testTag: String? = null, onClick: () -> Unit) {
    val rowModifier = Modifier.fillMaxWidth().then(if (testTag == null) Modifier else Modifier.testTag(testTag))
    Card(onClick = onClick, modifier = rowModifier, shape = RoundedCornerShape(16.dp)) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(icon, fontSize = 24.sp, color = WorldTeal)
            Column(Modifier.weight(1f).padding(start = 14.dp)) {
                Text(title, fontWeight = FontWeight.SemiBold)
                Text(description, style = MaterialTheme.typography.bodySmall)
            }
            Text("›", fontSize = 24.sp)
        }
    }
}

@Composable
private fun QuickCard(icon: String, label: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = modifier, shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(icon, fontSize = 25.sp)
            Text(label, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun PlaceholderContent(title: String, description: String) {
    Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(22.dp)) {
        Column(Modifier.padding(20.dp)) {
            Text(title, fontWeight = FontWeight.Bold, color = WorldTeal)
            Spacer(Modifier.height(8.dp))
            Text(description)
            Spacer(Modifier.height(12.dp))
            Text("M1 • Foundation", color = WorldGold, style = MaterialTheme.typography.labelMedium)
        }
    }
}

@Composable
private fun BrandMark(compact: Boolean = false, am: Boolean) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Image(
            painter = painterResource(id = R.drawable.ic_bible_world_mark),
            contentDescription = if (am) "የመጽሐፍ ቅዱስ ዓለም" else "Bible World",
            modifier = Modifier.size(if (compact) 38.dp else 48.dp).testTag("bible-world-logo")
        )
        Column(Modifier.padding(start = 10.dp)) {
            Text(if (am) "የመጽሐፍ ቅዱስ ዓለም" else "Bible World",
                modifier = if (compact) Modifier.testTag("app-brand-name") else Modifier,
                fontWeight = FontWeight.Bold, fontSize = if (compact) 15.sp else 17.sp)
            if (!compact) Text(if (am) "Bible World" else "የመጽሐፍ ቅዱስ ዓለም", style = MaterialTheme.typography.labelMedium)
        }
    }
}

private fun NavigationMode.label(am: Boolean): String = when (this) {
    NavigationMode.BOTTOM_BAR -> if (am) "የታችኛው ትር" else "Bottom tabs"
    NavigationMode.DRAWER -> if (am) "የሞባይል መሳቢያ ምናሌ" else "Mobile drawer"
    NavigationMode.SIDEBAR -> if (am) "የጎን አሰሳ" else "Sidebar / navigation rail"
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
