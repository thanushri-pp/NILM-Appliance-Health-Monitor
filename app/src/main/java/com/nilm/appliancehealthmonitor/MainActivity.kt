package com.nilm.appliancehealthmonitor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF0B1220)
private val CardColor = Color(0xFF172338)
private val Blue = Color(0xFF60A5FA)
private val Muted = Color(0xFF9AAAC0)
private val Amber = Color(0xFFFBBF24)
private val Green = Color(0xFF4ADE80)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                primary = Blue,
                background = Navy,
                surface = CardColor,
                onBackground = Color.White,
                onSurface = Color.White
            )) {
                NILMApp()
            }
        }
    }
}

@Composable
fun NILMApp() {
    var selectedTab by remember { mutableIntStateOf(0) }
    val names = listOf("Home", "Appliances", "Reports", "Health", "Profile")

    Scaffold(
        containerColor = Navy,
        bottomBar = {
            NavigationBar(containerColor = CardColor) {
                names.forEachIndexed { index, name ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        icon = { Text(listOf("⌂", "▦", "▤", "♡", "●")[index], fontSize = 19.sp) },
                        label = { Text(name, fontSize = 10.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Blue,
                            selectedTextColor = Blue,
                            indicatorColor = Color(0xFF263A55),
                            unselectedIconColor = Muted,
                            unselectedTextColor = Muted
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        when (selectedTab) {
            0 -> HomeScreen(Modifier.padding(innerPadding))
            1 -> AppliancesScreen(Modifier.padding(innerPadding))
            2 -> ReportsScreen(Modifier.padding(innerPadding))
            3 -> HealthScreen(Modifier.padding(innerPadding))
            else -> ProfileScreen(Modifier.padding(innerPadding))
        }
    }
}

@Composable
private fun ScreenFrame(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Navy)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 22.dp),
        verticalArrangement = Arrangement.spacedBy(15.dp),
        content = content
    )
}

@Composable
private fun PageHeader(label: String, title: String, description: String) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(label.uppercase(), color = Blue, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
        Text(title, color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Bold)
        Text(description, color = Muted, fontSize = 13.sp)
    }
}

@Composable
private fun Panel(content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = CardColor)
    ) {
        Column(
            modifier = Modifier.padding(17.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            content = content
        )
    }
}

@Composable
private fun Metric(title: String, value: String, unit: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardColor)
    ) {
        Column(Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, color = Muted, fontSize = 12.sp)
            Row(verticalAlignment = Alignment.Bottom) {
                Text(value, color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.width(4.dp))
                Text(unit, color = Blue, fontSize = 11.sp)
            }
        }
    }
}

