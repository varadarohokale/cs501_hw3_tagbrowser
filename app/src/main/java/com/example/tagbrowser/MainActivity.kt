package com.example.tagbrowser

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tagbrowser.ui.theme.TagBrowserTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TagBrowserTheme {
                TagBrowserScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TagBrowserScreen() {

    val allTags = listOf(
        "Kotlin", "Android", "Compose", "UI", "Material3",
        "Layout", "State", "Modifier", "Flow", "Design"
    )

    val selectedTags = remember { mutableStateListOf<String>() }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Tag Browser") }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(innerPadding)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Tags",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                allTags.forEach { tag ->
                    val isSelected = selectedTags.contains(tag)


                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            if (isSelected) selectedTags.remove(tag) else selectedTags.add(tag)
                        },
                        label = { Text(tag) }
                    )
                }
            }

            HorizontalDivider()

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
            ) {
                Text(
                    text = "Selected Tags",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )

                TextButton(
                    onClick = { selectedTags.clear() },
                    enabled = selectedTags.isNotEmpty()
                ) {
                    Text("Clear")
                }
            }

            if (selectedTags.isEmpty()) {
                Text(
                    text = "No tags selected yet",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer
                    )
                ) {
                    BoxWithConstraints(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp)
                    ) {
                        val useTwoColumns = maxWidth >= 360.dp && selectedTags.size >= 4
                        val columns = if (useTwoColumns) 2 else 1

                        val col0 = selectedTags.filterIndexed { idx, _ -> idx % columns == 0 }
                        val col1 = if (columns == 2) {
                            selectedTags.filterIndexed { idx, _ -> idx % columns == 1 }
                        } else emptyList()

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            FlowColumn(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                col0.forEach { tag ->
                                    AssistChip(
                                        onClick = { selectedTags.remove(tag) }, // tap to remove
                                        label = { Text(tag) }
                                    )
                                }
                            }

                            if (columns == 2) {
                                FlowColumn(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    col1.forEach { tag ->
                                        AssistChip(
                                            onClick = { selectedTags.remove(tag) },
                                            label = { Text(tag) }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}