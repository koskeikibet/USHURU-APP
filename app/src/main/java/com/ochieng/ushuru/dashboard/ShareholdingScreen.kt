package com.ochieng.ushuru.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ochieng.ushuru.visitor.BottomBarContent

data class ShareholdingItem(
    val name: String,
    val shares: Int,
    val maskedId: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShareholdingScreen(onBackClick: () -> Unit) {
    val primaryColor = Color(0xFF80152A)
    var showMenuFor by remember { mutableStateOf<String?>(null) }

    val shareholders = remember {
        mutableStateListOf(
            ShareholdingItem("James Mwangi", 15000, "****1123"),
            ShareholdingItem("Achieng Atieno", 12000, "****3345"),
            ShareholdingItem("New Shareholder", 0, "****0000")
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Shareholding Details", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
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
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            ShareCapitalSection()

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .fillMaxWidth()
            ) {
                Text(
                    text = "Shareholders",
                    fontSize = 18.sp,
                    color = Color(0xFF223F69),
                    modifier = Modifier.weight(1f)
                )
                Button(
                    onClick = { /* TODO: Add shareholder action */ },
                    colors = ButtonDefaults.buttonColors(containerColor = primaryColor),
                    shape = RoundedCornerShape(50)
                ) {
                    Text("ADD SHAREHOLDER")
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
            ) {
                items(shareholders.size) { index ->
                    ShareholderCard(
                        shareholder = shareholders[index],
                        onMoreClick = { showMenuFor = shareholders[index].name }
                    )
                }
            }
        }
    }

    showMenuFor?.let { shareholderName ->
        ShareholderOptionsMenu(
            onDismiss = { showMenuFor = null },
            onEdit = { /* TODO: Edit action */ },
            onDelete = { /* TODO: Delete action */ }
        )
    }
}

@Composable
fun ShareCapitalSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .background(Color(0xFFF5F5F5), shape = RoundedCornerShape(8.dp))
            .padding(16.dp)
    ) {
        Text("Currency: KENYAN SHILLINGS (KES)", color = Color.Gray, fontSize = 14.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("No. of Shares (New)", fontSize = 12.sp, color = Color.Gray)
                TextField(value = "5000", onValueChange = {}, singleLine = true)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text("No. of Shares (Balance)", fontSize = 12.sp, color = Color.Gray)
                TextField(value = "2000", onValueChange = {}, singleLine = true)
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("Issued/Paid-up Capital (New)", fontSize = 12.sp, color = Color.Gray)
                TextField(value = "KES 500,000", onValueChange = {}, singleLine = true)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text("Issued/Paid-up Capital (Balance)", fontSize = 12.sp, color = Color.Gray)
                TextField(value = "KES 200,000", onValueChange = {}, singleLine = true)
            }
        }
    }
}

@Composable
fun ShareholderCard(shareholder: ShareholdingItem, onMoreClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("${shareholder.name} ${shareholder.maskedId}", fontSize = 16.sp, color = Color(0xFF223F69))
                Spacer(modifier = Modifier.height(4.dp))
                Text("Existing No. of Shares: ${shareholder.shares}", fontSize = 14.sp, color = Color.Gray)
            }
            IconButton(onClick = onMoreClick) {
                Icon(Icons.Default.MoreVert, contentDescription = "Options")
            }
        }
    }
}

@Composable
fun ShareholderOptionsMenu(
    onDismiss: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {},
        title = null,
        text = {
            Column {
                Text(
                    "Edit",
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onEdit(); onDismiss() }
                        .padding(16.dp)
                )
                Text(
                    "Delete",
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onDelete(); onDismiss() }
                        .padding(16.dp)
                )
                Text(
                    "Cancel",
                    color = Color.Red,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = onDismiss)
                        .padding(16.dp)
                )
            }
        }
    )
}
