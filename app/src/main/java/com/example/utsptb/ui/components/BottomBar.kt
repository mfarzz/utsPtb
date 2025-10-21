package com.example.utsptb.ui.components

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.utsptb.R


private data class NavItem(
    val label: String,
    val iconResFilled: Int,
    val iconResOutline: Int,
    val route: String
)

@Composable
fun BottomBar(
    currentRoute: String? = null,
    onNavigate: (route: String) -> Unit
) {
    val navItems = listOf(
        NavItem("Library", R.drawable.library_filled, R.drawable.library_outline, "library"),
        NavItem("Favorite", R.drawable.favorite_filled, R.drawable.favorite_outline, "favorite"),
        NavItem("Profile", R.drawable.profile_filled, R.drawable.profile_outline, "profile")
    )

    val (selectedItem, setSelectedItem) = remember { mutableStateOf(currentRoute ?: navItems.first().route) }

    NavigationBar (
        containerColor = MaterialTheme.colorScheme.primary,
        modifier = Modifier.clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
    ) {
        navItems.forEach { item ->
            val isSelected = (currentRoute ?: selectedItem) == item.route
            NavigationBarItem(
                selected = isSelected,
                onClick = {
                    setSelectedItem(item.route)
                    onNavigate(item.route)
                },
                icon =  {
                    val iconRes = if(isSelected) item.iconResFilled else item.iconResOutline
                    Icon(
                        painter = painterResource(id = iconRes),
                        contentDescription = item.label,
                        modifier = if(isSelected) Modifier.scale(1.4f) else Modifier.scale(1.2f),
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.White,
                    unselectedIconColor = Color.White.copy(alpha = 0.6f),
                    indicatorColor = Color.Transparent
                )
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun BottomBarPreview() {
    MaterialTheme {
        // Kita simulasikan rute "buku" sedang aktif
        BottomBar(currentRoute = "favorite", onNavigate = {})
    }
}