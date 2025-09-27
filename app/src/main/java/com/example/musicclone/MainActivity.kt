package com.example.musicclone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import com.example.musicclone.ui.theme.MusicCloneTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MusicCloneTheme {
                Surface(color = MaterialTheme.colors.background) {
                    MusicCloneApp()
                }
            }
        }
    }
}

@Composable
fun MusicCloneApp() {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Search", "Profile")

    Column {
        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title) }
                )
            }
        }

        when (selectedTab) {
            0 -> MusicSearchScreen()
            1 -> ProfileScreen()
        }
    }
}
