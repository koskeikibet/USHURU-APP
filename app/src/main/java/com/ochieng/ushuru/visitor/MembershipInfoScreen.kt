package com.ochieng.ushuru.visitor

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MembershipInfoScreen(
    onBackClick: () -> Unit
) {
    val primaryColor = Color(0xFF4CBB17)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Ushuru Membership", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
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
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "Why Join Ushuru?",
                style = MaterialTheme.typography.titleLarge,
                color = primaryColor
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Membership at Ushuru provides exclusive access to premier real estate insights, "
                        + "early access to property listings, priority site visits, and expert consultation services.",
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Membership Benefits",
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF223F69)
            )
            Spacer(modifier = Modifier.height(8.dp))
            val benefits = listOf(
                "✔️ Priority booking for property site visits",
                "✔️ Access to members-only property listings",
                "✔️ Expert investment advice & consultation",
                "✔️ Early bird offers and exclusive deals",
                "✔️ Dedicated customer support team"
            )
            benefits.forEach {
                Text(text = it, fontSize = 16.sp, modifier = Modifier.padding(vertical = 4.dp))
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "How to Join",
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF223F69)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Simply sign up through the Ushuru mobile app, verify your account, and choose a membership plan that suits your real estate goals.",
                fontSize = 16.sp
            )
        }
    }
}
