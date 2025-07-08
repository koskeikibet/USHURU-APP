package com.ochieng.ushuru.visitor
import androidx.activity.ComponentActivity
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.ochieng.ushuru.R
import com.ochieng.ushuru.dashboard.DashboardItems
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VisitorDashboardScreen(
    onProfileClick: () -> Unit,
    onPropertyViewClick: () -> Unit,
    onSiteVisitClick: () -> Unit,
    onFaqClick: () -> Unit,
    onMembershipClick: () -> Unit

) {
    val context = LocalContext.current
    WindowCompat.setDecorFitsSystemWindows((context as ComponentActivity).window, false)
    val primaryColor = Color(0xFF80152A)

    Scaffold(
        topBar = { },
        bottomBar = {BottomBarContent() },
        containerColor = primaryColor
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(primaryColor)
        ) {
            ProfileSection(onProfileClick)
            Spacer(modifier = Modifier.height(24.dp))
            ContentSection(
                        onPropertyViewClick = onPropertyViewClick,
                        onSiteVisitClick = onSiteVisitClick,
                        onFaqClick = onFaqClick,
                onMembershipClick = onMembershipClick
            )

        }
    }
}

@Composable
private fun ContentSection(
    onPropertyViewClick: () -> Unit,
    onSiteVisitClick: () -> Unit,
    onFaqClick: () -> Unit,
    onMembershipClick: () -> Unit

) {
    val guestItems = listOf(
        DashboardItemsData(R.drawable.viewing, "Property Viewing"),
        DashboardItemsData(R.drawable.sitevisit, "Book a Site Visit"),
        DashboardItemsData(R.drawable.faq, "FAQs"),
        DashboardItemsData(R.drawable.member, "Ushuru Membership Info")
    )
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White, shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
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
                    text = "Explore Ushuru",
                    style = MaterialTheme.typography.headlineSmall.copy(
                        color = Color(0xFF223F69),
                        fontSize = 20.sp
                    )
                )
                Spacer(modifier = Modifier.height(24.dp))
            }
            item {
                DashboardItemsGrid(items = guestItems, onItemClick = { title ->
                    when (title) {
                        "Property Viewing" -> onPropertyViewClick()
                        "Book a Site Visit" -> onSiteVisitClick()
                        "FAQs" -> onFaqClick()
                        "Ushuru Membership Info" -> onMembershipClick()
                    }
                })
            }
        }
    }
}

@Composable
private fun DashboardItemsGrid(
    items: List<DashboardItemsData>,
    onItemClick: (String) -> Unit
) {
    val firstRow = items.take(3)
    val remaining = items.drop(3)
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp)
        ) {
            firstRow.forEach { item ->
                DashboardItems(
                    iconRes = item.iconRes,
                    title = item.title,
                    onClick = { onItemClick(item.title) }
                )
            }
        }
        if (remaining.isNotEmpty()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 48.dp),
                horizontalArrangement = Arrangement.Start
            ) {
                DashboardItems(
                    iconRes = remaining[0].iconRes,
                    title = remaining[0].title,
                    onClick = { onItemClick(remaining[0].title) }
                )
            }
        }
    }
}

data class DashboardItemsData(val iconRes: Int, val title: String)
