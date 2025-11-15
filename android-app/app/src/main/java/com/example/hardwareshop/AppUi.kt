package com.example.hardwareshop

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AppRoot() {
    Scaffold(topBar = { TopAppBar(title = { Text("Krishna Hardware and Paints") }) }) { padding ->
        Column(modifier = Modifier.padding(16.dp).padding(padding)) {
            Text("Welcome to Krishna Hardware and Paints", style = MaterialTheme.typography.h6)
            Spacer(modifier = Modifier.height(12.dp))
            Button(onClick = { /* open POS */ }) { Text("Open POS") }
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = { /* open Voice Screen */ }) { Text("Voice Search") }
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = { /* open Image Screen */ }) { Text("Image Search") }
        }
    }
}
