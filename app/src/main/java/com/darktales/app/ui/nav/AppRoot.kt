package com.darktales.app.ui.nav

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Scaffold
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.darktales.app.R
import com.darktales.app.ui.components.BottomNavBar
import com.darktales.app.ui.components.DrawerContent
import com.darktales.app.ui.screens.AboutScreen
import com.darktales.app.ui.screens.CategoryScreen
import com.darktales.app.ui.screens.FavoritesScreen
import com.darktales.app.ui.screens.HistoryScreen
import com.darktales.app.ui.screens.HomeScreen
import com.darktales.app.ui.screens.SettingsScreen
import com.darktales.app.ui.screens.StoryDetailScreen
import kotlinx.coroutines.launch

@Composable
fun AppRoot(
    onExit: () -> Unit,
    onDarkChanged: (Boolean) -> Unit = {}
) {
    var selected by remember { mutableStateOf("home") }
    var openStoryId by remember { mutableStateOf<String?>(null) }
    var openCategory by remember { mutableStateOf<String?>(null) }
    var showExitConfirm by remember { mutableStateOf(false) }
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    // ---- system back button: navigate inside the app instead of exiting ----
    BackHandler {
        when {
            drawerState.isOpen -> scope.launch { drawerState.close() }
            openStoryId != null -> openStoryId = null
            selected != "home" -> { selected = "home"; openCategory = null }
            else -> showExitConfirm = true
        }
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                DrawerContent(
                    onPopular = {
                        scope.launch { drawerState.close() }
                        openCategory = "crime"; selected = "category"
                    },
                    onHistory = { scope.launch { drawerState.close() }; selected = "history" },
                    onAbout = { scope.launch { drawerState.close() }; selected = "about" },
                    onExit = onExit
                )
            }
        }
    ) {
        Scaffold(
            containerColor = androidx.compose.ui.graphics.Color.Transparent,
            bottomBar = {
                if (openStoryId == null && selected != "about") {
                    BottomNavBar(current = selected, onSelect = { selected = it })
                }
            }
        ) { padding ->
            Box(
                Modifier
                    .fillMaxSize()
                    .padding(
                        if (openStoryId == null) padding
                        else PaddingValues(0.dp)
                    )
            ) {
                val storyId = openStoryId
                if (storyId != null) {
                    StoryDetailScreen(
                        storyId = storyId,
                        onBack = { openStoryId = null }
                    )
                } else {
                    when (selected) {
                        "home" -> HomeScreen(
                            onOpenStory = { openStoryId = it },
                            onOpenCategory = { openCategory = it; selected = "category" }
                        )
                        "favorites" -> FavoritesScreen(onOpenStory = { openStoryId = it })
                        "history" -> HistoryScreen(onOpenStory = { openStoryId = it })
                        "settings" -> SettingsScreen(onThemeChanged = onDarkChanged)
                        "about" -> AboutScreen()
                        "category" -> CategoryScreen(
                            catId = openCategory ?: "crime",
                            onOpenStory = { openStoryId = it },
                            onBack = { selected = "home" }
                        )
                    }
                }
            }
        }
    }

    if (showExitConfirm) {
        AlertDialog(
            onDismissRequest = { showExitConfirm = false },
            title = { Text(stringResource(R.string.exit_title)) },
            text = { Text(stringResource(R.string.exit_message)) },
            confirmButton = {
                TextButton(onClick = { showExitConfirm = false; onExit() }) {
                    Text(stringResource(R.string.exit_yes))
                }
            },
            dismissButton = {
                TextButton(onClick = { showExitConfirm = false }) {
                    Text(stringResource(R.string.exit_no))
                }
            }
        )
    }
}
