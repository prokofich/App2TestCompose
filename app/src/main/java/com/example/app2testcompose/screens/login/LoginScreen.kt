package com.example.app2testcompose.screens.login

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.app2testcompose.model.Screen
import com.example.app2testcompose.ui.colorButton
import com.example.app2testcompose.ui.colorTextButton
import com.example.app2testcompose.ui.colorTitleText

@Composable
fun LoginScreen(navController: NavController){

    val snackbarHostState = remember { SnackbarHostState() }

    var login by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()){
        Column(modifier = Modifier.fillMaxSize().background(Color.White), verticalArrangement = Arrangement.SpaceBetween) {

            Box(modifier = Modifier.fillMaxWidth().height(100.dp),){
                Text(
                    text = "Login",
                    fontSize = 22.sp,
                    color = colorTitleText,
                    modifier = Modifier.align(Alignment.TopCenter).padding(top = 10.dp)
                )
            }

            Box(modifier = Modifier.fillMaxWidth().height(200.dp)){
                Column {
                    OutlinedTextField(
                        value = login,
                        onValueChange = { login = it },
                        label = { Text("Enter your login") },
                        modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = password,
                        visualTransformation = if(passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        onValueChange = { password = it },
                        label = { Text("Enter your password") },
                        modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp),
                        trailingIcon = {
                            val image = if (passwordVisible)
                                Icons.Filled.Visibility
                            else Icons.Filled.VisibilityOff

                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                Icon(imageVector = image, contentDescription = if (passwordVisible) "Hide password" else "Show password")
                            }
                        }
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Button(
                        onClick = {},
                        modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp),
                        colors = ButtonDefaults.buttonColors(
                            contentColor = colorTextButton,
                            containerColor = colorButton
                        )){
                        Text(
                            text = "enter",
                            fontSize = 18.sp
                        )
                    }
                }
            }

            Box(modifier = Modifier.fillMaxWidth().height(100.dp)){
                Text(
                    text = "Create account",
                    modifier = Modifier.padding(10.dp).align(Alignment.Center).clickable{
                        navController.navigate(Screen.RegistrationScreen.route)
                    },
                    textAlign = TextAlign.Center,
                )
            }

        }
        SnackbarHost(hostState = snackbarHostState, modifier = Modifier.align(Alignment.BottomCenter))
    }
}

@Preview
@Composable
fun LoginScreen(){

    val snackbarHostState = remember { SnackbarHostState() }

    var login by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()){
        Column(modifier = Modifier.fillMaxSize().background(Color.White), verticalArrangement = Arrangement.SpaceBetween) {

            Box(modifier = Modifier.fillMaxWidth().height(100.dp),){
                Text(
                    text = "Login",
                    fontSize = 22.sp,
                    color = colorTitleText,
                    modifier = Modifier.align(Alignment.TopCenter).padding(top = 10.dp)
                )
            }

            Box(modifier = Modifier.fillMaxWidth().height(200.dp)){
                Column {
                    OutlinedTextField(
                        value = login,
                        onValueChange = { login = it },
                        label = { Text("Enter your login") },
                        modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = password,
                        visualTransformation = if(passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        onValueChange = { password = it },
                        label = { Text("Enter your password") },
                        modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp),
                        trailingIcon = {
                            val image = if (passwordVisible)
                                Icons.Filled.Visibility
                            else Icons.Filled.VisibilityOff

                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                Icon(imageVector = image, contentDescription = if (passwordVisible) "Hide password" else "Show password")
                            }
                        }
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Button(
                        onClick = {},
                        modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp),
                        colors = ButtonDefaults.buttonColors(
                            contentColor = colorTextButton,
                            containerColor = colorButton
                        )){
                        Text(
                            text = "enter",
                            fontSize = 18.sp
                        )
                    }
                }
            }

            Box(modifier = Modifier.fillMaxWidth().height(100.dp)){
                Text(
                    text = "Create account",
                    modifier = Modifier.padding(10.dp).align(Alignment.Center).clickable{

                    },
                    textAlign = TextAlign.Center,
                )
            }

        }
        SnackbarHost(hostState = snackbarHostState, modifier = Modifier.align(Alignment.BottomCenter))
    }
}


