package com.ochieng.ushuru.dashboard

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ochieng.ushuru.R
import com.ochieng.ushuru.visitor.BottomBarContent

data class MyProperty(
    val imageRes: Int,
    val title: String,
    val location: String,
    val units: Int,
    val isVacant: Boolean
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyPropertiesScreen(
    onBackClick: () -> Unit
) {
    val primaryColor = Color(0xFF80152A)

    val properties = listOf(
        MyProperty(R.drawable.property1, "3078 Runda", "3078 Kiambu Rd, Runda, Nairobi", 0, true),
        MyProperty(R.drawable.property2, "Kileleshwa Heights", "Oloitoktok Rd, Kileleshwa, Nairobi", 0, false),
        MyProperty(R.drawable.property3, "Karen Villa", "Ngong View Estate, Karen, Nairobi", 1, false),
        MyProperty(R.drawable.property4, "Syokimau Apartments", "Katani Road, Syokimau, Machakos", 0, true),
        MyProperty(R.drawable.property5, "Westlands Suites", "Woodvale Grove, Westlands, Nairobi", 2, true)
    )
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Properties", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = primaryColor)
            )
        },

        bottomBar = { BottomBarContent() },

    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            items(properties) { property ->
                PropertyCard(property)
            }
        }
    }
}

@Composable
fun PropertyCard(property: MyProperty) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column {
            Image(
                painter = painterResource(id = property.imageRes),
                contentDescription = property.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp),
                contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = property.title, fontSize = 18.sp, color = Color(0xFF223F69))
                Text(text = property.location, fontSize = 14.sp, color = Color.Gray)
                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Unit(s): ${property.units}", fontSize = 14.sp, color = Color.DarkGray)
                    val statusText = if (property.isVacant) "Vacant" else "Rented"
                    val statusColor = if (property.isVacant) Color(0xFFB8E986) else Color(0xFFFF6B6B)

                    Surface(
                        color = statusColor,
                        shape = MaterialTheme.shapes.small
                    ) {
                        Text(
                            text = statusText,
                            color = Color.Black,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }
    }
}
