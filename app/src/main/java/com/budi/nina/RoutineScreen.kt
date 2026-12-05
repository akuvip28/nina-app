package com.budi.nina

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private data class Routine(val time: String, val title: String, val desc: String)

@Composable
fun RoutineScreen() {
    val items = listOf(
        Routine("03:00 WIB", "Quest make.fun", "Quest harian make.fun, gratis saja"),
        Routine("04:00 WIB", "SlayLands lalu Oil Voyage", "Lewat Telegram, gratis saja, satu per satu"),
        Routine("06:00 WIB", "Sweep make.fun", "Penyapuan bounty make.fun harian"),
        Routine("07:40 WIB", "Check-in Raflux", "Check-in harian otomatis")
    )
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Rutinitas", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text(
            "Pengingat harian (tampilan jam saja, belum ada notifikasi)",
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray
        )
        items.forEach { routine ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(routine.time, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = NinaPink)
                    Text(routine.title, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                    Text(routine.desc, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                }
            }
        }
    }
}
