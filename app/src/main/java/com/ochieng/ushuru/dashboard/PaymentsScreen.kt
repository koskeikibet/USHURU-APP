package com.ochieng.ushuru.dashboard
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ochieng.ushuru.visitor.BottomBarContent

import java.text.NumberFormat
import java.util.*

data class Payment(
    val amount: String,
    val type: String,
    val date: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaymentsScreen(onBackClick: () -> Unit) {
    val primaryColor = Color(0xFF4CBB17)

    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Monthly", "Yearly", "Custom")

    val payments = listOf(
        Payment("KES 5,600,000", "Property Rent", "Jan 2025"),
        Payment("KES 5,200,000", "Service Fee", "Feb 2025"),
        Payment("KES 5,800,000", "Membership Dues", "Mar 2025")
    )

    val totalIncome = payments.sumOf { it.amount.filter { c -> c.isDigit() }.toLong() }
    val totalExpense = 2_200_000L
    val totalLoss = 1_200_000L
    val netIncome = totalIncome - totalExpense - totalLoss

    val formatter = NumberFormat.getCurrencyInstance(Locale("en", "KE"))
    formatter.maximumFractionDigits = 0
    formatter.currency = Currency.getInstance("KES")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Financial Report", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = primaryColor)
            )
        },
        bottomBar = { BottomBarContent() },
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            TabRow(selectedTabIndex = selectedTab, containerColor = Color.White) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = {
                            Text(
                                title,
                                fontWeight = FontWeight.Medium,
                                color = if (selectedTab == index) primaryColor else Color.Gray
                            )
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "May 2025",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.Black,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(vertical = 8.dp)
            )

            Divider(thickness = 1.dp)

            Column(modifier = Modifier.padding(16.dp)) {
                SummaryRow("Total Income", formatter.format(totalIncome), Color(0xFF4CAF50))
                SummaryRow("Total Expense", formatter.format(totalExpense), Color(0xFFB0BEC5))
                SummaryRow("Total Loss", formatter.format(totalLoss), Color(0xFF223F69))
                SummaryRow("Net Income", formatter.format(netIncome), Color(0xFF223F69))
            }

            Divider(thickness = 1.dp)

            Text(
                text = "Transactions:",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 16.dp, top = 8.dp),
                color = Color(0xFF223F69)
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(payments) { payment ->
                    PaymentCard(payment)
                }
            }
        }
    }
}

@Composable
fun SummaryRow(label: String, value: String, color: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, fontSize = 16.sp, color = Color.DarkGray)
        Text(value, fontSize = 16.sp, color = color, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
fun PaymentCard(payment: Payment) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(payment.amount, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF223F69))
            Spacer(modifier = Modifier.height(4.dp))
            Text("Type: ${payment.type}", fontSize = 14.sp)
            Text("Date: ${payment.date}", fontSize = 14.sp, color = Color.Gray)
        }
    }
}