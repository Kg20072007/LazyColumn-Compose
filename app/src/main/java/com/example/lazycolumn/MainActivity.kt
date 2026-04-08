package com.example.lazycolumn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lazycolumn.ui.theme.LazycolumnTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LazycolumnTheme {
                MyApp()
            }
        }
    }
}

@Composable
fun MyApp() {
    Surface(color = MaterialTheme.colorScheme.background) {
        GreetingList()
    }
}

@Composable
fun GreetingList() {
    LazyColumn {
        items((1..100).toList()) { number ->
            Greeting(name = "Android $number")
        }
    }
}

@Composable
fun Greeting(name: String) {
    var expanded by remember { mutableStateOf(false) }

    Surface(
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(8.dp)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {

            Row(modifier = Modifier.fillMaxWidth()) {

                Column(modifier = Modifier.weight(1f)) {
                    Text(text = "Hello")
                    Text(text = name)
                }

                Button(onClick = { expanded = !expanded }) {
                    Text(if (expanded) "Mostrar menos" else "Mostrar más")
                }
            }

            if (expanded) {
                Text(
                    text = ("Jetpack Compose es increíble. ").repeat(4),
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}