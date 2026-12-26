package com.bharat.downloader

import android.app.DownloadManager
import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class MediaItem(val title: String, val category: String, val description: String, val url: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { BharatDownloaderApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BharatDownloaderApp() {
    val context = LocalContext.current
    val categories = listOf("All", "Videos", "Songs", "Movies")
    var selected by remember { mutableStateOf("All") }
    var query by remember { mutableStateOf("") }

    // Demo entries use Google's openly provided sample media files.
    // Replace these with media you own or are licensed to distribute.
    val library = listOf(
        MediaItem("Sample Big Buck Bunny", "Videos", "Open sample video for testing",
            "https://storage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4"),
        MediaItem("Sample For Bigger Joyrides", "Videos", "Open sample video for testing",
            "https://storage.googleapis.com/gtv-videos-bucket/sample/ForBiggerJoyrides.mp4"),
        MediaItem("Sample video file", "Movies", "Demo entry — replace with licensed movie content",
            "https://storage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4"),
        MediaItem("Sample audio", "Songs", "Demo audio entry — replace with licensed music",
            "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3")
    )

    val shown = library.filter {
        (selected == "All" || it.category == selected) &&
        (it.title.contains(query, ignoreCase = true) || it.description.contains(query, ignoreCase = true))
    }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = androidx.compose.ui.graphics.Color(0xFF7C4DFF),
        secondary = androidx.compose.ui.graphics.Color(0xFF00C2A8),
        background = androidx.compose.ui.graphics.Color(0xFF101116),
        surface = androidx.compose.ui.graphics.Color(0xFF1B1D26)
    )) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text("BHARAT DOWNLOADER", fontWeight = FontWeight.ExtraBold, fontSize = 19.sp)
                            Text("Your online media library", fontSize = 11.sp)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                )
            }
        ) { padding ->
            Column(
                Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp)
            ) {
                Spacer(Modifier.height(14.dp))
                OutlinedTextField(
                    value = query, onValueChange = { query = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Search videos, songs and movies") },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp)
                )
                Spacer(Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    categories.forEach { category ->
                        FilterChip(
                            selected = selected == category,
                            onClick = { selected = category },
                            label = { Text(category) }
                        )
                    }
                }
                Spacer(Modifier.height(10.dp))
                Text("ONLINE LIBRARY", fontWeight = FontWeight.Bold, fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.secondary)
                Text("Demo catalogue • Add your licensed content feed to publish your library.",
                    fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(8.dp))
                if (shown.isEmpty()) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("No media found. Try another search.")
                    }
                } else {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(shown) { item ->
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                            ) {
                                Column(Modifier.padding(14.dp)) {
                                    Text(item.category.uppercase(), color = MaterialTheme.colorScheme.secondary,
                                        fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                    Spacer(Modifier.height(4.dp))
                                    Text(item.title, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                                    Text(item.description, fontSize = 12.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Spacer(Modifier.height(12.dp))
                                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                        Button(onClick = { openMedia(context, item) }) {
                                            Text(if (item.category == "Songs") "Play" else "Watch")
                                        }
                                        OutlinedButton(onClick = { downloadMedia(context, item) }) {
                                            Text("Download")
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
}

private fun openMedia(context: Context, item: MediaItem) {
    try {
        val intent = android.content.Intent(android.content.Intent.ACTION_VIEW).apply {
            setDataAndType(Uri.parse(item.url), if (item.category == "Songs") "audio/*" else "video/*")
            addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    } catch (_: Exception) {
        Toast.makeText(context, "Could not open this media link.", Toast.LENGTH_LONG).show()
    }
}

private fun downloadMedia(context: Context, item: MediaItem) {
    try {
        val request = DownloadManager.Request(Uri.parse(item.url))
            .setTitle(item.title)
            .setDescription("Bharat Downloader")
            .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
            .setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, safeName(item.title) + fileExtension(item.url))
            .setAllowedOverMetered(true)
            .setAllowedOverRoaming(false)
        val manager = context.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
        manager.enqueue(request)
        Toast.makeText(context, "Download started. Check Downloads.", Toast.LENGTH_LONG).show()
    } catch (_: Exception) {
        Toast.makeText(context, "Download could not be started.", Toast.LENGTH_LONG).show()
    }
}

private fun safeName(value: String) = value.replace(Regex("[^A-Za-z0-9._-]"), "_")
private fun fileExtension(url: String): String {
    val path = Uri.parse(url).lastPathSegment ?: return ".media"
    val ext = path.substringAfterLast('.', "")
    return if (ext.matches(Regex("[A-Za-z0-9]{2,5}"))) ".$ext" else ".media"
}
