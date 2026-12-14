package com.aurapay.upi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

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
    var tab by remember { mutableStateOf(0) }
    var detail by remember { mutableStateOf<String?>(null) }
    MaterialTheme {
        Scaffold(
            containerColor = Page,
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
                    actions = { IconButton(onClick = { detail = "Notifications" }) { Icon(Icons.Outlined.NotificationsNone, "Notifications", tint = DeepPurple) } },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Page)
                )
            },
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    val labels = listOf("Home", "History", "Offers", "Profile")
                    val icons = listOf(Icons.Outlined.Home, Icons.Outlined.History, Icons.Outlined.LocalOffer, Icons.Outlined.PersonOutline)
                    labels.forEachIndexed { index, label ->
                        NavigationBarItem(selected = tab == index, onClick = { tab = index; detail = null }, icon = { Icon(icons[index], label) }, label = { Text(label) })
                    }
                }
            }
        ) { padding ->
            Column(Modifier.fillMaxSize().padding(padding)) {
                if (detail != null) DetailPage(detail!!, onBack = { detail = null })
                else when (tab) {
                    0 -> HomePage(onOpen = { detail = it })
                    1 -> HistoryPage()
                    2 -> OffersPage()
                    else -> ProfilePage(onOpen = { detail = it })
                }
            }
        }
    }
}

@Composable
private fun HomePage(onOpen: (String) -> Unit) {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("Good day 👋", color = Muted, fontSize = 14.sp)
                    Text("Welcome to AuraPay", color = Ink, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
                Surface(shape = CircleShape, color = Lavender, modifier = Modifier.size(44.dp)) {
                    Box(contentAlignment = Alignment.Center) { Text("A", color = Purple, fontWeight = FontWeight.ExtraBold, fontSize = 19.sp) }
                }
            }
        }
        item { BalanceCard() }
        item {
            Text("Quick payments", color = Ink, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                QuickAction("Scan & Pay", Icons.Outlined.QrCodeScanner, Modifier.weight(1f)) { onOpen("Scan & Pay") }
                QuickAction("Send Money", Icons.Outlined.Send, Modifier.weight(1f)) { onOpen("Send Money") }
                QuickAction("Bank", Icons.Outlined.AccountBalance, Modifier.weight(1f)) { onOpen("Bank accounts") }
            }
        }
        item {
            Text("Recharge & bills", color = Ink, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            val services = listOf(
                Service("Mobile", Icons.Outlined.Smartphone), Service("DTH", Icons.Outlined.Tv),
                Service("Electricity", Icons.Outlined.Bolt), Service("Cylinder", Icons.Outlined.LocalGasStation),
                Service("Water", Icons.Outlined.WaterDrop), Service("Broadband", Icons.Outlined.Cable),
                Service("Credit card", Icons.Outlined.CreditCard), Service("All bills", Icons.Outlined.ReceiptLong)
            )
            LazyVerticalGrid(columns = GridCells.Fixed(4), modifier = Modifier.fillMaxWidth().height(250.dp), userScrollEnabled = false, horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(services) { service -> ServiceTile(service) { onOpen(service.title) } }
            }
        }
        item { PromoCard { onOpen("Cashback & offers") } }
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Recent activity", color = Ink, fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                Text("See all", color = Purple, fontSize = 12.sp, modifier = Modifier.clickable { onOpen("Transaction history") })
            }
            Spacer(Modifier.height(8.dp))
            EmptyCard("No transactions yet", "Your transaction receipts will appear here after an approved payment service is connected.")
        }
        item { DemoNotice() }
    }
}

@Composable
private fun HistoryPage() {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item { PageHeading("Transaction history", "Track payments and view receipts") }
        item { EmptyCard("No transactions yet", "There are no real transactions in this demo. After an authorized UPI partner is connected, payment status and receipts can appear here.") }
        item { DemoNotice() }
    }
}

