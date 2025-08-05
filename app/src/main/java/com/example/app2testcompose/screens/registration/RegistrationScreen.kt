package com.example.app2testcompose.screens.registration

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Checkbox
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.app2testcompose.ui.colorButton
import com.example.app2testcompose.ui.colorTextButton
import com.example.app2testcompose.ui.colorTitleText

@Composable
fun RegistrationScreen(
    navController: NavController,
    snackbarHostState: SnackbarHostState,
    viewModel: RegistrationViewModel = hiltViewModel()
){

    val toastMessage by viewModel.toastMessage.collectAsState()

    var login by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    val loginIsNotEmpty = login.isNotEmpty()
    val isLengthValid = password.length >= 8
    val hasDigit = password.any { it.isDigit() }
    val hasUppercase = password.any { it.isUpperCase() }

    val isEnableButtonReg = isLengthValid && hasDigit && hasUppercase && loginIsNotEmpty
    val isAlphaButtonReg = if(isLengthValid && hasDigit && hasUppercase && loginIsNotEmpty) 1.0f else 0.7f

    LaunchedEffect(toastMessage) {
        toastMessage?.let {
            navController.popBackStack()
            snackbarHostState.showSnackbar(it)
        }
    }

    Box(modifier = Modifier.fillMaxSize()){
        Column(modifier = Modifier.fillMaxSize().background(Color.White)) {

            Box(modifier = Modifier.fillMaxWidth().wrapContentHeight()){
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    FloatingActionButton(
                        onClick = {},
                        modifier = Modifier.padding(10.dp).size(30.dp),
                        contentColor = colorTextButton,
                        containerColor = colorButton
                    ) {
                        Icon(Icons.Default.ArrowBackIosNew, contentDescription = "back")
                    }

                    Text(
                        text = "Registration",
                        fontSize = 22.sp,
                        color = colorTitleText,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.weight(1f).padding(10.dp)
                    )

                    Spacer(modifier = Modifier.padding(10.dp).width(30.dp))

                }
            }

            Box(modifier = Modifier.fillMaxSize()){
                Column(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(horizontal = 10.dp)
                        .fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = login,
                        onValueChange = { login = it },
                        label = { Text("come up with a login") },
                        modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = password,
                        visualTransformation = if(passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        onValueChange = { password = it },
                        label = { Text("come up with a password") },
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
                        onClick = { viewModel.checkLoginAndPassword(login, password) },
                        enabled = isEnableButtonReg,
                        modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp).alpha(isAlphaButtonReg),
                        colors = ButtonDefaults.buttonColors(
                            contentColor = colorTextButton,
                            containerColor = colorButton
                        )){
                        Text(text = "register", fontSize = 18.sp)
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Password must contain:",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )

                    PasswordRuleItem(checked = isLengthValid, text = "At least 8 characters")
                    PasswordRuleItem(checked = hasDigit, text = "At least one digit")
                    PasswordRuleItem(checked = hasUppercase, text = "At least one uppercase letter")

                }
            }

        }
        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }

}

@Composable
fun PasswordRuleItem(checked: Boolean, text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
    ) {
        Checkbox(checked = checked, onCheckedChange = null)
        Text(text = text)
    }
}

@Preview
@Composable
fun PreviewRegistrationScreen(){

    val snackbarHostState = remember { SnackbarHostState() }

    var login by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    val loginIsNotEmpty = login.isNotEmpty()
    val isLengthValid = password.length >= 8
    val hasDigit = password.any { it.isDigit() }
    val hasUppercase = password.any { it.isUpperCase() }

    Box(modifier = Modifier.fillMaxSize()){
        Column(modifier = Modifier.fillMaxSize().background(Color.White)) {

            Box(modifier = Modifier.fillMaxWidth().wrapContentHeight()){
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    FloatingActionButton(
                        onClick = {},
                        modifier = Modifier.padding(10.dp).size(30.dp),
                        contentColor = colorTextButton,
                        containerColor = colorButton
                    ) {
                        Icon(Icons.Default.ArrowBackIosNew, contentDescription = "back")
                    }


                    Text(
                        text = "Registration",
                        fontSize = 22.sp,
                        color = colorTitleText,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.weight(1f).padding(10.dp)
                    )

                    Spacer(modifier = Modifier.padding(10.dp).width(30.dp))

                }
            }

            Box(modifier = Modifier.fillMaxSize()){
                Column(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(horizontal = 10.dp)
                        .fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = login,
                        onValueChange = { login = it },
                        label = { Text("come up with a login") },
                        modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = password,
                        visualTransformation = if(passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        onValueChange = { password = it },
                        label = { Text("come up with a password") },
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
                        Text(text = "register", fontSize = 18.sp)
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Password must contain:",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )

                    PasswordRuleItem(checked = isLengthValid, text = "At least 8 characters")
                    PasswordRuleItem(checked = hasDigit, text = "At least one digit")
                    PasswordRuleItem(checked = hasUppercase, text = "At least one uppercase letter")

                }
            }

        }
        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter))
    }
}
