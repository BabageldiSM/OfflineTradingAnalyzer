package com.offlinetrading.analyzer

import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { TradingHome() } }
    }

    @Composable
    private fun TradingHome() {
        var bitmap by remember { mutableStateOf<android.graphics.Bitmap?>(null) }
        var market by remember { mutableStateOf("OTC") }
        var timeframe by remember { mutableStateOf("1M") }
        var result by remember { mutableStateOf("Grafik suratyny saýlaň.") }
        var loading by remember { mutableStateOf(false) }
        val scope = rememberCoroutineScope()

        val imagePicker = rememberLauncherForActivityResult(
            contract = ActivityResultContracts.GetContent()
        ) { uri: Uri? ->
            if (uri != null) {
                try {
                    val decoded = contentResolver.openInputStream(uri)?.use {
                        BitmapFactory.decodeStream(it)
                    }
                    bitmap = decoded
                    result = if (decoded != null) {
                        "Surat ýüklenildi. Analiz etmäge taýýar."
                    } else {
                        "Suraty okap bolmady. Başga surat saýlaň."
                    }
                } catch (e: Exception) {
                    bitmap = null
                    result = "Surat ýüklenende säwlik: ${e.message ?: "näbelli säwlik"}"
                }
            }
        }

        Column(
            modifier = Modifier.fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("OFFLINE AI TRADING", style = MaterialTheme.typography.headlineSmall)
            Text("Analyzer • ilkinji gurluş", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(18.dp))

            Button(
                onClick = { imagePicker.launch("image/*") },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Grafik suratyny saýla") }

            Spacer(Modifier.height(12.dp))
            bitmap?.let { image ->
                Image(
                    bitmap = image.asImageBitmap(),
                    contentDescription = "Saýlanan trading grafigi",
                    modifier = Modifier.fillMaxWidth().heightIn(max = 320.dp)
                )
            }

            Spacer(Modifier.height(18.dp))
            Text("Bazar görnüşi", style = MaterialTheme.typography.titleMedium)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                FilterChip(
                    selected = market == "OTC",
                    onClick = { market = "OTC" },
                    label = { Text("OTC") }
                )
                FilterChip(
                    selected = market == "REAL",
                    onClick = { market = "REAL" },
                    label = { Text("REAL") }
                )
            }

            Spacer(Modifier.height(10.dp))
            Text("Timeframe", style = MaterialTheme.typography.titleMedium)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("1M", "5M", "15M").forEach { tf ->
                    FilterChip(
                        selected = timeframe == tf,
                        onClick = { timeframe = tf },
                        label = { Text(tf) }
                    )
                }
            }

            Spacer(Modifier.height(18.dp))
            Button(
                enabled = bitmap != null && !loading,
                onClick = {
                    val selected = bitmap ?: return@Button
                    scope.launch {
                        loading = true
                        result = withContext(Dispatchers.Default) {
                            TradingAnalyzer.inspectImage(selected, market, timeframe)
                        }
                        loading = false
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (loading) "Barlanýar..." else "GRAFIGI BARLA")
            }

            Spacer(Modifier.height(16.dp))
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text("BARLAG NETIJESI", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(8.dp))
                    Text(result)
                }
            }

            Spacer(Modifier.height(12.dp))
            Text(
                "Bellik: bu başlangyç wersiýa diňe suratyň ýüklenişini we parametrleri barlaýar. Ol entek AI çaklamasy ýa-da söwda signaly däl.",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