@Composable
private fun OffersPage() {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item { PageHeading("Offers & rewards", "Promotions will be shown here") }
        item { FeatureRow(Icons.Outlined.LocalOffer, "Cashback offers", "Demo section — no cashback is active.") }
        item { FeatureRow(Icons.Outlined.CardGiftcard, "Reward coupons", "Partner offers can be added after approval.") }
        item { FeatureRow(Icons.Outlined.Notifications, "Recharge reminders", "Reminder preferences can be configured in a later release.") }
        item { DemoNotice() }
    }
}

@Composable
private fun ProfilePage(onOpen: (String) -> Unit) {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { PageHeading("Your profile", "Manage your AuraPay preferences") }
        item { FeatureRow(Icons.Outlined.PhoneAndroid, "Verify mobile number", "Add your number and verify it") { onOpen("Verify mobile number") } }
        item { FeatureRow(Icons.Outlined.PersonOutline, "Personal details", "Profile setup preview") { onOpen("Personal details") } }
        item { FeatureRow(Icons.Outlined.AccountBalance, "Bank accounts", "No bank account linked") { onOpen("Bank accounts") } }
        item { FeatureRow(Icons.Outlined.Lock, "Security & privacy", "Secure setup will use approved partner flows") { onOpen("Security & privacy") } }
        item { FeatureRow(Icons.Outlined.HelpOutline, "Help centre", "FAQs and support information") { onOpen("Help centre") } }
        item { FeatureRow(Icons.Outlined.Settings, "App settings", "Notifications and preferences") { onOpen("App settings") } }
        item { DemoNotice() }
    }
}

@Composable
private fun DetailPage(title: String, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("‹  Back", color = Purple, fontWeight = FontWeight.Bold, modifier = Modifier.clickable { onBack() })
        PageHeading(title, "This feature is a preview only.")
        if (title == "Verify mobile number") {
            var phone by remember { mutableStateOf("") }
            var otp by remember { mutableStateOf("") }
            var otpStep by remember { mutableStateOf(false) }
            var message by remember { mutableStateOf("") }
            Text("Mobile number", color = Ink, fontWeight = FontWeight.SemiBold)
            OutlinedTextField(value = phone, onValueChange = { if (it.length <= 10 && it.all(Char::isDigit)) phone = it }, modifier = Modifier.fillMaxWidth(), placeholder = { Text("10-digit mobile number") }, prefix = { Text("+91 ") }, singleLine = true)
            Button(onClick = { otpStep = phone.length == 10; message = if (otpStep) "Demo only: no SMS has been sent." else "Please enter a valid 10-digit number." }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Purple)) { Text("Send OTP") }
            if (otpStep) {
                Text("Enter OTP", color = Ink, fontWeight = FontWeight.SemiBold)
                OutlinedTextField(value = otp, onValueChange = { if (it.length <= 6 && it.all(Char::isDigit)) otp = it }, modifier = Modifier.fillMaxWidth(), placeholder = { Text("6-digit OTP (demo)") }, singleLine = true)
                Button(onClick = { message = "Demo preview only. Real SMS verification is not active." }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Purple)) { Text("Verify number") }
            }
            if (message.isNotBlank()) Text(message, color = Muted, fontSize = 12.sp)
            Text("This screen does not send SMS or verify ownership yet. A verified SMS provider and secure backend are required.", color = Muted, fontSize = 12.sp)
        } else {
            EmptyCard("Not connected yet", "AuraPay is not connected to Bihar Gramin Bank or any UPI network. Do not enter OTP, UPI PIN, card details or banking passwords here. Real payments require written bank/PSP approval and an authorized integration.")
        }
        DemoNotice()
    }
}

@Composable
private fun PageHeading(title: String, subtitle: String) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(title, color = Ink, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Text(subtitle, color = Muted, fontSize = 13.sp)
    }
}

