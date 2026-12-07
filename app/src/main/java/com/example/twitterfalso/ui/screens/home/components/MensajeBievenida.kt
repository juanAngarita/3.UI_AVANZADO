package com.example.twitterfalso.ui.screens.home.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.twitterfalso.R

@Composable
fun MensajeBienvenida(
    nombre: String,
    modifier: Modifier = Modifier
) {
    Text(
        stringResource(R.string.bienvenido_a) + " ${nombre}",
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        color = colorResource(R.color.blue_twitter),
        modifier = modifier
    )
}

@Composable
@Preview(showBackground = true)
fun MensajeBienvenidaPreview() {
    MensajeBienvenida(stringResource(R.string.app_name))
}