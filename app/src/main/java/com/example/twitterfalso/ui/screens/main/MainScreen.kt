package com.example.twitterfalso.ui.screens.main

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.twitterfalso.R
import com.example.twitterfalso.ui.screens.main.components.TweetCard
import com.example.twitterfalso.ui.utils.TopAppBar
import com.example.twitterfalso.ui.utils.TwitterBottomNavigationBar

@Composable
fun MainScreen(
    modifier: Modifier = Modifier
){

    val state = MainScreenState(
        tweets = LocalTweetDataSource.tweets
    )

    MainScreenContent(state = state, modifier = modifier)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreenContent(
    state: MainScreenState,
    modifier: Modifier = Modifier
){
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar()
        },
        bottomBar = {
            TwitterBottomNavigationBar()
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier.padding(paddingValues = paddingValues)
        ) {
            items(state.tweets){ tweet ->
                TweetCard(tweet = tweet)
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }

}

@Preview(showSystemUi = true)
@Composable
fun MainScreenContentPreview() {
    val state = MainScreenState(
        tweets = LocalTweetDataSource.tweets
    )
    MainScreenContent(state = state, modifier = Modifier)
}
