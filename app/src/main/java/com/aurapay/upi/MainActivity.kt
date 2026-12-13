package com.aurapay.upi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.Cable
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocalGasStation
import androidx.compose.material.icons.outlined.LocalOffer
import androidx.compose.material.icons.outlined.NotificationsNone
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.QrCodeScanner
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.Send
import androidx.compose.material.icons.outlined.Smartphone
import androidx.compose.material.icons.outlined.Tv
import androidx.compose.material.icons.outlined.WaterDrop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

private val Purple = Color(0xFF7138D8)
private val DeepPurple = Color(0xFF321064)
private val Ink = Color(0xFF211A2D)
private val Muted = Color(0xFF82798F)
private val Page = Color(0xFFF8F6FC)
private val Lavender = Color(0xFFF0E9FC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AuraPayApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuraPayApp() {
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val demoMessage: (String) -> Unit = { label ->
        scope.launch { snackbar.showSnackbar("$label — demo preview only") }
    }

    MaterialTheme {
        Scaffold(
            containerColor = Page,
            snackbarHost = { SnackbarHost(snackbar) },
            topBar = {
                TopAppBar(
                    title = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            AuraMark(Modifier.size(38.dp))
                            Spacer(Modifier.width(10.dp))
                            Column {
                                Text("AuraPay", fontWeight = FontWeight.ExtraBold, fontSize = 21.sp, color = Ink)
                                Text("PAYMENTS, MADE SIMPLE", fontSize = 9.sp, letterSpacing = 1.3.sp, color = Muted)
                            }
                        }
                    },
                    actions = {
                        Surface(
                            modifier = Modifier.padding(end = 14.dp).size(42.dp).clickable { demoMessage("Notifications") },
                            shape = CircleShape,
                            color = Color.White
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.Outlined.NotificationsNone, contentDescription = "Notifications", tint = DeepPurple)
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Page)
                )
            },
            bottomBar = {
                NavigationBar(containerColor = Color.White, tonalElevation = 8.dp) {
                    NavigationBarItem(selected = true, onClick = { demoMessage("Home") }, icon = { Icon(Icons.Outlined.Home, null) }, label = { Text("Home") })
                    NavigationBarItem(selected = false, onClick = { demoMessage("History") }, icon = { Icon(Icons.Outlined.History, null) }, label = { Text("History") })
                    NavigationBarItem(selected = false, onClick = { demoMessage("Offers") }, icon = { Icon(Icons.Outlined.LocalOffer, null) }, label = { Text("Offers") })
                    NavigationBarItem(selected = false, onClick = { demoMessage("Profile") }, icon = { Icon(Icons.Outlined.PersonOutline, null) }, label = { Text("Profile") })
                }
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 8.dp, bottom = 22.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                item {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("Good day 👋", color = Muted, fontSize = 14.sp)
                            Text("Welcome to AuraPay", color = Ink, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        }
                        Surface(shape = CircleShape, color = Lavender, modifier = Modifier.size(44.dp)) {
                            Box(contentAlignment = Alignment.Center) {
                                Text("A", color = Purple, fontWeight = FontWeight.ExtraBold, fontSize = 19.sp)
                            }
                        }
                    }
                }
                item {
                    BalanceCard()
                }
                item {
                    Text("Quick payments", color = Ink, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        QuickAction("Scan & Pay", Icons.Outlined.QrCodeScanner, Modifier.weight(1f)) { demoMessage("Scan & Pay") }
                        QuickAction("Send Money", Icons.Outlined.Send, Modifier.weight(1f)) { demoMessage("Send Money") }
                        QuickAction("Bank", Icons.Outlined.AccountBalance, Modifier.weight(1f)) { demoMessage("Bank account") }
                    }
                }
                item {
                    Text("Recharge & bills", color = Ink, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(10.dp))
                    val services = listOf(
                        Service("Mobile", Icons.Outlined.Smartphone),
                        Service("DTH", Icons.Outlined.Tv),
                        Service("Electricity", Icons.Outlined.Bolt),
                        Service("Cylinder", Icons.Outlined.LocalGasStation),
                        Service("Water", Icons.Outlined.WaterDrop),
                        Service("Broadband", Icons.Outlined.Cable),
                        Service("Credit card", Icons.Outlined.CreditCard),
                        Service("All bills", Icons.Outlined.ReceiptLong)
                    )
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(4),
                        modifier = Modifier.fillMaxWidth().height(190.dp),
                        userScrollEnabled = false,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(services) { service ->
                            ServiceTile(service) { demoMessage(service.title) }
                        }
                    }
                }
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        shape = RoundedCornerShape(22.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Surface(shape = RoundedCornerShape(14.dp), color = Lavender, modifier = Modifier.size(46.dp)) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(Icons.Outlined.FavoriteBorder, contentDescription = null, tint = Purple)
                                }
                            }
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Your payments, your way", color = Ink, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                Text("A simple place for everyday payments.", color = Muted, fontSize = 12.sp)
                            }
                            Text("›", color = Purple, fontSize = 28.sp)
                        }
                    }
                }
                item {
                    Text("Recent activity", color = Ink, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(20.dp)) {
                        Column(Modifier.fillMaxWidth().padding(16.dp)) {
                            Text("No transactions yet", color = Ink, fontWeight = FontWeight.SemiBold)
                            Spacer(Modifier.height(4.dp))
                            Text("Your activity will appear here when payment services are connected.", color = Muted, fontSize = 12.sp)
                        }
                    }
                }
                item {
                    Text("Demo interface. No money is stored or transferred.", color = Muted, fontSize = 11.sp, modifier = Modifier.fillMaxWidth().padding(top = 2.dp))
                }
            }
        }
    }
}

