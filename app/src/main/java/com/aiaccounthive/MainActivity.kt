package com.aiaccounthive

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class Provider(
    val id: String,
    val name: String,
    val category: String,
    val connection: String,
    val authMode: String
)

private val initialProviders = listOf(
    Provider("muse", "Muse", "Chat / Image / Video", "Not connected", "Official sign-in / supported integration"),
    Provider("minimax", "MiniMax", "Chat / Agent", "Not connected", "Official API or user-authorized session"),
    Provider("chatgpt", "ChatGPT", "Chat / Models", "Not connected", "Official account / supported API"),
    Provider("deepseek", "DeepSeek", "Chat / Models", "Not connected", "Official API"),
    Provider("nvidia", "NVIDIA", "NIM / Models", "Not connected", "NVIDIA API key"),
    Provider("qwen", "Qwen", "Chat / Models", "Not connected", "DashScope / official API")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { HiveApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HiveApp() {
    var providers by remember { mutableStateOf(initialProviders) }
    var selected by remember { mutableStateOf<Provider?>(null) }
    var showAdd by remember { mutableStateOf(false) }

    MaterialTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text("AI Account Hive")
                            Text("Unified provider control center", style = MaterialTheme.typography.labelSmall)
                        }
                    },
                    actions = {
                        IconButton(onClick = {
                            providers = providers.map { it.copy(connection = "Check required") }
                        }) { Icon(Icons.Default.Refresh, contentDescription = "Refresh status") }
                    }
                )
            },
            floatingActionButton = {
                FloatingActionButton(onClick = { showAdd = true }) {
                    Icon(Icons.Default.Add, contentDescription = "Add account")
                }
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Card {
                        Column(Modifier.padding(16.dp)) {
                            Text("Overview", style = MaterialTheme.typography.titleLarge)
                            Spacer(Modifier.height(8.dp))
                            Text("${providers.size} providers configured")
                            Text("${providers.count { it.connection == "Connected" }} connected")
                            Text("Credentials are not requested in this demo build.")
                        }
                    }
                }
                item { Text("Providers", style = MaterialTheme.typography.titleLarge) }
                items(providers, key = { it.id }) { provider ->
                    ProviderCard(provider = provider, onClick = { selected = provider })
                }
                item {
                    Text(
                        "This starter is a safe Android shell. Provider authentication and API calls are intentionally not faked.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        selected?.let { provider ->
            AlertDialog(
                onDismissRequest = { selected = null },
                title = { Text(provider.name) },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(provider.category)
                        Text("Status: ${provider.connection}")
                        Text("Connection method: ${provider.authMode}")
                        Text("Next step: connect using the provider's official sign-in or API credential flow.")
                    }
                },
                confirmButton = {
                    TextButton(onClick = { selected = null }) { Text("Close") }
                }
            )
        }

        if (showAdd) {
            AlertDialog(
                onDismissRequest = { showAdd = false },
                title = { Text("Add provider account") },
                text = {
                    Text("The next implementation step is a secure provider-specific connection flow. This starter does not collect passwords, cookies, or verification codes.")
                },
                confirmButton = {
                    TextButton(onClick = { showAdd = false }) { Text("OK") }
                }
            )
        }
    }
}

@Composable
private fun ProviderCard(provider: Provider, onClick: () -> Unit) {
    Card(onClick = onClick) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(provider.name, style = MaterialTheme.typography.titleMedium)
                Text(provider.category, style = MaterialTheme.typography.bodySmall)
                Spacer(Modifier.height(6.dp))
                Text(provider.connection, style = MaterialTheme.typography.labelMedium)
            }
            AssistChip(onClick = onClick, label = { Text("Manage") })
        }
    }
}
