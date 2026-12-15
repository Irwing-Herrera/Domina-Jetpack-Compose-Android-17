package com.irwing.counter

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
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
            count = 0,
            onSetCount = {},
        )
    }
}

@Composable
fun MainView(
    modifier: Modifier = Modifier,
    count: Int,
    onSetCount: (count: Int) -> Unit
) {
    var countValue by remember { mutableIntStateOf(count) }

    ConstraintLayout(
        modifier = modifier.fillMaxSize(),
    ) {
        val (textCount, btnPlus) = createRefs()

        ButtonStyle(
            onClick = {
                countValue++
                onSetCount(countValue)
            },
            onLongClick = { countValue = 0; onSetCount(countValue) },
            modifier = Modifier.constrainAs(btnPlus) {
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                top.linkTo(parent.top)
                bottom.linkTo(parent.bottom)
            },
        )

        Text(
            text = countValue.toString(),
            modifier = Modifier.constrainAs(textCount) {
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                top.linkTo(parent.top)
                bottom.linkTo(btnPlus.top)
            },
            style = Typography.displayLarge,
        )
    }
}