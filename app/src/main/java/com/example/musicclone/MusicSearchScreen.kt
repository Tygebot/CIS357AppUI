package com.example.musicclone

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Radio
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun MusicSearchScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(8.dp)
    ) {
        // Top bar
        Text(
            text = "Search",
            style = MaterialTheme.typography.h5,
            modifier = Modifier.padding(8.dp)
        )

        TextField(
            value = "",
            onValueChange = {},
            placeholder = { Text("Artists, Songs, Lyrics, and More") },
            trailingIcon = { Icon(Icons.Filled.Mic, contentDescription = "Voice Search") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
                .clip(RoundedCornerShape(12.dp))
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Categories grid
        val categories = listOf("Pop", "Charts", "Set Lists", "R&B", "Indie", "Alternative", "Sleep", "Sound Therapy")
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(categories) { category ->
                Box(
                    modifier = Modifier
                        .aspectRatio(1.5f)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color.Gray),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = category, color = Color.White, style = MaterialTheme.typography.h6)
                }
            }
        }

        // Mini Player
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color.LightGray),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Not Playing", modifier = Modifier.padding(16.dp))
            IconButton(onClick = {}) {
                Icon(Icons.Filled.PlayArrow, contentDescription = "Play")
            }
        }

        Slider(
            value = 0.3f,
            onValueChange = {},
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        // Bottom navigation
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            BottomNavItem("Home", Icons.Filled.Home)
            BottomNavItem("Radio", Icons.Filled.Radio)
            BottomNavItem("Library", Icons.Filled.List)
            BottomNavItem("Search", Icons.Filled.Search)
        }

        // Your Name
        Text(
            text = "Created by Tim",
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun BottomNavItem(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(icon, contentDescription = label)
        Text(text = label, style = MaterialTheme.typography.caption)
    }
}
