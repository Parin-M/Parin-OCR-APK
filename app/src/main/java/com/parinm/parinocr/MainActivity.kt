package com.parinm.parinocr

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Paper = Color(0xFFF7F7F5)
private val Ink = Color(0xFF171717)
private val Red = Color(0xFFE53935)
private val Rule = Color(0xFFDDDDDD)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ParinOcrApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ParinOcrApp() {
    val context = LocalContext.current
    var page by remember { mutableStateOf("home") }
    var output by remember { mutableStateOf("") }
    var appLanguage by remember { mutableStateOf("فارسی") }
    var ocrLanguage by remember { mutableStateOf("Auto") }
    var theme by remember { mutableStateOf("System") }
    var autoCopy by remember { mutableStateOf(false) }
    var history by remember { mutableStateOf(true) }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            Toast.makeText(context, "Image selected. OCR model integration is pending.", Toast.LENGTH_LONG).show()
            page = "editor"
        }
    }
    MaterialTheme(colorScheme = lightColorScheme(primary = Red, background = Paper, surface = Paper, onSurface = Ink)) {
        Scaffold(containerColor = Paper, topBar = {
            TopAppBar(title = { Text("PARIN—OCR", fontWeight = FontWeight.Black, letterSpacing = 1.5.sp) },
                actions = { TextButton(onClick = { page = "settings" }) { Text("SETTINGS", color = Ink) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Paper))
        }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).padding(horizontal = 24.dp).verticalScroll(rememberScrollState())) {
                Spacer(Modifier.height(24.dp))
                Text(when(page) { "settings" -> "SETTINGS"; "about" -> "ABOUT"; "editor" -> "TEXT EDITOR"; else -> "OFFLINE TEXT\nRECOGNITION" },
                    fontSize = 34.sp, lineHeight = 38.sp, fontWeight = FontWeight.Black, color = Ink)
                Spacer(Modifier.height(12.dp))
                Box(Modifier.fillMaxWidth().height(4.dp).background(Red))
                Spacer(Modifier.height(20.dp))
                when(page) {
                    "settings" -> {
                        Label("APP LANGUAGE")
                        Row { listOf("فارسی", "English").forEach { FilterChip(selected = appLanguage == it, onClick = { appLanguage = it }, label = { Text(it) }); Spacer(Modifier.width(8.dp)) } }
                        Label("OCR LANGUAGE")
                        Row { listOf("Auto", "فارسی", "English").forEach { FilterChip(selected = ocrLanguage == it, onClick = { ocrLanguage = it }, label = { Text(it) }); Spacer(Modifier.width(6.dp)) } }
                        Label("THEME")
                        Row { listOf("System", "Light", "Dark").forEach { FilterChip(selected = theme == it, onClick = { theme = it }, label = { Text(it) }); Spacer(Modifier.width(6.dp)) } }
                        Divider(color = Rule)
                        SwitchRow("Auto copy after recognition", autoCopy) { autoCopy = it }
                        SwitchRow("Save local history", history) { history = it }
                        Text("Some settings are UI placeholders until their services are implemented.", color = Color.Gray, fontSize = 12.sp)
                        OutlinedButton(onClick = { page = "home" }, modifier = Modifier.fillMaxWidth()) { Text("BACK") }
                    }
                    "about" -> {
                        Text("Parin-OCR", fontSize = 25.sp, fontWeight = FontWeight.Bold)
                        Text("Persian & English Offline OCR")
                        Spacer(Modifier.height(20.dp))
                        Text("Developed by", color = Color.Gray)
                        Text("پَرین مشعلچیان", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text("Parin Mashalchian")
                        Spacer(Modifier.height(16.dp))
                        Text("GNU General Public License v3.0")
                        Text("© 2027 Parin Mashalchian")
                        Text("github.com/Parin-M/Parin-OCR-APK", color = Red)
                        OutlinedButton(onClick = { page = "home" }, modifier = Modifier.fillMaxWidth()) { Text("BACK") }
                    }
                    "editor" -> {
                        Text("OCR output • " + ocrLanguage, color = Color.Gray, fontSize = 13.sp)
                        Spacer(Modifier.height(10.dp))
                        OutlinedTextField(value = output, onValueChange = { output = it }, modifier = Modifier.fillMaxWidth().heightIn(min = 220.dp), minLines = 8, placeholder = { Text("Extracted text appears here. Edit it freely.") })
                        Spacer(Modifier.height(10.dp))
                        Text(output.length.toString() + " characters", color = Color.Gray, fontSize = 12.sp)
                        Button(onClick = {
                            val cb = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                            cb.setPrimaryClip(ClipData.newPlainText("Parin-OCR", output))
                            Toast.makeText(context, "Text copied", Toast.LENGTH_SHORT).show()
                        }, modifier = Modifier.fillMaxWidth()) { Text("COPY TEXT") }
                        OutlinedButton(onClick = { output = "" }, modifier = Modifier.fillMaxWidth()) { Text("CLEAR TEXT") }
                        OutlinedButton(onClick = { page = "home" }, modifier = Modifier.fillMaxWidth()) { Text("HOME") }
                    }
                    else -> {
                        Text("PERSIAN + ENGLISH  /  ON-DEVICE  /  PRIVATE", color = Color.Gray, fontSize = 11.sp, letterSpacing = 1.sp)
                        Spacer(Modifier.height(24.dp))
                        Button(onClick = { picker.launch("image/*") }, modifier = Modifier.fillMaxWidth().height(58.dp)) { Text("CHOOSE IMAGE", fontWeight = FontWeight.Bold) }
                        Spacer(Modifier.height(10.dp))
                        OutlinedButton(onClick = { Toast.makeText(context, "Camera capture will be implemented with OCR.", Toast.LENGTH_SHORT).show() }, modifier = Modifier.fillMaxWidth().height(54.dp)) { Text("OPEN CAMERA") }
                        Spacer(Modifier.height(30.dp))
                        Divider(color = Rule)
                        Spacer(Modifier.height(14.dp))
                        Text("01  /  PERSIAN OCR", fontWeight = FontWeight.Bold)
                        Text("Ketab OCR integration pending")
                        Spacer(Modifier.height(12.dp))
                        Text("02  /  ENGLISH OCR", fontWeight = FontWeight.Bold)
                        Text("PaddleOCR mobile integration pending")
                        TextButton(onClick = { page = "about" }) { Text("ABOUT PARIN-OCR", color = Ink) }
                    }
                }
                Spacer(Modifier.height(30.dp))
                Text("PARIN-OCR  /  ANDROID", color = Color.Gray, fontSize = 10.sp, modifier = Modifier.align(Alignment.CenterHorizontally))
                Spacer(Modifier.height(18.dp))
            }
        }
    }
}

@Composable private fun Label(s: String) {
    Spacer(Modifier.height(18.dp)); Text(s, color = Red, fontSize = 11.sp, fontWeight = FontWeight.Bold); Spacer(Modifier.height(8.dp))
}
@Composable private fun SwitchRow(label: String, checked: Boolean, change: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) { Text(label, Modifier.weight(1f)); Switch(checked = checked, onCheckedChange = change) }
}
