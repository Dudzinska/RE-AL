package com.real.app.ui

import androidx.compose.foundation.background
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.real.app.data.RealUiState
import com.real.app.ui.theme.RealAmber
import com.real.app.ui.theme.RealGreenLight
import com.real.app.ui.theme.RealTextMuted
import kotlin.math.roundToInt

@Composable
fun ProfileScreen(
    state: RealUiState,
    onLimitChange: (Int) -> Unit,
    onAppToggle: (Int, Boolean) -> Unit,
    onNameChange: (String) -> Unit,
) {
    var showNameDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp),
    ) {
        Spacer(Modifier.height(16.dp))
        Text(
            text = "Profil",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
        )

        Spacer(Modifier.height(16.dp))

        // User card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(CircleShape)
                        .background(RealGreenLight),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Filled.Person,
                        contentDescription = "Awatar",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(34.dp),
                    )
                }
                Spacer(Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = state.userName,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold,
                    )
                    Text(
                        text = "RE:AL • Reconnect with real life",
                        style = MaterialTheme.typography.bodySmall,
                        color = RealTextMuted,
                    )
                }
                IconButton(onClick = { showNameDialog = true }) {
                    Icon(
                        imageVector = Icons.Filled.Edit,
                        contentDescription = "Zmień imię",
                    )
                }
            }
        }

        Spacer(Modifier.height(20.dp))

        // Daily limit
        Text(
            text = "Dzienny limit",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
        )
        Spacer(Modifier.height(8.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "Czas na social media",
                        style = MaterialTheme.typography.bodyMedium,
                        color = RealTextMuted,
                    )
                    Text(
                        text = formatMinutes(state.dailyLimitMinutes),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
                Slider(
                    value = state.dailyLimitMinutes.toFloat(),
                    onValueChange = { onLimitChange(it.roundToInt()) },
                    valueRange = RealViewModel.MIN_LIMIT.toFloat()..RealViewModel.MAX_LIMIT.toFloat(),
                    steps = (RealViewModel.MAX_LIMIT - RealViewModel.MIN_LIMIT) / RealViewModel.LIMIT_STEP - 1,
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(
                        text = formatMinutes(RealViewModel.MIN_LIMIT),
                        style = MaterialTheme.typography.labelSmall,
                        color = RealTextMuted,
                    )
                    Text(
                        text = formatMinutes(RealViewModel.MAX_LIMIT),
                        style = MaterialTheme.typography.labelSmall,
                        color = RealTextMuted,
                    )
                }
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Dziś wykorzystano ${formatMinutes(state.usedMinutes)}. " +
                        "Dodatkowy czas z zadań: +${formatMinutes(state.bonusMinutes)}.",
                    style = MaterialTheme.typography.bodySmall,
                    color = RealTextMuted,
                )
            }
        }

        Spacer(Modifier.height(20.dp))

        // Limited apps
        Text(
            text = "Aplikacje objęte limitem",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
        )
        Spacer(Modifier.height(8.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        ) {
            Column(modifier = Modifier.padding(vertical = 4.dp)) {
                state.limitedApps.forEachIndexed { index, app ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = app.name,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold,
                            )
                            Text(
                                text = "dzienny limit ${formatMinutes(app.limitMinutes)}",
                                style = MaterialTheme.typography.bodySmall,
                                color = RealTextMuted,
                            )
                        }
                        Switch(
                            checked = app.enabled,
                            onCheckedChange = { onAppToggle(app.id, it) },
                        )
                    }
                    if (index != state.limitedApps.lastIndex) {
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                    }
                }
            }
        }

        Spacer(Modifier.height(20.dp))

        // About card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = RealGreenLight),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "O aplikacji RE:AL",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "RE:AL pomaga świadomie korzystać z telefonu. " +
                        "Zamiast samego zakazu proponuje zadania offline, " +
                        "a za ich wykonanie nagradza dodatkowym czasem.",
                    style = MaterialTheme.typography.bodyMedium,
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Wersja 1.0 • Projekt studencki",
                    style = MaterialTheme.typography.labelSmall,
                    color = RealAmber,
                )
            }
        }

        Spacer(Modifier.height(24.dp))
    }

    if (showNameDialog) {
        var name by remember { mutableStateOf(state.userName) }
        AlertDialog(
            onDismissRequest = { showNameDialog = false },
            title = { Text("Zmień imię") },
            text = {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    singleLine = true,
                    label = { Text("Twoje imię") },
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onNameChange(name)
                        showNameDialog = false
                    },
                ) {
                    Text("Zapisz")
                }
            },
            dismissButton = {
                TextButton(onClick = { showNameDialog = false }) {
                    Text("Anuluj")
                }
            },
        )
    }
}
