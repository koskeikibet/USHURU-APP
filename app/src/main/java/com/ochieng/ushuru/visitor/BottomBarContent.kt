package com.ochieng.ushuru.visitor
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ochieng.ushuru.R

@Composable
internal fun BottomBarContent() {
    val maroonColor = Color(0xFF80152A)

    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = maroonColor,
        contentColor = Color.White
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            val bottomBarItems = listOf(
                BottomBarItem("Home", R.drawable.home1),
                BottomBarItem("About", R.drawable.info2),
                BottomBarItem("Contact", R.drawable.phone),
                BottomBarItem("Invest", R.drawable.inv2)
            )

            bottomBarItems.forEach { item ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Image(
                        painter = painterResource(id = item.iconRes),
                        contentDescription = item.label,
                        modifier = Modifier.size(36.dp)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = item.label,
                        color = Color.White,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(2.dp)
                    )
                }
            }
        }
    }
}
data class BottomBarItem(val label: String, val iconRes: Int)


