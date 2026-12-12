package org.ies.tierno.app_android.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFrom
import androidx.compose.foundation.layout.paddingFromBaseline
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Password
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.ies.tierno.app_android.R

class Register : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    @Preview
    @Composable
    fun register() {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(25.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = R.drawable.bookora_icon),
                    contentDescription = "Logo principal de la marca",
                    modifier = Modifier
                        .height(80.dp)
                        .fillMaxWidth()
                )
            }


            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = R.drawable.bookora_logo),
                    contentDescription = "Logo principal de la marca",
                    modifier = Modifier
                        .height(80.dp)
                        .fillMaxWidth()
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 25.dp),
            ) {
                Text(
                    text = "Tu próximo destino empieza aquí",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.Gray
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                campoNombre()
            }


            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                campoCorreo()
            }
            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                campoContraseña()
            }

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                campoContraseñaRepeat()
            }


            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Button(
                    onClick = {},
                    colors = ButtonColors(
                        containerColor = Color(0xFF1B72C8),
                        disabledContentColor = Color.White,
                        contentColor = Color.White,
                        disabledContainerColor = Color.Gray
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(25)
                ) {
                    Text("Iniciar sesión")
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "¿Ya tienes cuenta?"
                )

                TextButton(
                    onClick = {},
                    contentPadding = PaddingValues(5.dp)
                ) {
                    Text(
                        text = "Inicia sesión",
                        textAlign = TextAlign.Start,
                        color = Color(0xFF1B72C8)
                    )
                }

            }
        }
    }


    @Composable
    fun campoNombre() {
        var nombre by remember { mutableStateOf("") }

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Color.Gray,
                focusedBorderColor = Color(0xFF1B72C8),
                errorBorderColor = Color.Red,
                unfocusedContainerColor = Color.White,
                unfocusedTextColor = Color.LightGray,
                focusedTextColor = Color.Black,
                focusedLabelColor = Color(0xFF1B72C8),
                unfocusedLabelColor = Color.Gray,
                cursorColor = Color(0xFF1B72C8)
            ),
            modifier = Modifier
                .padding(bottom = 15.dp)
                .fillMaxWidth(),
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Logo de usuario"
                )
            }
        )
    }

    @Composable
    fun campoCorreo() {
        var correo by remember { mutableStateOf("") }

        OutlinedTextField(
            value = correo,
            onValueChange = { correo = it },
            label = { Text("Correo electrónico") },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Color.Gray,
                focusedBorderColor = Color(0xFF1B72C8),
                errorBorderColor = Color.Red,
                unfocusedContainerColor = Color.White,
                unfocusedTextColor = Color.LightGray,
                focusedTextColor = Color.Black,
                focusedLabelColor = Color(0xFF1B72C8),
                unfocusedLabelColor = Color.Gray,
                cursorColor = Color(0xFF1B72C8)
            ),
            modifier = Modifier
                .padding(bottom = 15.dp)
                .fillMaxWidth(),
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription = "Logo de correo"
                )
            }
        )
    }

    @Composable
    fun campoContraseña() {
        var password by remember { mutableStateOf("") }
        var passwordVisible by remember { mutableStateOf(false) }

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Contraseña") },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 15.dp),
            // Si passwordVisible está en true se verán los caracteres, si no, puntos.
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Color.Gray,
                focusedBorderColor = Color(0xFF1B72C8),
                errorBorderColor = Color.Red,
                unfocusedContainerColor = Color.White,
                unfocusedTextColor = Color.LightGray,
                focusedTextColor = Color.Black,
                focusedLabelColor = Color(0xFF1B72C8),
                unfocusedLabelColor = Color.Gray,
                cursorColor = Color(0xFF1B72C8)
            ),
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Password,
                    contentDescription = "Logo de contraseña"
                )
            },
            trailingIcon = {
                // Si passwordVisible está en true, se muestra el logo del ojo normal, si no, el ojo tachado
                val icono =
                    if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                val descripcion =
                    if (passwordVisible) "Ocultar contraseña" else "Mostrar contraseña"

                IconButton(
                    // Aquí permito que al pulsar sobre el ojo cambie de estado, lo que a su vez cambiará de logo
                    onClick = { passwordVisible = !passwordVisible }
                ) {
                    Icon(
                        imageVector = icono,
                        contentDescription = descripcion
                    )
                }
            }
        )
    }

    @Composable
    fun campoContraseñaRepeat() {
        var passwordRepeat by remember { mutableStateOf("") }
        var passwordVisibleRepeat by remember { mutableStateOf(false) }

        OutlinedTextField(
            value = passwordRepeat,
            onValueChange = { passwordRepeat = it },
            label = { Text("Confirma tu contraseña") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth().padding(bottom = 15.dp),
            // Si passwordVisible está en true se verán los caracteres, si no, puntos.
            visualTransformation = if (passwordVisibleRepeat) VisualTransformation.None else PasswordVisualTransformation(),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Color.Gray,
                focusedBorderColor = Color(0xFF1B72C8),
                errorBorderColor = Color.Red,
                unfocusedContainerColor = Color.White,
                unfocusedTextColor = Color.LightGray,
                focusedTextColor = Color.Black,
                focusedLabelColor = Color(0xFF1B72C8),
                unfocusedLabelColor = Color.Gray,
                cursorColor = Color(0xFF1B72C8)
            ),
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Password,
                    contentDescription = "Logo de contraseña"
                )
            },
            trailingIcon = {
                // Si passwordVisible está en true, se muestra el logo del ojo normal, si no, el ojo tachado
                val icono =
                    if (passwordVisibleRepeat) Icons.Default.Visibility else Icons.Default.VisibilityOff
                val descripcion =
                    if (passwordVisibleRepeat) "Ocultar contraseña" else "Mostrar contraseña"

                IconButton(
                    // Aquí permito que al pulsar sobre el ojo cambie de estado, lo que a su vez cambiará de logo
                    onClick = { passwordVisibleRepeat = !passwordVisibleRepeat }
                ) {
                    Icon(
                        imageVector = icono,
                        contentDescription = descripcion
                    )
                }
            }
        )
    }
}