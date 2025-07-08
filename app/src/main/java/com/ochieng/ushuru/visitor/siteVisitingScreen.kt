package com.ochieng.ushuru.visitor

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ochieng.ushuru.R

data class SiteVisit(
    val imageRes: Int,
    val name: String,
    val date: String,
    val location: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SiteVisitingScreen(
    onBackClick: () -> Unit
) {
    val primaryColor = Color(0xFF80152A)

    val visits = listOf(
        SiteVisit(R.drawable.prop1, "Runda Mansion Tour", "May 10, 2025", "Runda, Nairobi"),
        SiteVisit(R.drawable.prop2, "Karen Villa Visit", "May 15, 2025", "Karen Plains"),
        SiteVisit(R.drawable.prop3, "Muthaiga Heights Walkthrough", "May 20, 2025", "Muthaiga"),
        SiteVisit(R.drawable.prop4, "Lavington Apartment Tour", "May 25, 2025", "Lavington"),
        SiteVisit(R.drawable.prop5, "Kileleshwa Penthouse Visit", "June 1, 2025", "Kileleshwa")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Site Visits", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },

                colors = TopAppBarDefaults.topAppBarColors(containerColor = primaryColor)
            )
        },
        bottomBar = {BottomBarContent() },
        containerColor = Color.White
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            items(visits.size) { index ->
                SiteVisitCard(siteVisit = visits[index])
            }
        }
    }
}

@Composable
fun SiteVisitCard(siteVisit: SiteVisit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column {
            Image(
                painter = painterResource(id = siteVisit.imageRes),
                contentDescription = siteVisit.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp),
                contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.padding(16.dp)) {
                Text(siteVisit.name, fontSize = 20.sp, color = Color(0xFF223F69))
                Text("Date: ${siteVisit.date}", fontSize = 14.sp)
                Text("Location: ${siteVisit.location}", fontSize = 14.sp, color = Color.Gray)
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = { /* TODO: Implement booking action */ },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF80152A))
                ) {
                    Text("Book Visit", color = Color.White)
                }
            }
        }
    }
}
