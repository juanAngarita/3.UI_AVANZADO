package com.example.twitterfalso.ui.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.twitterfalso.R
import com.example.twitterfalso.ui.screens.home.components.ExternalLogo
import com.example.twitterfalso.ui.screens.home.components.MensajeBienvenida
import com.example.twitterfalso.ui.utils.AppButton
import com.example.twitterfalso.ui.utils.BackgroundImage
import com.example.twitterfalso.ui.utils.LogoApp

//1. Todo Composable recibe como parametro opcional un modifier
//2. el componente de primer nivel usa como modificador el modifier que viene como parametro
//3. El componente padre gana la habilidad de modificar sus hijos
//Los componentes que no son de primer nivel usan Modifier

//sp vs dp


// row, column, box
@Composable
fun BodyHomeScreen(
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
    ) {
        BackgroundImage()
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier.align(Alignment.Center)
        ) {
            LogoApp()
            MensajeBienvenida(
                stringResource(R.string.app_name),
                modifier = Modifier.padding(16.dp)
            )
            AppButton(
                stringResource(R.string.iniciar_sesion),
                modifier = Modifier.padding(bottom = 4.dp)
            )
            AppButton(
                stringResource(R.string.crear_cuenta),
                modifier = Modifier.padding(bottom = 16.dp)
            )
            Row {
                ExternalLogo(R.drawable.facebook_logo, stringResource(R.string.logo_facebook))
                ExternalLogo(R.drawable.instagram_logo, stringResource(R.string.logo_instagram))
                ExternalLogo(R.drawable.github_logo, stringResource(R.string.logo_github))
                ExternalLogo(R.drawable.google_logo, stringResource(R.string.logo_google))
            }

        }
        Text(
            stringResource(R.string.twitter_all_right_reserved),
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}


@Composable
fun HomeScreen(
    modifier: Modifier = Modifier
) {
    BodyHomeScreen(modifier = modifier)
}

@Composable
@Preview(showBackground = true, showSystemUi = true)
fun BodyHomeScreenPreview() {
    BodyHomeScreen()
}


@Composable
@Preview(showBackground = true)
fun LogoAppPreview() {
    LogoApp()
}


@Composable
@Preview(showBackground = true)
fun AppButtonPreview() {
    AppButton(stringResource(R.string.iniciar_sesion))
}