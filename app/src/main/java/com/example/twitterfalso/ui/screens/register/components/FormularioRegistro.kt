package com.example.twitterfalso.ui.screens.register.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.twitterfalso.R

@Composable
fun FormularioRegistro(
    modifier: Modifier = Modifier
){
    Column(
        modifier = modifier
    ) {
        OutlinedTextField(
            value = "",
            onValueChange = {},
            label = { Text(text = stringResource(R.string.email)) },
            modifier = Modifier.padding(top = 8.dp)
        )
        OutlinedTextField(
            value = "",
            onValueChange = {},
            label = { Text(text = stringResource(R.string.celular)) },
            modifier = Modifier.padding(top = 8.dp)
        )
        OutlinedTextField(
            value = "123",
            onValueChange = {},
            label = { Text(text = stringResource(R.string.contrase_a)) },
            visualTransformation = PasswordVisualTransformation(),
            trailingIcon = {
                IconButton(onClick = { /*TODO*/ }) {
                    Icon(
                        painter = painterResource(R.drawable.hide),
                        contentDescription = stringResource(R.string.mostrar_password)
                    )
                }
            },
            modifier = Modifier.padding(vertical = 8.dp)
        )
    }

}

@Preview(showBackground = true)
@Composable
fun FormularioRegistroPreview(){
    FormularioRegistro()
}
