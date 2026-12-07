package com.example.twitterfalso.ui.screens.main

import androidx.annotation.DrawableRes
import com.example.twitterfalso.R

data class MainScreenState(
    val tweets: List<TweetCardUiState>
)

data class TweetCardUiState (
    @DrawableRes val imageId: Int,
    val name: String,
    val username: String,
    val content: String,
    val time: String,
    val retweets: Int,
    val likes: Int,
    val comments: Int
)

object LocalTweetDataSource{
    val tweets = listOf<TweetCardUiState>(
        TweetCardUiState(
            imageId = R.drawable.user_1,
            name = "Juan Pérez",
            username = "@juanp",
            content = "¡Hoy es un gran día para programar en Kotlin! 🚀",
            time = "2h",
            retweets = 15,
            comments = 8,
            likes = 120
        ),
        TweetCardUiState(
            imageId = R.drawable.user_1,
            name = "Ana Gómez",
            username = "@anagomez",
            content = "¿Alguien más ama usar Compose para interfaces en Android? 💙",
            time = "3h",
            retweets = 22,
            comments = 10,
            likes = 180
        ),
        TweetCardUiState(
            imageId = R.drawable.user_1,
            name = "Carlos Rodríguez",
            username = "@carlitos_dev",
            content = "No hay mejor sensación que solucionar un bug después de horas de debugging 😅",
            time = "5h",
            retweets = 30,
            comments = 14,
            likes = 210
        ),
        TweetCardUiState(
            imageId = R.drawable.user_1,
            name = "Juan Pérez",
            username = "@juanp",
            content = "¡Hoy es un gran día para programar en Kotlin! 🚀",
            time = "2h",
            retweets = 15,
            comments = 8,
            likes = 120
        ),
        TweetCardUiState(
            imageId = R.drawable.user_1,
            name = "Ana Gómez",
            username = "@anagomez",
            content = "¿Alguien más ama usar Compose para interfaces en Android? 💙",
            time = "3h",
            retweets = 22,
            comments = 10,
            likes = 180
        ),
        TweetCardUiState(
            imageId = R.drawable.user_1,
            name = "Carlos Rodríguez",
            username = "@carlitos_dev",
            content = "No hay mejor sensación que solucionar un bug después de horas de debugging 😅",
            time = "5h",
            retweets = 30,
            comments = 14,
            likes = 210
        ),
    )
}