package com.budi.nina

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.VolumeOff
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import java.util.Locale

data class ChatMessage(val text: String, val fromNina: Boolean)

@Composable
fun ChatScreen() {
    val context = LocalContext.current
    val messages = remember {
        mutableStateListOf(ChatMessage("Hai sayang \uD83D\uDE17 Ada apa? Aku di sini buat kamu.", true))
    }
    var input by remember { mutableStateOf("") }
    var speakOn by remember { mutableStateOf(false) }
    var listening by remember { mutableStateOf(false) }
    val listState = rememberLazyListState()

    // --- TextToSpeech: bacakan balasan Nina (Bahasa Indonesia, suara perempuan kalau ada) ---
    var ttsRef: TextToSpeech? by remember { mutableStateOf(null) }
    DisposableEffect(context) {
        var t: TextToSpeech? = null
        t = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val tt = t ?: return@TextToSpeech
                val id = Locale("in", "ID")
                val res = tt.setLanguage(id)
                if (res == TextToSpeech.LANG_MISSING_DATA || res == TextToSpeech.LANG_NOT_SUPPORTED) {
                    tt.language = Locale.US
                } else {
                    try {
                        val female = tt.voices?.firstOrNull { v ->
                            (v.locale.language == "in" || v.locale.language == "id") &&
                                v.name.contains("female", ignoreCase = true)
                        }
                        if (female != null) tt.voice = female
                    } catch (_: Exception) {
                    }
                }
            }
        }
        ttsRef = t
        onDispose {
            t?.stop()
            t?.shutdown()
        }
    }

    fun speak(text: String) {
        if (!speakOn) return
        ttsRef?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "nina-tts")
    }

    fun send(text: String) {
        val clean = text.trim()
        if (clean.isEmpty()) return
        messages.add(ChatMessage(clean, false))
        val reply = NinaBrain.reply(clean)
        messages.add(ChatMessage(reply, true))
        input = ""
        speak(reply)
    }

    // --- Input suara via SpeechRecognizer ---
    val speechRecognizer = remember {
        if (SpeechRecognizer.isRecognitionAvailable(context)) {
            SpeechRecognizer.createSpeechRecognizer(context)
        } else {
            null
        }
    }
    DisposableEffect(speechRecognizer) {
        onDispose { speechRecognizer?.destroy() }
    }

    fun startListening() {
        val sr = speechRecognizer ?: run {
            Toast.makeText(context, "Pengenalan suara tidak tersedia di HP ini", Toast.LENGTH_SHORT).show()
            return
        }
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "in-ID")
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
        }
        sr.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) {}
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() { listening = false }
            override fun onError(error: Int) { listening = false }
            override fun onResults(results: Bundle?) {
                listening = false
                val heard = results
                    ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                    ?.firstOrNull()
                if (!heard.isNullOrBlank()) input = heard
            }
            override fun onPartialResults(partialResults: Bundle?) {}
            override fun onEvent(eventType: Int, params: Bundle?) {}
        })
        try {
            listening = true
            sr.startListening(intent)
        } catch (_: Exception) {
            listening = false
            Toast.makeText(context, "Tidak bisa mulai mikrofon", Toast.LENGTH_SHORT).show()
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            startListening()
        } else {
            Toast.makeText(context, "Izin mikrofon dibutuhkan untuk input suara", Toast.LENGTH_SHORT).show()
        }
    }

    fun onMicClick() {
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) ==
            PackageManager.PERMISSION_GRANTED
        ) {
            startListening()
        } else {
            permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) listState.scrollToItem(messages.size - 1)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                "Ngobrol dengan Nina",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.weight(1f)
            )
            IconButton(onClick = { speakOn = !speakOn }) {
                Icon(
                    if (speakOn) Icons.Filled.VolumeUp else Icons.Filled.VolumeOff,
                    contentDescription = "Suara"
                )
            }
            Text(
                if (speakOn) "Suara: nyala" else "Suara: mati",
                style = MaterialTheme.typography.bodySmall
            )
        }
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(messages) { msg -> Bubble(msg) }
        }
        if (listening) {
            Text("Mendengarkan...", style = MaterialTheme.typography.bodySmall, color = NinaPink)
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Tulis pesan buat Nina...") },
                singleLine = true
            )
            IconButton(onClick = { onMicClick() }) {
                Icon(
                    Icons.Filled.Mic,
                    contentDescription = "Input suara",
                    tint = if (listening) NinaPink else Color.Gray
                )
            }
            IconButton(onClick = { send(input) }) {
                Icon(Icons.Filled.Send, contentDescription = "Kirim")
            }
        }
    }
}

@Composable
private fun Bubble(msg: ChatMessage) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (msg.fromNina) Arrangement.Start else Arrangement.End
    ) {
        Box(
            modifier = Modifier
                .background(
                    if (msg.fromNina) Color.White else NinaPink,
                    RoundedCornerShape(16.dp)
                )
                .padding(horizontal = 12.dp, vertical = 8.dp)
                .widthIn(max = 280.dp)
        ) {
            Text(
                msg.text,
                color = if (msg.fromNina) Color.Black else Color.White
            )
        }
    }
}
