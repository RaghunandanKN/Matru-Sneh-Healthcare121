package com.ammacare.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

class MainActivity : ComponentActivity() {
    private val viewModel: AmmaCareViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AmmaCareTheme {
                AmmaCareApp(viewModel)
            }
        }
    }
}

@Composable
fun AmmaCareTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = androidx.compose.material3.lightColorScheme(
            primary = Color(0xFF2B6F68),
            onPrimary = Color.White,
            secondary = Color(0xFF8D5A2B),
            tertiary = Color(0xFFC2413D),
            background = Color(0xFFFFF8F1),
            surface = Color(0xFFFFFCF7),
            surfaceVariant = Color(0xFFE6F1EA),
            error = Color(0xFFB3261E)
        ),
        typography = MaterialTheme.typography,
        content = content
    )
}

@Composable
fun AmmaCareApp(viewModel: AmmaCareViewModel) {
    val state by viewModel.state.collectAsState()
    var screen by rememberSaveable { mutableStateOf(Screen.DASHBOARD) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val language = state.profile.language

    Scaffold(
        topBar = {
            AmmaTopBar(
                language = language,
                screen = screen,
                onBack = { screen = Screen.DASHBOARD },
                onSettings = { screen = Screen.SETTINGS }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            state.activeAlert?.let {
                RedAlertBanner(
                    language = language,
                    onAcknowledge = viewModel::acknowledgeActiveAlert
                )
            }

            when (screen) {
                Screen.DASHBOARD -> DashboardScreen(
                    state = state,
                    onKickCounter = { screen = Screen.KICK_COUNTER },
                    onNutrition = { screen = Screen.NUTRITION },
                    onHistory = { screen = Screen.ALERTS_HISTORY }
                )

                Screen.KICK_COUNTER -> KickCounterScreen(
                    state = state,
                    onRegisterKick = {
                        if (!viewModel.registerKick()) {
                            scope.launch { snackbarHostState.showSnackbar(Copy.t(language, "debounceWait")) }
                        }
                    },
                    onReset = viewModel::resetToday,
                    onDone = { screen = Screen.DASHBOARD }
                )

                Screen.NUTRITION -> NutritionScreen(language)
                Screen.ALERTS_HISTORY -> AlertsHistoryScreen(
                    state = state,
                    onReport = viewModel::reportDangerSigns
                )

                Screen.SETTINGS -> SettingsScreen(
                    state = state,
                    onLanguage = viewModel::updateLanguage,
                    onSave = {
                        viewModel.updateProfile(it)
                        scope.launch { snackbarHostState.showSnackbar(Copy.t(it.language, "saved")) }
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AmmaTopBar(language: Language, screen: Screen, onBack: () -> Unit, onSettings: () -> Unit) {
    val isRoot = screen == Screen.DASHBOARD
    TopAppBar(
        title = {
            Text(
                text = if (isRoot) Copy.t(language, "appTitle") else Copy.t(language, titleKey(screen)),
                fontWeight = FontWeight.Bold
            )
        },
        navigationIcon = {
            if (!isRoot) {
                IconButton(onClick = onBack, modifier = Modifier.semantics { contentDescription = "Back" }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = null)
                }
            }
        },
        actions = {
            IconButton(onClick = onSettings, modifier = Modifier.semantics { contentDescription = Copy.t(language, "settings") }) {
                Icon(Icons.Default.Settings, contentDescription = null)
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
    )
}

fun titleKey(screen: Screen): String = when (screen) {
    Screen.DASHBOARD -> "dashboard"
    Screen.KICK_COUNTER -> "startKickCount"
    Screen.NUTRITION -> "nutritionHealth"
    Screen.ALERTS_HISTORY -> "alertsHistory"
    Screen.SETTINGS -> "settings"
}

@Composable
fun RedAlertBanner(language: Language, onAcknowledge: () -> Unit) {
    Surface(color = MaterialTheme.colorScheme.error, contentColor = Color.White) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(Icons.Default.Warning, contentDescription = null, modifier = Modifier.size(32.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(Copy.t(language, "redAlertTitle"), fontWeight = FontWeight.Bold)
                Text(Copy.t(language, "redAlertBody"), fontSize = 14.sp)
            }
            Button(
                onClick = onAcknowledge,
                colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = MaterialTheme.colorScheme.error)
            ) {
                Text(Copy.t(language, "acknowledge"))
            }
        }
    }
}

@Composable
fun DashboardScreen(state: AppState, onKickCounter: () -> Unit, onNutrition: () -> Unit, onHistory: () -> Unit) {
    val language = state.profile.language
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            InfoPanel(
                title = Copy.t(language, "daysUntilCheckup"),
                body = dueDateText(state),
                accent = MaterialTheme.colorScheme.primary
            )
        }
        item {
            InfoPanel(
                title = Copy.t(language, "nutritionPlate"),
                body = Copy.t(language, "nutritionTemplate"),
                accent = MaterialTheme.colorScheme.secondary
            )
        }
        item {
            Button(
                onClick = onKickCounter,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 72.dp)
                    .semantics { contentDescription = Copy.t(language, "startKickCount") }
            ) {
                Icon(Icons.Default.Favorite, contentDescription = null)
                Spacer(Modifier.width(10.dp))
                Text(Copy.t(language, "startKickCount"), fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
        }
        item {
            Text(
                text = if (state.todayCount == 0) Copy.t(language, "noKicksToday") else "${Copy.t(language, "todaysKicks")} ${state.todayCount}",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(vertical = 4.dp)
            )
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                OutlinedButton(onClick = onNutrition, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) {
                    Icon(Icons.Default.Restaurant, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text(Copy.t(language, "nutritionHealth"))
                }
                OutlinedButton(onClick = onHistory, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) {
                    Icon(Icons.Default.History, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text(Copy.t(language, "viewHistory"))
                }
            }
        }
        item {
            AssistChip(
                onClick = {},
                enabled = false,
                label = { Text(Copy.t(language, "offline")) },
                leadingIcon = { Icon(Icons.Default.CheckCircle, contentDescription = null) }
            )
        }
    }
}

@Composable
fun InfoPanel(title: String, body: String, accent: Color) {
    Card(
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(modifier = Modifier.padding(18.dp), horizontalArrangement = Arrangement.spacedBy(14.dp)) {
            Box(
                modifier = Modifier
                    .size(12.dp)
                    .background(accent, CircleShape)
            )
            Column {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(Modifier.height(6.dp))
                Text(body, style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}

fun dueDateText(state: AppState): String {
    val dueDate = state.profile.expectedDueDate ?: return Copy.t(state.profile.language, "setDueDate")
    val days = ChronoUnit.DAYS.between(LocalDate.now(), dueDate)
    return if (days >= 0) Copy.t(state.profile.language, "daysValue").format(days) else Copy.t(state.profile.language, "datePassed")
}

@Composable
fun KickCounterScreen(state: AppState, onRegisterKick: () -> Unit, onReset: () -> Unit, onDone: () -> Unit) {
    val language = state.profile.language
    var showReset by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = onRegisterKick,
            shape = CircleShape,
            modifier = Modifier
                .size(220.dp)
                .semantics { contentDescription = "Count a kick" }
        ) {
            Text(Copy.t(language, "tapToCount"), textAlign = TextAlign.Center, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(20.dp))
        Text("${Copy.t(language, "todaysKicks")} ${state.todayCount}", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Text(Copy.t(language, "syncing"), color = MaterialTheme.colorScheme.primary, fontSize = 13.sp)
        Spacer(Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(onClick = { showReset = true }, modifier = Modifier.heightIn(min = 48.dp)) {
                Icon(Icons.Default.RestartAlt, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(Copy.t(language, "resetCount"))
            }
            Button(onClick = onDone, modifier = Modifier.heightIn(min = 48.dp)) {
                Text(Copy.t(language, "done"))
            }
        }
        Divider(Modifier.padding(vertical = 16.dp))
        LazyColumn(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            val todaysEvents = state.kickEvents.filter { it.timestampMillis.isToday() }.sortedByDescending { it.timestampMillis }
            if (todaysEvents.isEmpty()) {
                item { Text(Copy.t(language, "emptyLog"), modifier = Modifier.padding(8.dp)) }
            } else {
                items(todaysEvents) { event ->
                    Text(
                        text = "${formatTime(event.timestampMillis)} - ${Copy.t(language, "kickNumber").format(todaysEvents.size - todaysEvents.indexOf(event))}",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)
                    )
                }
            }
        }
    }

    if (showReset) {
        AlertDialog(
            onDismissRequest = { showReset = false },
            title = { Text(Copy.t(language, "resetTitle")) },
            text = { Text(Copy.t(language, "resetBody")) },
            confirmButton = {
                TextButton(onClick = {
                    showReset = false
                    onReset()
                }) { Text(Copy.t(language, "reset")) }
            },
            dismissButton = {
                TextButton(onClick = { showReset = false }) { Text(Copy.t(language, "cancel")) }
            }
        )
    }
}

@Composable
fun NutritionScreen(language: Language) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(localFoods()) { food ->
            Card(shape = RoundedCornerShape(8.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(if (language == Language.EN) food.nameEn else food.nameKn, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    AssistChip(
                        onClick = {},
                        label = { Text(if (language == Language.EN) food.categoryEn else food.categoryKn) }
                    )
                    Text(if (language == Language.EN) food.descriptionEn else food.descriptionKn)
                    Text("${Copy.t(language, "whyHelps")}: ${Copy.t(language, "guidanceDisclaimer")}", color = MaterialTheme.colorScheme.secondary)
                }
            }
        }
    }
}

@Composable
fun AlertsHistoryScreen(state: AppState, onReport: (List<String>) -> Unit) {
    val language = state.profile.language
    val selected = remember { mutableStateListOf<String>() }
    val signs = listOf("bleeding", "swelling", "movement", "fever")
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(Copy.t(language, "history"), fontSize = 22.sp, fontWeight = FontWeight.Bold)
        }
        item {
            SevenDayHistory(state)
        }
        item {
            Text(Copy.t(language, "dangerSigns"), fontSize = 22.sp, fontWeight = FontWeight.Bold)
        }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                signs.forEach { sign ->
                    FilterChip(
                        selected = selected.contains(sign),
                        onClick = {
                            if (selected.contains(sign)) selected.remove(sign) else selected.add(sign)
                        },
                        label = { Text(Copy.t(language, sign)) },
                        leadingIcon = {
                            if (selected.contains(sign)) Icon(Icons.Default.CheckCircle, contentDescription = null)
                        }
                    )
                }
            }
        }
        item {
            Button(
                onClick = { onReport(selected.toList()) },
                enabled = selected.isNotEmpty(),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp)
            ) {
                Icon(Icons.Default.Warning, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(Copy.t(language, "reportDanger"))
            }
        }
        item {
            Text(Copy.t(language, "guidanceDisclaimer"), color = MaterialTheme.colorScheme.secondary)
        }
    }
}

@Composable
fun SevenDayHistory(state: AppState) {
    val today = LocalDate.now()
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        (0..6).forEach { offset ->
            val date = today.minusDays(offset.toLong())
            val count = state.kickEvents.count { millisToDate(it.timestampMillis) == date }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(8.dp))
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(date.format(DateTimeFormatter.ofPattern("MMM d")), fontWeight = FontWeight.SemiBold)
                Text("$count ${Copy.t(state.profile.language, "kickWord")}")
            }
        }
    }
}

@Composable
fun SettingsScreen(state: AppState, onLanguage: (Language) -> Unit, onSave: (Profile) -> Unit) {
    val language = state.profile.language
    var name by rememberSaveable(state.profile.name) { mutableStateOf(state.profile.name) }
    var dueDate by rememberSaveable(state.profile.expectedDueDate) { mutableStateOf(state.profile.expectedDueDate?.toStorageString().orEmpty()) }
    var contactName by rememberSaveable(state.profile.emergencyContactName) { mutableStateOf(state.profile.emergencyContactName) }
    var contactPhone by rememberSaveable(state.profile.emergencyContactPhone) { mutableStateOf(state.profile.emergencyContactPhone) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(Copy.t(language, "language"), fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                FilterChip(
                    selected = language == Language.EN,
                    onClick = { onLanguage(Language.EN) },
                    label = { Text(Copy.t(language, "english")) }
                )
                FilterChip(
                    selected = language == Language.KN,
                    onClick = { onLanguage(Language.KN) },
                    label = { Text(Copy.t(language, "kannada")) }
                )
            }
        }
        item {
            OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text(Copy.t(language, "name")) }, modifier = Modifier.fillMaxWidth())
        }
        item {
            OutlinedTextField(value = dueDate, onValueChange = { dueDate = it }, label = { Text(Copy.t(language, "dueDate")) }, modifier = Modifier.fillMaxWidth())
        }
        item {
            OutlinedTextField(value = contactName, onValueChange = { contactName = it }, label = { Text(Copy.t(language, "contactName")) }, modifier = Modifier.fillMaxWidth())
        }
        item {
            OutlinedTextField(value = contactPhone, onValueChange = { contactPhone = it }, label = { Text(Copy.t(language, "contactPhone")) }, modifier = Modifier.fillMaxWidth())
        }
        item {
            Button(
                onClick = {
                    onSave(
                        state.profile.copy(
                            name = name,
                            expectedDueDate = dueDate.toLocalDateOrNull(),
                            emergencyContactName = contactName,
                            emergencyContactPhone = contactPhone
                        )
                    )
                },
                modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp)
            ) {
                Icon(Icons.Default.Save, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(Copy.t(language, "save"))
            }
        }
    }
}

fun formatTime(timestampMillis: Long): String {
    return Instant.ofEpochMilli(timestampMillis)
        .atZone(ZoneId.systemDefault())
        .format(DateTimeFormatter.ofPattern("h:mm a"))
}

fun millisToDate(timestampMillis: Long): LocalDate {
    return Instant.ofEpochMilli(timestampMillis)
        .atZone(ZoneId.systemDefault())
        .toLocalDate()
}
