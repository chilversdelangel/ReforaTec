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
import androidx.compose.material3.ButtonDefaults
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
import kotlinx.coroutines.coroutineScope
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
            .padding(top = 100.dp, start = 32.dp, end = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Corutinas",
            style = MaterialTheme.typography.headlineLarge.copy(fontSize = 40.sp),
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .align(Alignment.Start)
                .padding(bottom = 64.dp)
        )

        FileStatus(name = "File1", time = file1Time)
        Spacer(modifier = Modifier.height(48.dp))
        FileStatus(name = "File2", time = file2Time)

        Spacer(modifier = Modifier.height(64.dp))
        
        HorizontalDivider(modifier = Modifier.padding(horizontal = 48.dp), thickness = 2.dp, color = Color.Black)
        Text(
            text = "Tiempo Total: $totalTime",
            style = MaterialTheme.typography.headlineSmall.copy(fontSize = 28.sp),
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 12.dp)
        )
        HorizontalDivider(modifier = Modifier.padding(horizontal = 48.dp), thickness = 2.dp, color = Color.Black)

        Spacer(modifier = Modifier.height(80.dp))

        Button(
            onClick = {
                file1Time = "0ms"
                file2Time = "0ms"
                totalTime = "0ms"
                
                // Explicación de la práctica: Aquí se lanzan dos corrutinas concurrentes.
                // El tiempo total es aproximadamente el del archivo más lento (3000ms),
                // no la suma de ambos (5000ms).
                scope.launch {
                    val time = measureTimeMillis {
                        coroutineScope {
                            val download1 = async { downloadFile(2002) }
                            val download2 = async { downloadFile(3001) }
                            
                            file1Time = "${download1.await()}ms"
                            file2Time = "${download2.await()}ms"
                        }
                    }
                    totalTime = "${time}ms"
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6750A4)),
            modifier = Modifier.padding(horizontal = 32.dp, vertical = 8.dp)
        ) {
            Text(text = "Iniciar Descargas", modifier = Modifier.padding(8.dp), fontSize = 18.sp)
        }
    }
}

/**
 * Función que simula la descarga de un archivo.
 * Demuestra el uso de funciones suspendidas en corrutinas.
 */
suspend fun downloadFile(duration: Long): Long {
    return measureTimeMillis {
        delay(duration)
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
