package com.irwing.layouts

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun ImageLogo() {
    Image(
        painter = painterResource(R.drawable.amazon_logo),
        contentDescription = "Logo de Amazon",
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .background(Color.White)
    )
}

@Preview
@Composable
fun ImagePreview() {
    ImageLogo()
}

@Composable
fun TextTest(modifier: Modifier = Modifier) {
    Text(
        text = "Hola Mundo",
        modifier = modifier
            //.clip(CircleShape)
            .background(MaterialTheme.colorScheme.primary, CircleShape)
            .padding(
                vertical = 8.dp,
                horizontal = 16.dp
            ),
        color = Color.White

    )
}

@Preview()
@Composable
fun TextPreview() {
    TextTest()
}