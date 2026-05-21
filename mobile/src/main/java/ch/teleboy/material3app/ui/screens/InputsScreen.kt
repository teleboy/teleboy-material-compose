package ch.teleboy.material3app.ui.screens

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import ch.teleboy.material3app.ui.components.ShowcaseSection

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InputsScreen() {
    LazyColumn(modifier = Modifier.padding(vertical = 8.dp)) {

        // ─── Search Bar ───────────────────────────────────────────────────────
        item {
            ShowcaseSection(title = "Search Bar") {
                var query by remember { mutableStateOf("") }
                var active by remember { mutableStateOf(false) }
                SearchBar(
                    inputField = {
                        SearchBarDefaults.InputField(
                            query = query,
                            onQueryChange = { query = it },
                            onSearch = { active = false },
                            expanded = active,
                            onExpandedChange = { active = it },
                            placeholder = { Text("Search channels or shows…") },
                            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                            trailingIcon = if (query.isNotEmpty()) {
                                { IconButton(onClick = { query = "" }) { Icon(Icons.Default.Clear, contentDescription = "Clear") } }
                            } else null,
                        )
                    },
                    expanded = active,
                    onExpandedChange = { active = it },
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                ) {}
                Spacer(Modifier.height(8.dp))
            }
        }

        // ─── TextField ────────────────────────────────────────────────────────
        item {
            ShowcaseSection(title = "Filled TextField") {
                var text1 by remember { mutableStateOf("") }
                var text2 by remember { mutableStateOf("hello@teleboy.ch") }
                var password by remember { mutableStateOf("secret") }
                var showPassword by remember { mutableStateOf(false) }

                TextField(
                    value = text1,
                    onValueChange = { text1 = it },
                    label = { Text("Username") },
                    placeholder = { Text("Enter username") },
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                )
                Spacer(Modifier.height(8.dp))
                TextField(
                    value = text2,
                    onValueChange = { text2 = it },
                    label = { Text("Email") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    trailingIcon = {
                        if (text2.isNotEmpty()) {
                            IconButton(onClick = { text2 = "" }) {
                                Icon(Icons.Default.Clear, contentDescription = "Clear")
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                )
                Spacer(Modifier.height(8.dp))
                TextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Password") },
                    visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        IconButton(onClick = { showPassword = !showPassword }) {
                            Icon(
                                if (showPassword) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                contentDescription = if (showPassword) "Hide password" else "Show password",
                            )
                        }
                    },
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                )
                Spacer(Modifier.height(8.dp))
                TextField(
                    value = "Disabled value",
                    onValueChange = {},
                    label = { Text("Disabled") },
                    enabled = false,
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                )
                Spacer(Modifier.height(8.dp))
                TextField(
                    value = "Error value",
                    onValueChange = {},
                    label = { Text("With Error") },
                    isError = true,
                    supportingText = { Text("This field has an error") },
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                )
            }
        }

        // ─── OutlinedTextField ────────────────────────────────────────────────
        item {
            ShowcaseSection(title = "Outlined TextField") {
                var text1 by remember { mutableStateOf("") }
                var text2 by remember { mutableStateOf("") }

                OutlinedTextField(
                    value = text1,
                    onValueChange = { text1 = it },
                    label = { Text("Channel Name") },
                    placeholder = { Text("e.g. SRF 1") },
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                )
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = text2,
                    onValueChange = { text2 = it },
                    label = { Text("Description") },
                    placeholder = { Text("Optional description…") },
                    supportingText = { Text("${text2.length}/200") },
                    singleLine = false,
                    minLines = 3,
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                )
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = "Disabled",
                    onValueChange = {},
                    label = { Text("Disabled") },
                    enabled = false,
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                )
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = "Invalid input",
                    onValueChange = {},
                    label = { Text("Error State") },
                    isError = true,
                    supportingText = { Text("Please correct this field") },
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                )
            }
        }
    }
}