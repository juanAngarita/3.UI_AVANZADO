package com.example.twitterfalso.ui.screens.home.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.twitterfalso.R

@Composable
fun ExternalLogo(
    idImage: Int,
    description: String,
    modifier: Modifier = Modifier
){
    Image(
        painter = painterResource(idImage),
        contentDescription = description,
        modifier = modifier
            .padding(8.dp)
            .height(40.dp)
            .width(40.dp)
    )
}

@Composable
@Preview(showBackground = true)
fun ExternalLogoPreview() {
    ExternalLogo(R.drawable.facebook_logo, stringResource(R.string.logo_facebook))
}