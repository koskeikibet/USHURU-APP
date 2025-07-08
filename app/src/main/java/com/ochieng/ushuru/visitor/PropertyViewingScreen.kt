package com.ochieng.ushuru.visitor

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

data class Property(
    val imageRes: Int,
    val price: String,
    val description: String,
    val location: String,
    val beds: Int,
    val baths: Int,
    val garages: Int
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PropertyViewingScreen(
    onBackClick: () -> Unit
) {
    val primaryColor = Color(0xFF80152A)

    val properties = listOf(
        Property(R.drawable.prop1, "KSh 125,000,000", "4 Bedroom Townhouse in Runda", "Runda Evergreen Kitisuru", 4, 4, 3),
        Property(R.drawable.prop2, "KSh 95,000,000", "3 Bedroom Villa in Karen", "Karen Plains", 3, 3, 2),
        Property(R.drawable.prop3, "KSh 78,000,000", "5 Bedroom Mansion in Muthaiga", "Muthaiga Heights", 5, 4, 4),
        Property(R.drawable.prop4, "KSh 55,000,000", "2 Bedroom Apartment in Lavington", "Lavington Green", 2, 2, 1),
        Property(R.drawable.prop5, "KSh 62,000,000", "3 Bedroom Penthouse in Kileleshwa", "Skyview Kileleshwa", 3, 3, 2)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Property Viewing", color = Color.White) },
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
        bottomBar = {BottomBarContent()},
        containerColor = Color.White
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
fun PropertyCard(property: Property) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column {
            Image(
                painter = painterResource(id = property.imageRes),
                contentDescription = property.description,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp),
                contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = property.price,
                    fontSize = 20.sp,
                    color = Color(0xFF223F69)
                )
                Text(text = property.description, fontSize = 16.sp, color = Color.Black)
                Text(text = property.location, fontSize = 14.sp, color = Color.Gray)

                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Text("🛏 ${property.beds}")
                    Text("🛁 ${property.baths}")
                    Text("🚗 ${property.garages}")
                }
            }
        }
    }
}
