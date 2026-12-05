package com.budi.nina

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun MiningScreen() {
    var showSummary by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Mining", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text(
            "Data terakhir 5 Des 2026 20:20 WIB \u2014 perlu koneksi VM untuk update live",
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray
        )
        Button(
            onClick = { showSummary = true },
            colors = ButtonDefaults.buttonColors(containerColor = NinaPink)
        ) {
            Text("Cek Sawit")
        }
        MiningCard(title = "NONO \u2014 Solo Mining", status = "JALAN", statusColor = Color(0xFF2E7D32)) {
            InfoRow("Node", "nonod (Nocturne Genesis)")
            InfoRow("Thread mining", "2 thread")
            InfoRow("Kecepatan", "~277 H/s")
            InfoRow("Difficulty", "46.432")
            InfoRow("Blok ditemukan", "491 blok")
            InfoRow("Total NONO", "18.665,21 NONO")
            InfoRow("Unlocked", "17.753,12 NONO")
            InfoRow(
                "Dompet (publik)",
                "NK58TW56vr4VnjPvPtP775YJVhe8cd5rEPBjMu4jJ8nQM7jdZQyVRDy1D4jiS19d8zL4ni4JhW8qgBjKTCuQDwwx8kY6jsY"
            )
        }
        MiningCard(title = "XMZ \u2014 Pool Monero", status = "MATI", statusColor = Color(0xFFC62828)) {
            InfoRow("Status", "MATI atas perintah Budi")
            InfoRow("Keterangan", "Menunggu kata \"start\" dari Budi untuk nyala lagi")
        }
    }
    if (showSummary) {
        AlertDialog(
            onDismissRequest = { showSummary = false },
            title = { Text("Ringkasan Cek Sawit") },
            text = {
                Text(
                    "NONO jalan (2 thread, ~277 H/s, difficulty 46.432). " +
                        "491 blok ditemukan, total 18.665,21 NONO, " +
                        "unlocked 17.753,12 NONO. XMZ MATI, menunggu kata \"start\".\n\n" +
                        "Data snapshot 5 Des 2026 20:20 WIB \u2014 bukan data live."
                )
            },
            confirmButton = {
                TextButton(onClick = { showSummary = false }) { Text("Tutup") }
            }
        )
    }
}

@Composable
private fun MiningCard(
    title: String,
    status: String,
    statusColor: Color,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(status, color = statusColor, fontWeight = FontWeight.Bold)
            }
            content()
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp)
    ) {
        Text(label, style = MaterialTheme.typography.labelMedium, color = Color.Gray)
        Text(value, style = MaterialTheme.typography.bodyMedium)
    }
}
