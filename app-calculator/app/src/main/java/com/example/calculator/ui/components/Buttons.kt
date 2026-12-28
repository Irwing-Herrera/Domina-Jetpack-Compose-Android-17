package com.example.calculator.ui.components

import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.calculator.ui.theme.ButtonFontSize
import com.example.calculator.ui.theme.CalculatorTheme
import com.example.calculator.ui.theme.CommonPaddingMin
import com.example.calculator.ui.theme.LightBlue
import com.example.calculator.ui.theme.Orange500
import com.example.calculator.ui.theme.Teal800

@Preview(showBackground = true)
@Composable
fun CalculatorButtonPreview() {
    CalculatorTheme {
        CalculatorButton(
            Modifier.padding(top = 24.dp),
            text = "1",
            icon = {},
            colors = ButtonDefaults.buttonColors(),
            onClick = { }
        )
    }
}

@Composable
fun CalculatorButton(
    modifier: Modifier,
    text: String? = null,
    icon: @Composable (() -> Unit)? = null,
    colors: ButtonColors,
    aspectRadio: Float = 1f,
    shape: Shape = CircleShape,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        colors = colors,
        modifier = modifier
            .aspectRatio(aspectRadio)
            .padding(CommonPaddingMin),
        shape = shape
    ) {
        text?.let {
            Text(
                text = it,
                fontSize = ButtonFontSize,
                color = Color.White
            )
        }
        icon?.invoke()
    }
}

@Composable
fun RowScope.NumericButton(
    text: String,
    onClick: () -> Unit
) {
    CalculatorButton(
        modifier = Modifier.weight(1f),
        text = text,
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = Teal800)
    )
}

@Composable
fun RowScope.OperationButton(
    text: String,
    onClick: () -> Unit
) {
    CalculatorButton(
        modifier = Modifier.weight(1f),
        text = text,
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = Orange500)
    )
}

@Composable
fun RowScope.AlterButton(
    text: String? = null,
    icon: @Composable (() -> Unit)? = null,
    weight: Float = 1f,
    aspectRadio: Float = 1f,
    colors: ButtonColors = ButtonDefaults.buttonColors(containerColor = LightBlue),
    onClick: () -> Unit
) {
    CalculatorButton(
        modifier = Modifier.weight(weight),
        text = text,
        icon = icon,
        onClick = onClick,
        colors = colors,
        aspectRadio = aspectRadio
    )
}