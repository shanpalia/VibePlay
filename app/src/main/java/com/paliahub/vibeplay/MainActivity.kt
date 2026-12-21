package com.paliahub.vibeplay

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LiveTv
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SmartDisplay
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF24104F)
private val Purple = Color(0xFF7C20E8)
private val Cyan = Color(0xFF00CFC5)
private val SoftBackground = Color(0xFFF8F8FC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(
                primary = Purple,
                secondary = Cyan,
                background = SoftBackground,
                surface = Color.White
            )) {
                VibePlayApp()
            }
        }
    }
}

private data class VibeTab(val title: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)

@Composable
private fun VibePlayApp() {
    val tabs = listOf(
        VibeTab("Home", Icons.Default.Home),
        VibeTab("Movies", Icons.Default.Movie),
        VibeTab("Series", Icons.Default.SmartDisplay),
        VibeTab("Live TV", Icons.Default.LiveTv),
        VibeTab("Local", Icons.Default.VideoLibrary)
    )
    var selectedTab by remember { mutableIntStateOf(0) }

    Scaffold(
        containerColor = SoftBackground,
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                tabs.forEachIndexed { index, tab ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        icon = { Icon(tab.icon, contentDescription = tab.title) },
                        label = { Text(tab.title, fontSize = 10.sp) }
                    )
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 18.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("VibePlay", color = Ink, fontSize = 27.sp, fontWeight = FontWeight.Black)
                        Text("Entertainment Ki Nayi Vibe!", color = Color.Gray, fontSize = 12.sp)
                    }
                    Surface(shape = CircleShape, color = Color.White, shadowElevation = 2.dp) {
                        Icon(Icons.Default.Search, contentDescription = "Search", tint = Ink,
                            modifier = Modifier.padding(12.dp).size(23.dp))
                    }
                }
            }
            item {
                HeroBanner(
                    title = when (selectedTab) {
                        1 -> "Movies"
                        2 -> "Web Series"
                        3 -> "Live TV"
                        4 -> "Your Videos"
                        else -> "Entertainment starts here"
                    },
                    subtitle = "Free content from authorized sources",
                    buttonLabel = if (selectedTab == 4) "Browse device videos" else "Explore now"
                )
            }
            item {
                Text(
                    text = when (selectedTab) {
                        1 -> "Discover Movies"
                        2 -> "Popular Series"
                        3 -> "Available Live Channels"
                        4 -> "On your device"
                        else -> "Explore VibePlay"
                    },
                    color = Ink, fontSize = 19.sp, fontWeight = FontWeight.Bold
                )
            }
            item {
                CategoryRow(
                    listOf("Movies", "Web Series", "Shorts", "Live TV", "Local Videos"),
                    selected = selectedTab
                ) { label ->
                    selectedTab = when (label) {
                        "Movies" -> 1
                        "Web Series" -> 2
                        "Live TV" -> 3
                        "Local Videos" -> 4
                        else -> 0
                    }
                }
            }
            item {
                EmptyContentCard(
                    title = "Your next watch starts here",
                    description = "Online titles will appear when an authorized content catalog is connected. Your device library can be enabled in the next build."
                )
            }
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.FavoriteBorder, contentDescription = null, tint = Purple)
                    Text("  Favorites and watch history", color = Ink, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
private fun HeroBanner(title: String, subtitle: String, buttonLabel: String) {
    Box(
        modifier = Modifier.fillMaxWidth().height(190.dp)
            .clip(RoundedCornerShape(26.dp))
            .background(Brush.linearGradient(listOf(Color(0xFF35106E), Color(0xFF5A1DCE), Color(0xFF00BFB6))))
            .padding(20.dp)
    ) {
        Column(modifier = Modifier.align(Alignment.CenterStart)) {
            Text("V I B E P L A Y", color = Color.White.copy(alpha = 0.8f), fontSize = 10.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(10.dp))
            Text(title, color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.ExtraBold)
            Text(subtitle, color = Color.White.copy(alpha = 0.85f), fontSize = 12.sp)
            Spacer(Modifier.height(14.dp))
            Surface(color = Color.White, shape = RoundedCornerShape(50)) {
                Text(buttonLabel, color = Ink, fontSize = 12.sp, fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 9.dp))
            }
        }
    }
}

@Composable
private fun CategoryRow(items: List<String>, selected: Int, onSelect: (String) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items.forEachIndexed { index, item ->
            val active = (selected == 1 && item == "Movies") ||
                (selected == 2 && item == "Web Series") ||
                (selected == 3 && item == "Live TV") ||
                (selected == 4 && item == "Local Videos") ||
                (selected == 0 && item == "Shorts")
            Surface(
                color = if (active) Purple else Color.White,
                shape = RoundedCornerShape(50),
                modifier = Modifier.clickable { onSelect(item) }
            ) {
                Text(item, color = if (active) Color.White else Ink, fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp))
            }
        }
    }
}

@Composable
private fun EmptyContentCard(title: String, description: String) {
    Surface(
        color = Color.White,
        shape = RoundedCornerShape(22.dp),
        shadowElevation = 1.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(
                modifier = Modifier.size(46.dp).clip(RoundedCornerShape(15.dp))
                    .background(Brush.linearGradient(listOf(Purple, Cyan))),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Movie, contentDescription = null, tint = Color.White)
            }
            Text(title, color = Ink, fontSize = 17.sp, fontWeight = FontWeight.Bold)
            Text(description, color = Color.Gray, fontSize = 12.sp, lineHeight = 18.sp)
        }
    }
}
