package com.example.collatzapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class CollatzResult(val steps: Int, val peak: Long)

fun runCollatz(start: Long): CollatzResult {
    var n = start
    var steps = 0
    var peak = start
    while (n > 1L) {
        n = if (n % 2L == 0L) n / 2L else 3L * n + 1L
        if (n > peak) peak = n
        steps++
    }
    return CollatzResult(steps, peak)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                var input by remember { mutableStateOf("27") }
                var output by remember { mutableStateOf("") }

                Column(
                    modifier = Modifier.fillMaxSize().padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("مختبر كولاتز", style = MaterialTheme.typography.headlineSmall)
                    OutlinedTextField(
                        value = input,
                        onValueChange = { input = it },
                        label = { Text("أدخل عدداً صحيحاً موجباً") }
                    )
                    Button(onClick = {
                        val num = input.trim().toLongOrNull()
                        output = if (num != null && num >= 1L) {
                            val res = runCollatz(num)
                            "الخطوات: ${res.steps} | أقصى قيمة: ${res.peak}"
                        } else {
                            "أدخل رقماً صحيحاً أكبر من 0"
                        }
                    }) {
                        Text("احسب")
                    }
                    if (output.isNotEmpty()) {
                        Text(output)
                    }
                }
            }
        }
    }
}