@Composable
private fun BalanceCard() {
    Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(26.dp), colors = CardDefaults.cardColors(containerColor = DeepPurple)) {
        Box(Modifier.background(Brush.linearGradient(listOf(Color(0xFF8B5CF6), Color(0xFF5B21B6), DeepPurple))).fillMaxWidth().padding(20.dp)) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("AuraPay balance", color = Color(0xFFE9D5FF), fontSize = 13.sp, modifier = Modifier.weight(1f))
                    Text("DEMO", color = Color(0xFFE9D5FF), fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                }
                Spacer(Modifier.height(10.dp))
                Text("₹ 0.00", color = Color.White, fontSize = 34.sp, fontWeight = FontWeight.ExtraBold)
                Text("Wallet is not enabled", color = Color(0xFFE9D5FF), fontSize = 12.sp)
                Spacer(Modifier.height(18.dp))
                Text("UPI services preview  •  AuraPay", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun QuickAction(title: String, icon: ImageVector, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(modifier.clickable(onClick = onClick), shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(Modifier.fillMaxWidth().padding(vertical = 14.dp, horizontal = 3.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Surface(shape = CircleShape, color = Lavender, modifier = Modifier.size(44.dp)) {
                Box(contentAlignment = Alignment.Center) { Icon(icon, title, tint = Purple) }
            }
            Text(title, color = Ink, fontSize = 10.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

private data class Service(val title: String, val icon: ImageVector)

@Composable
private fun ServiceTile(service: Service, onClick: () -> Unit) {
    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).clickable(onClick = onClick).padding(vertical = 8.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(7.dp)) {
        Surface(shape = RoundedCornerShape(15.dp), color = Color.White, modifier = Modifier.size(52.dp)) {
            Box(contentAlignment = Alignment.Center) { Icon(service.icon, service.title, tint = Purple, modifier = Modifier.size(25.dp)) }
        }
        Text(service.title, color = Ink, fontSize = 10.sp, fontWeight = FontWeight.Medium, maxLines = 1)
    }
}

@Composable
private fun PromoCard(onClick: () -> Unit) {
    Card(Modifier.fillMaxWidth().clickable(onClick = onClick), shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Outlined.FavoriteBorder, null, tint = Purple, modifier = Modifier.size(30.dp))
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text("Your payments, your way", color = Ink, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text("Explore upcoming offers and rewards.", color = Muted, fontSize = 12.sp)
            }
            Text("›", color = Purple, fontSize = 26.sp)
        }
    }
}

@Composable
private fun FeatureRow(icon: ImageVector, title: String, subtitle: String, onClick: (() -> Unit)? = null) {
    Card(Modifier.fillMaxWidth().then(if (onClick != null) Modifier.clickable { onClick() } else Modifier), shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(shape = RoundedCornerShape(13.dp), color = Lavender, modifier = Modifier.size(44.dp)) {
                Box(contentAlignment = Alignment.Center) { Icon(icon, null, tint = Purple) }
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, color = Ink, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                Text(subtitle, color = Muted, fontSize = 12.sp)
            }
            if (onClick != null) Text("›", color = Purple, fontSize = 24.sp)
        }
    }
}

@Composable
private fun EmptyCard(title: String, message: String) {
    Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(Modifier.padding(17.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(title, color = Ink, fontWeight = FontWeight.SemiBold)
            Text(message, color = Muted, fontSize = 12.sp, lineHeight = 18.sp)
        }
    }
}

@Composable
private fun DemoNotice() {
    Text("DEMO ONLY • No money is stored, collected or transferred.", color = Muted, fontSize = 11.sp, modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp))
}

@Composable
private fun AuraMark(modifier: Modifier = Modifier) {
    Box(modifier.clip(RoundedCornerShape(13.dp)).background(Brush.linearGradient(listOf(Color(0xFFB794F6), Purple, DeepPurple))), contentAlignment = Alignment.Center) {
        Text("A", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Black)
    }
}