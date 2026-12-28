package com.example.calculator.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Backspace
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import java.util.Locale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.calculator.Constants
import com.example.calculator.R
import com.example.calculator.ui.Operations
import com.example.calculator.ui.components.AlterButton
import com.example.calculator.ui.components.NumericButton
import com.example.calculator.ui.components.OperationButton
import com.example.calculator.ui.theme.BackgroundColor
import com.example.calculator.ui.theme.BorderColor
import com.example.calculator.ui.theme.CalculatorTheme
import com.example.calculator.ui.theme.CommonPaddingDefault
import com.example.calculator.ui.theme.CommonPaddingMin
import com.example.calculator.ui.theme.CommonPaddingXLarge
import com.example.calculator.ui.theme.Red500
import com.example.calculator.ui.theme.SurfaceColor
import com.example.calculator.ui.theme.Typography

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MainPreview() {
    CalculatorTheme {
        MainView(Modifier.padding(top = 24.dp), onShowMessage = {})
    }
}

@Composable
fun MainView(
    modifier: Modifier,
    onShowMessage: (message: Int) -> Unit
) {
    var operationValue by remember { mutableStateOf("") }
    var resultValue by remember { mutableStateOf("") }

    val operatorMulti = stringResource(R.string.calc_btn_multi)
    val operatorDiv = stringResource(R.string.calc_btn_div)
    val operatorSum = stringResource(R.string.calc_btn_sum)
    val operatorSub = stringResource(R.string.calc_btn_sub)

    val clear = stringResource(R.string.calc_btn_clear)
    val point = stringResource(R.string.calc_btn_point)
    val resolve = stringResource(R.string.calc_btn_resolve)

    val zero = stringResource(R.string.calc_btn_zero)
    val one = stringResource(R.string.calc_btn_one)
    val two = stringResource(R.string.calc_btn_two)
    val three = stringResource(R.string.calc_btn_three)
    val four = stringResource(R.string.calc_btn_four)
    val five = stringResource(R.string.calc_btn_five)
    val six = stringResource(R.string.calc_btn_six)
    val seven = stringResource(R.string.calc_btn_seven)
    val eight = stringResource(R.string.calc_btn_eight)
    val nine = stringResource(R.string.calc_btn_nine)

    val onResolve = { isFromResolve: Boolean ->
        Operations.tryResolve(
            operationValue,
            isFromResolve,
            onShowResolve = { result ->
                resultValue = String.format(Locale.ROOT, "%.2f", result)
                if (resultValue.isNotEmpty() && !isFromResolve) {
                    operationValue = resultValue
                }
            },
            onShowMessage = onShowMessage
        )
    }

    val onOperatorClick = { operator: String ->
        onResolve(false)
        val lastChar = operationValue.lastOrNull()?.toString() ?: ""

        if (operator == Constants.OPERATOR_SUB) {
            if (operationValue.isEmpty() ||
                (lastChar != Constants.OPERATOR_SUB && lastChar != Constants.POINT))
            {
                operationValue += operator
            }
        } else if (operationValue.isNotEmpty() && lastChar != Constants.POINT) {
            operationValue += operator
        }

        if (Operations.canReplaceOperator(operationValue)) {
            val dropCount = if (operationValue.length > 2 &&
                Operations.isMultiDivSum(operationValue[operationValue.length -3].toString())
                ) 3 else 2
            operationValue = operationValue.dropLast(dropCount) + operationValue.takeLast(1)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(bottom = CommonPaddingXLarge)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(SurfaceColor)
        ) {
            OutlinedTextField(
                value = operationValue,
                onValueChange = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(CommonPaddingMin),
                colors = OutlinedTextFieldDefaults.colors(
                    disabledTextColor = Color.White,
                    disabledBorderColor = BorderColor
                ),
                enabled = false
            )

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = resultValue,
                color = Color.White,
                textAlign = TextAlign.End,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = CommonPaddingDefault),
                style = Typography.displayLarge
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            AlterButton(
                text = clear,
                onClick = { operationValue = ""; resultValue = ""},
                aspectRadio = 2f,
                colors = ButtonDefaults.buttonColors(containerColor = Red500),
                weight = 2f
            )
            AlterButton(
                icon = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Backspace,
                        contentDescription = null
                    )
                },
                onClick = { if (operationValue.isNotEmpty()) operationValue = operationValue.dropLast(1) }
            )
            OperationButton(operatorDiv, onClick = { onOperatorClick(operatorDiv) })
        }

        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            NumericButton(seven, onClick = { operationValue += seven })
            NumericButton(eight, onClick = { operationValue += eight })
            NumericButton(nine, onClick = { operationValue += nine })
            OperationButton(operatorMulti, onClick = { onOperatorClick(operatorMulti) })
        }

        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            NumericButton(four, onClick = { operationValue += four })
            NumericButton(five, onClick = { operationValue += five })
            NumericButton(six, onClick = { operationValue += six })
            OperationButton(operatorSub, onClick = { onOperatorClick(operatorSub) })
        }

        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            NumericButton(one, onClick = { operationValue += one })
            NumericButton(two, onClick = { operationValue += two })
            NumericButton(three, onClick = { operationValue += three })
            OperationButton(operatorSum, onClick = { onOperatorClick(operatorSum) })
        }

        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            AlterButton(
                text = point,
                onClick = {
                    if (!operationValue.contains(Constants.POINT)) {
                        operationValue += point
                    } else {
                        val operator = Operations.getOperator(operationValue)
                        val values = Operations.divideOperation(operator, operationValue)

                        if (values.isNotEmpty()) {
                            val numberOne = values[0]!!

                            if (values.size > 1) {
                                val numberTwo = values[1]!!
                                if (!numberTwo.contains(Constants.POINT)) {
                                    operationValue += point
                                }
                            } else if (!numberOne.contains(Constants.POINT)) {
                                operationValue += point
                            }
                        }
                    }
                }
            )
            NumericButton(zero, onClick = { operationValue += zero })
            AlterButton(
                text = resolve,
                onClick = { onResolve(true) },
                aspectRadio = 2f,
                weight = 2f
            )
        }
    }
}