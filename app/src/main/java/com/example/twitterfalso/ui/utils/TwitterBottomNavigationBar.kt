package com.example.twitterfalso.ui.utils

import androidx.annotation.DrawableRes
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.twitterfalso.R

data class BottomNavItem(
    @DrawableRes val filledIcon: Int,
    @DrawableRes val outlinedIcon: Int,
    val route: String
)

val bottomNavItems = listOf(
    BottomNavItem(
        R.drawable.home_filled,
        R.drawable.home_ol, "home"
    ),
    BottomNavItem(
        R.drawable.search_filled,
        R.drawable.search_ol, "search"
    ),
    BottomNavItem(
        R.drawable.notifications_filled,
        R.drawable.notifications_ol, "notifications"
    ),
    BottomNavItem(
        R.drawable.mail_filles,
        R.drawable.mail_ol, "mail"
    ),
    BottomNavItem(
        R.drawable.person_filled,
        R.drawable.person_ol, "profile"
    )
)

@Composable
fun TwitterBottomNavigationBar(
    modifier: Modifier = Modifier
) {
    NavigationBar(
        modifier = modifier
    ) {
        bottomNavItems.forEach {item->
            NavigationBarItem(
                icon ={
                    Icon(
                        imageVector = ImageVector.vectorResource(item.outlinedIcon),
                        contentDescription = item.route
                    )
                },
                selected = false,
                onClick = {}
            )
        }


    }
}

@Preview
@Composable
fun TwitterBottomNavigationBarPreview() {
    TwitterBottomNavigationBar()
}
