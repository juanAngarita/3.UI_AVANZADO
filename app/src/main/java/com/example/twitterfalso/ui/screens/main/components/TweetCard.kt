package com.example.twitterfalso.ui.screens.main.components

// Tweet CARD
import androidx.annotation.StringRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.twitterfalso.R
import com.example.twitterfalso.ui.screens.main.TweetCardUiState

@Composable
fun TweetCard(
    tweet: TweetCardUiState,
    modifier: Modifier = Modifier
){
    Card(
        border = BorderStroke(1.dp, Color.Gray),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        ),
        modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            TweetCardHeader(
                name = tweet.name,
                username = tweet.username,
                userImage = tweet.imageId,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            TweetCardBody(
                content = tweet.content,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            TweetCardFooter(
                retweets = tweet.retweets,
                likes = tweet.likes,
                comments = tweet.comments
            )
        }

    }
}

@Preview(showBackground = true)
@Composable
fun TweetCardPreview() {

    val tweet = TweetCardUiState(
        imageId = R.drawable.user_1,
        name = "Juan Pérez",
        username = "@juanp",
        content = "¡Hoy es un gran día para programar en Kotlin! 🚀",
        time = "2h",
        retweets = 15,
        comments = 8,
        likes = 120
    )

    TweetCard(
        tweet = tweet
    )
}

// Composables del card
@Composable
fun TweetCardHeader(
    name: String,
    username: String,
    userImage: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
    ) {
        Image(
            painter = painterResource(id = userImage),
            contentDescription = null,
            Modifier
                .padding(end = 8.dp)
                .height(40.dp)
                .width(40.dp)
                .clip(CircleShape)
        )
        Column {
            Text(
                name,
                fontWeight = FontWeight.Bold
            )

            Text(
                username,
                color = Color.Gray,
                fontSize = 12.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TweetCardHeaderPreview() {

    TweetCardHeader(
        name = "Juan Pérez",
        username = "@juanp",
        userImage = R.drawable.user_1
    )
}

@Composable
fun TweetCardBody(
    content: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
    ) {
        Text(
            content
        )
        Text(
            "8:26 PM * Dec 1, 2022",
            color = Color.Gray,
            fontSize = 12.sp,
            modifier = Modifier.padding(top = 16.dp),
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TweetCardBodyPreview() {
    TweetCardBody(
        "Lorem Ipsum Dolor Sit Amet"
    )
}

@Composable
fun TweetCardFooterItem(
    cantidad: Int,
    @StringRes label: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.padding(end = 8.dp)
    ) {
        Text(
            cantidad.toString(),
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(end = 4.dp)
        )
        Text(stringResource(label))
    }
}

@Preview(showBackground = true)
@Composable
fun TweetCardFooterItemPreview() {
    TweetCardFooterItem(
        cantidad = 1000,
        label = R.string.retweets
    )
}

@Composable
fun TweetCardFooter(
    retweets: Int,
    likes: Int,
    comments: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
    ) {
        TweetCardFooterItem(
            retweets,
            R.string.retweets
        )
        TweetCardFooterItem(
            likes,
            R.string.likes
        )
        TweetCardFooterItem(
            comments,
            R.string.comments
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TweetCardFooterPreview() {
    TweetCardFooter(
        retweets = 1000,
        likes = 1000,
        comments = 1000
    )
}