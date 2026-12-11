package com.irwing.layouts

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.irwing.layouts.ui.theme.LayoutsTheme

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ConstraintPreview() {
    LayoutsTheme {
        ConstraintView(Modifier.padding(top = 24.dp))
    }
}

@Composable
fun ConstraintView(modifier: Modifier) {
    ConstraintLayout(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Green)
    ) {
        val (textCenter, imgPhoto, imgAmazon, iconPlay, iconShare) = createRefs()

        Text(
            text = "Constraint",
            color = Color.White,
            modifier = Modifier
                .constrainAs(textCenter) {
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    top.linkTo(parent.top)
                    bottom.linkTo(parent.bottom)
                }
                .background(Color.Blue)
                .padding(16.dp)
        )

        Image(
            painter = painterResource(R.drawable.ic_launcher_foreground),
            contentDescription = null,
            modifier = Modifier
                .constrainAs(imgPhoto) {
                    end.linkTo(parent.end, margin = 16.dp)
                    top.linkTo(parent.top, margin = 16.dp)
                }
                .background(Color.DarkGray)
        )

        Image(
            painter = painterResource(R.drawable.amazon_logo),
            contentDescription = null,
            modifier = Modifier
                .constrainAs(imgAmazon) {
                    start.linkTo(parent.start, margin = 16.dp)
                    end.linkTo(imgPhoto.start, margin = 16.dp)
                    top.linkTo(imgPhoto.top)
                    bottom.linkTo(imgPhoto.bottom)
                    width = Dimension.fillToConstraints
                    height = Dimension.fillToConstraints

                }
                .background(Color.White)
        )

        Image(
            imageVector = Icons.Default.PlayArrow,
            contentDescription = "Play",
            modifier = Modifier
                .constrainAs(iconPlay) {
                    end.linkTo(imgAmazon.end)
                    bottom.linkTo(imgAmazon.bottom)
                }
        )
        Image(
            imageVector = Icons.Default.Share,
            contentDescription = "Compartir",
            modifier = Modifier
                .constrainAs(iconShare) {
                    end.linkTo(iconPlay.start)
                    bottom.linkTo(iconPlay.bottom)
                }
        )
    }
}