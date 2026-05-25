package com.itcm.reforaTec.ui

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.system.measureTimeMillis

@Composable
fun CoroutinesScreen() {
    val scope = rememberCoroutineScope()
    var file1Time by remember { mutableStateOf("0ms") }
    var file2Time by remember { mutableStateOf("0ms") }
    var totalTime by remember { mutableStateOf("0ms") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Corutinas",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .align(Alignment.Start)
                .padding(bottom = 32.dp)
        )

        FileStatus(name = "File1", time = file1Time)
        Spacer(modifier = Modifier.height(24.dp))
        FileStatus(name = "File2", time = file2Time)

        Spacer(modifier = Modifier.height(32.dp))
        HorizontalDivider(modifier = Modifier.padding(horizontal = 48.dp), thickness = 2.dp, color = Color.Black)
        Text(
            text = "Tiempo Total: $totalTime",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 8.dp)
        )
        HorizontalDivider(modifier = Modifier.padding(horizontal = 48.dp), thickness = 2.dp, color = Color.Black)

        Spacer(modifier = Modifier.height(64.dp))

        Button(
            onClick = {
                scope.launch {
                    val time = measureTimeMillis {
                        val deferred1 = async {
                            val t = measureTimeMillis { delay(2000) }
                            file1Time = "${t}ms"
                        }
                        val deferred2 = async {
                            val t = measureTimeMillis { delay(3000) }
                            file2Time = "${t}ms"
                        }
                        deferred1.await()
                        deferred2.await()
                    }
                    totalTime = "${time}ms"
                }
            }
        ) {
            Text(text = "Iniciar Descargas")
        }
    }
}

@Composable
fun FileStatus(name: String, time: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(80.dp)
                .border(2.dp, Color.Black, CircleShape)
        )
        Text(
            text = "$name: $time",
            style = MaterialTheme.typography.bodyLarge.copy(fontSize = 20.sp),
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}
