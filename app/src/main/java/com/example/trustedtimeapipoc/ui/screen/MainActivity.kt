package com.example.trustedtimeapipoc.ui.screen

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.trustedtimeapipoc.TrustTimeApiApp
import com.example.trustedtimeapipoc.ui.theme.TrustedTimeAPIPocTheme

val _TAG: String? = MainActivity::class.java.simpleName

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TrustedTimeAPIPocTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    //Button
    Button(
        onClick = {
            // Handle button click
            val date: String = TrustTimeApiApp.trustedTimeClient
                ?.computeCurrentUnixEpochMillis().toString()
            Log.i(_TAG, "date: $date")
        },
        modifier = modifier
            .padding(16.dp)
            .fillMaxSize()
    ) {
        Text(text = "Click Me")
    }
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TrustedTimeAPIPocTheme {
        Greeting("Android")
    }
}