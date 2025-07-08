package com.ochieng.ushuru.dashboard

import androidx.activity.ComponentActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.ochieng.ushuru.R
import com.ochieng.ushuru.visitor.BottomBarContent
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    onProfileClick: () -> Unit,
    onPropertyViewClick: () -> Unit,
    onSiteVisitClick: () -> Unit,
    onFaqClick: () -> Unit,
    onMembershipClick: () -> Unit,
    onMyPropertiesClick: () -> Unit,
    onPaymentsClick: () -> Unit,
    onShareholdingClick: () -> Unit,
) {
    val context = LocalContext.current
    WindowCompat.setDecorFitsSystemWindows((context as ComponentActivity).window, false)
    var expanded by remember { mutableStateOf(false) }

    val dashboardItems = listOf(
        DashboardItemData(R.drawable.more, "My Properties"),
        DashboardItemData(R.drawable.deposit, "Payments"),
        DashboardItemData(R.drawable.loanproducts, "ShareHolding Details"),
        DashboardItemData(R.drawable.viewing, "Property Viewing"),
        DashboardItemData(R.drawable.sitevisit, "Book a Site Visit"),
        DashboardItemData(R.drawable.faq, "FAQs"),
        DashboardItemData(R.drawable.member, "Membership Info"),
        DashboardItemData(R.drawable.bill, "Property Payments"),
        DashboardItemData(R.drawable.pesalink, "Pesalink"),
    )

    val adverts = listOf(
        AdvertItem(R.drawable.property1, "Invest in Real Estate Today!"),
        AdvertItem(R.drawable.property2, "Get Instant Property Loans."),
        AdvertItem(R.drawable.property3, "Own Land with Easy Installments."),
        AdvertItem(R.drawable.property4, "Special Offers - Limited Time Only!")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Ushuru Dashboard", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF80152A))
            )
        },
        bottomBar = {
            BottomBarContent()
        },
        containerColor = Color(0xFF80152A)
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color(0xFF80152A))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                        .clickable { onProfileClick() },
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.person),
                        contentDescription = "Profile Icon",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(100.dp)
                            .clip(CircleShape)
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Welcome Back, Jack!",
                    color = Color.White,
                    fontSize = 22.sp,
                    style = MaterialTheme.typography.titleLarge
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        color = Color.White,
                        shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
                    )
            ) {
                LazyColumn(
                    contentPadding = PaddingValues(bottom = 100.dp),
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    item {
                        Text(
                            text = "Start Exploring",
                            style = MaterialTheme.typography.headlineSmall.copy(
                                color = Color(0xFF223F69),
                                fontSize = 20.sp
                            )
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                    }

                    val itemsToShow = if (expanded) dashboardItems else dashboardItems.take(6)

                    items(itemsToShow.chunked(3)) { rowItems ->
                        Row(
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 16.dp)
                        ) {
                            rowItems.forEach { item ->
                                val onClick: () -> Unit = when (item.title) {
                                    "My Properties" -> onMyPropertiesClick
                                    "Payments" -> onPaymentsClick
                                    "ShareHolding Details" -> onShareholdingClick
                                    "Property Viewing" -> onPropertyViewClick
                                    "Book a Site Visit" -> onSiteVisitClick
                                    "FAQs" -> onFaqClick
                                    "Membership Info" -> onMembershipClick
                                    else -> ({})
                                }
                                DashboardItem(iconRes = item.iconRes, title = item.title, onClick = onClick)
                            }
                        }
                    }

                    item {
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = { expanded = !expanded },
                            modifier = Modifier
                                .fillMaxWidth(0.6f)
                                .height(48.dp)
                        ) {
                            Text(text = if (expanded) "Show Less" else "Show More")
                        }
                        Spacer(modifier = Modifier.height(24.dp))
                    }

                    // ✨ ADVERT Section - only one showing at a time
                    item {
                        AdvertRotator(adverts)
                        Spacer(modifier = Modifier.height(24.dp))
                    }
                }
            }
        }
    }
}

data class DashboardItemData(val iconRes: Int, val title: String)

data class AdvertItem(val imageRes: Int, val title: String)
@Composable
fun DashboardItem(iconRes: Int, title: String, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(8.dp)
            .clickable { onClick() }
    ) {
        Box(
            modifier = Modifier
                .size(64.dp)
                .background(Color(0xFFEFEFEF), shape = CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = iconRes),
                contentDescription = title,
                modifier = Modifier.size(32.dp)
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = title,
            color = Color(0xFF223F69),
            fontSize = 14.sp
        )
    }
}


@Composable
fun AdvertRotator(adverts: List<AdvertItem>) {
    var currentIndex by remember { mutableStateOf(0) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(4000L)
            currentIndex = (currentIndex + 1) % adverts.size
        }
    }

    val currentAd = adverts[currentIndex]

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE0E0E0)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Image(
                painter = painterResource(id = currentAd.imageRes),
                contentDescription = currentAd.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .clip(RoundedCornerShape(16.dp))
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(currentAd.title, fontSize = 16.sp, color = Color(0xFF223F69))
        }
    }
}