@Composable
private fun AuraMark(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.clip(RoundedCornerShape(13.dp)).background(
            Brush.linearGradient(listOf(Color(0xFFB794F6), Purple, DeepPurple))
        ),
        contentAlignment = Alignment.Center
    ) {
        Text("A", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Black)
    }
}

@Composable
private fun BalanceCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(containerColor = DeepPurple),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            Modifier.background(Brush.linearGradient(listOf(Color(0xFF8B5CF6), Color(0xFF5B21B6), Color(0xFF321064))))
                .fillMaxWidth().padding(20.dp)
        ) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("AuraPay balance", color = Color(0xFFE9D5FF), fontSize = 13.sp, modifier = Modifier.weight(1f))
                    Text("DEMO", color = Color(0xFFE9D5FF), fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                }
                Spacer(Modifier.height(10.dp))
                Text("₹ 0.00", color = Color.White, fontSize = 34.sp, fontWeight = FontWeight.ExtraBold)
                Spacer(Modifier.height(6.dp))
                Text("Wallet is not enabled", color = Color(0xFFE9D5FF), fontSize = 12.sp)
                Spacer(Modifier.height(20.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("UPI services preview", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.weight(1f))
                    Text("AuraPay  •  Secure design", color = Color(0xFFE9D5FF), fontSize = 10.sp)
                }
            }
        }
    }
}

@Composable
private fun QuickAction(title: String, icon: ImageVector, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(shape = CircleShape, color = Lavender, modifier = Modifier.size(46.dp)) {
                Box(contentAlignment = Alignment.Center) { Icon(icon, contentDescription = title, tint = Purple) }
            }
            Text(title, color = Ink, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

private data class Service(val title: String, val icon: ImageVector)

@Composable
private fun ServiceTile(service: Service, onClick: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).clickable(onClick = onClick).padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(7.dp)
    ) {
        Surface(shape = RoundedCornerShape(15.dp), color = Color.White, modifier = Modifier.size(52.dp)) {
            Box(contentAlignment = Alignment.Center) {
                Icon(service.icon, contentDescription = service.title, tint = Purple, modifier = Modifier.size(25.dp))
            }
        }
        Text(service.title, color = Ink, fontSize = 10.sp, fontWeight = FontWeight.Medium, maxLines = 1)
    }
}