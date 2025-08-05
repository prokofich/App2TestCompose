package com.example.app2testcompose.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.app2testcompose.ui.colorButton
import com.example.app2testcompose.ui.colorTextButton
import com.example.app2testcompose.ui.colorTitleText

@Composable
fun TopHeaderTextWithSettings(headerText: String){
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Spacer(modifier = Modifier.padding(10.dp).width(30.dp))

        Text(
            text = headerText,
            fontSize = 22.sp,
            color = colorTitleText,
            textAlign = TextAlign.Center,
            modifier = Modifier.weight(1f).padding(10.dp)
        )

        FloatingActionButton(
            onClick = {},
            modifier = Modifier.padding(10.dp).size(30.dp),
            contentColor = colorTextButton,
            containerColor = colorButton
        ) {
            Icon(Icons.Default.Settings, contentDescription = "settings")
        }

    }
}

@Preview
@Composable
fun test1(){
    TopHeaderTextWithSettings("мой текст")
}
