package com.irwing.layouts

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.irwing.layouts.ui.theme.LayoutsTheme

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun BoxPreview() {
    LayoutsTheme {
        BoxView(Modifier.padding(top = 24.dp))
    }
}

@Composable
fun BoxView(modifier: Modifier = Modifier) {
    Box(
        modifier
            .fillMaxSize()
            .padding(16.dp)
            .background(Color.Red)
    ) {
        ImageLogo()
        TextTest()

        Text(
            text = "Centrar Texto",
            modifier = Modifier
                .align(Alignment.Center)
                .background(Color.Green)
                .padding(16.dp)
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
//                .background(Color.Cyan)
                .padding(8.dp),
            contentAlignment = Alignment.BottomEnd
        ) {
            Image(
                imageVector = Icons.Default.PlayArrow,
                contentDescription = "Play"
            )
            Image(
                imageVector = Icons.Default.Share,
                contentDescription = "Compartir",
                modifier = Modifier.padding(end = 24.dp)
            )
        }
    }
}