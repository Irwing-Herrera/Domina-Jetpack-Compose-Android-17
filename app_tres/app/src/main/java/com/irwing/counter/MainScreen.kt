package com.irwing.counter

import android.R
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import com.irwing.counter.ui.theme.CounterTheme
import com.irwing.counter.ui.theme.Typography

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MainPreview() {
    CounterTheme {
        MainView(
            modifier = Modifier.padding(top = 24.dp),
        )
    }
}

@Composable
fun MainView(modifier: Modifier) {

    var countValue by remember { mutableIntStateOf(0) }

    ConstraintLayout(
        modifier = modifier
            .fillMaxSize()
    ) {
        val (textCount, btnPlus) = createRefs()

        ButtonStyle(
            onClick = { countValue++ },
            onLongClick = { countValue = 0 },
            modifier = Modifier.constrainAs(btnPlus) {
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                top.linkTo(parent.top)
                bottom.linkTo(parent.bottom)
            }
        ) 
        

        Text(
            text = "$countValue",
            modifier = Modifier.constrainAs(textCount) {
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                top.linkTo(parent.top)
                bottom.linkTo(btnPlus.top)
            },
            style = Typography.displayLarge
        )
    }
}