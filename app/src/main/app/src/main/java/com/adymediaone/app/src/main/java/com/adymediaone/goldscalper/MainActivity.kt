
package com.adymediaone.goldscalper

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Dark = Color(0xFF101319)
private val Gold = Color(0xFFFFC857)
private val Panel = Color(0xFF1C222C)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Dashboard()
            }
        }
    }
}

@Composable
fun Dashboard() {
    var risk by remember { mutableFloatStateOf(1f) }
    var armed by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Dark)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Text(
            "ADY GOLD SCALPER",
            color = Gold,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold
        )

        Text("XAUUSDm  •  EXNESS", color = Color.LightGray)

        Card(colors = CardDefaults.cardColors(containerColor = Panel)) {
            Column(Modifier.padding(18.dp)) {
                Text("CONNECTION STATUS", color = Gold)
                Text("MT5: NOT CONNECTED", color = Color.White)
                Text("Market feed: Not connected", color = Color.Gray)
            }
        }

        Card(colors = CardDefaults.cardColors(containerColor = Panel)) {
            Column(Modifier.padding(18.dp)) {
                Text("TRADING MODE", color = Gold)
                Text("DEMO / SIMULATION ONLY", color = Color.White)
                Text("No real orders are being placed.", color = Color.Gray)
            }
        }

        Card(colors = CardDefaults.cardColors(containerColor = Panel)) {
            Column(Modifier.padding(18.dp)) {
                Text("RISK PREVIEW", color = Gold)
                Text("${risk.toInt()}% (illustrative)", color = Color.White)
                Slider(
                    value = risk,
                    onValueChange = { risk = it },
                    valueRange = 1f..5f
                )
            }
        }

        Button(
            onClick = { armed = !armed },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (armed) Color(0xFF9B3434) else Gold,
                contentColor = Color.Black
            )
        ) {
            Text(if (armed) "STOP PREVIEW" else "ARM PREVIEW")
        }

        Text(
            if (armed) "Preview armed — no trades will execute."
            else "Preview stopped.",
            color = Color.White
        )

        Spacer(Modifier.weight(1f))

        Text(
            "ADY MEDIA ONE • VERSION 1.0",
            color = Color.Gray,
            fontSize = 12.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}