@Composable
private fun HomeScreen(modifier: Modifier = Modifier) {
    ScreenFrame(modifier) {
        PageHeader("NILM APPLIANCE HEALTH MONITOR", "Energy overview", "Monitor your home's electricity usage")
        Panel {
            Text("SYSTEM STATUS", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Text("Waiting for sensor data", color = Amber, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
            Text("Connect your IoT device to begin monitoring.", color = Muted, fontSize = 12.sp)
        }
        Text("Live summary", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Metric("Current power", "—", "W", Modifier.weight(1f))
            Metric("Total energy", "—", "kWh", Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Metric("Estimated cost", "—", "₹", Modifier.weight(1f))
            Metric("Active devices", "—", "devices", Modifier.weight(1f))
        }
        Panel {
            Text("Today's consumption", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Text("No energy history available yet.", color = Muted, fontSize = 13.sp)
            Box(Modifier.fillMaxWidth().height(65.dp).background(Color(0xFF1D2B42), RoundedCornerShape(10.dp)), contentAlignment = Alignment.Center) {
                Text("Usage chart will appear when readings arrive", color = Muted, fontSize = 11.sp)
            }
        }
        Panel {
            Text("Appliance insights", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Text("NILM appliance estimates will appear here after model integration.", color = Muted, fontSize = 13.sp)
        }
        Panel {
            Text("Recent health alerts", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Text("No anomaly reports available.", color = Green, fontSize = 13.sp)
        }
        Text("Readings and predictions will come from your project backend.", color = Muted, fontSize = 11.sp)
    }
}

@Composable
private fun AppliancesScreen(modifier: Modifier = Modifier) {
    val devices = listOf("Refrigerator", "Ceiling fan", "Television", "Washing machine", "Air conditioner")
    ScreenFrame(modifier) {
        PageHeader("DEVICE BREAKDOWN", "Appliances", "Estimated appliance-level energy usage")
        devices.forEach { device ->
            Panel {
                Text(device, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                Text("Estimated power: — W", color = Muted, fontSize = 13.sp)
                Text("Awaiting NILM model data", color = Amber, fontSize = 11.sp)
            }
        }
        Text("NILM values are estimates, not direct appliance measurements.", color = Muted, fontSize = 11.sp)
    }
}

@Composable
private fun ReportsScreen(modifier: Modifier = Modifier) {
    var period by remember { mutableStateOf("Daily") }
    ScreenFrame(modifier) {
        PageHeader("ENERGY ANALYTICS", "Reports", "Understand your electricity usage")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Daily", "Weekly", "Monthly").forEach { choice ->
                FilterChip(
                    selected = period == choice,
                    onClick = { period = choice },
                    label = { Text(choice) }
                )
            }
        }
        Panel {
            Text("$period consumption", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Text("— kWh", color = Blue, fontSize = 30.sp, fontWeight = FontWeight.Bold)
            Text("No historical readings available.", color = Muted, fontSize = 12.sp)
        }
        Panel {
            Text("Estimated electricity cost", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Text("₹ —", color = Blue, fontSize = 25.sp, fontWeight = FontWeight.Bold)
            Text("Configure your tariff in Profile after data integration.", color = Muted, fontSize = 12.sp)
        }
        Panel {
            Text("Appliance comparison", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Text("Comparison will appear when NILM results are available.", color = Muted, fontSize = 12.sp)
        }
    }
}

@Composable
private fun HealthScreen(modifier: Modifier = Modifier) {
    ScreenFrame(modifier) {
        PageHeader("PREDICTIVE MONITORING", "Appliance health", "Identify unusual operating patterns")
        Panel {
            Text("Health analysis unavailable", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            Text("Waiting for anomaly detection results.", color = Amber, fontSize = 12.sp)
        }
        listOf(
            "Unusual power consumption",
            "Longer-than-usual operating duration",
            "Repeated abnormal behaviour",
            "Historical anomaly events"
        ).forEach { item ->
            Panel { Text("•  $item", color = Color.White, fontSize = 14.sp) }
        }
        Text("An anomaly is a warning to inspect an appliance, not proof of a fault.", color = Muted, fontSize = 11.sp)
    }
}

@Composable
private fun ProfileScreen(modifier: Modifier = Modifier) {
    var tariff by remember { mutableStateOf("") }
    var alertsEnabled by remember { mutableStateOf(true) }
    ScreenFrame(modifier) {
        PageHeader("YOUR ACCOUNT", "Profile & settings", "Manage monitoring preferences")
        Panel {
            Text("Monitoring device", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Text("Not connected", color = Amber, fontSize = 13.sp)
            Text("ESP32 connection status will appear after backend integration.", color = Muted, fontSize = 12.sp)
        }
        Panel {
            Text("Electricity tariff", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            OutlinedTextField(
                value = tariff,
                onValueChange = { input -> tariff = input.filter { it.isDigit() || it == '.' } },
                label = { Text("Rate per kWh (₹)") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Text("Local prototype setting; saving to the backend comes later.", color = Muted, fontSize = 11.sp)
        }
        Panel {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Column(Modifier.weight(1f)) {
                    Text("Notifications", color = Color.White, fontWeight = FontWeight.SemiBold)
                    Text("Appliance health alerts", color = Muted, fontSize = 12.sp)
                }
                Switch(checked = alertsEnabled, onCheckedChange = { alertsEnabled = it })
            }
        }
        Panel {
            Text("NILM Appliance Health Monitor", color = Color.White, fontWeight = FontWeight.Bold)
            Text("Version 1.0 • Android prototype", color = Muted, fontSize = 12.sp)
        }
    }
}
