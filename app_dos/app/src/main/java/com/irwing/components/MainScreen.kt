package com.irwing.components

import android.webkit.URLUtil
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.autofill.ContentType
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.irwing.components.ui.theme.CommonPaddingDefault
import com.irwing.components.ui.theme.CommonPaddingMicro
import com.irwing.components.ui.theme.CommonPaddingMin
import com.irwing.components.ui.theme.CommonPaddingNano
import com.irwing.components.ui.theme.ComponentsTheme
import com.irwing.components.ui.theme.ImgSize
import com.irwing.components.ui.theme.Typography


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MainPreview() {
    ComponentsTheme {
        MainView(
            modifier = Modifier.padding(top = 24.dp),
            onContinueEvent = {}
        )
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun MainView(
    modifier: Modifier,
    onContinueEvent: (message: String) -> Unit
) {
    var skipAd by remember { mutableStateOf(true) }

    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
    ) {
        Card(
            modifier = modifier
                .padding(CommonPaddingMin)
                .fillMaxWidth()
        ) {
            CardContent(
                onSkipAd = { skipAd = !skipAd },
                onContinueEvent = onContinueEvent
            )
        }

        if (skipAd) {
            ElevatedCard(
                modifier = modifier
                    .padding(CommonPaddingMin)
                    .fillMaxWidth(),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = CommonPaddingMicro
                )
            ) {
                CardContent(
                    onSkipAd = { skipAd = !skipAd },
                    onContinueEvent = {}
                )
            }
        }

//        OutlinedCard(
//            modifier = modifier
//                .padding(CommonPaddingMin)
//                .fillMaxWidth(),
//            border = BorderStroke(
//                CommonPaddingNano,
//                MaterialTheme.colorScheme.primary
//            )
//        ) {
//            CardContent()
//        }

        var urlValue by remember { mutableStateOf("") }

        Card(
            modifier = Modifier
                .padding(CommonPaddingMin)
                .fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                GlideImage(
                    model = urlValue.ifEmpty { "https://as2.ftcdn.net/v2/jpg/19/57/79/81/1000_F_1957798138_ejofuudQdYZO4YelvZ9KcAYzTXLagqEd.jpg" },
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(128.dp)
                        .background(Color.Blue),
                    contentScale = ContentScale.Crop
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(CommonPaddingDefault)
                ) {
                    TextField(
                        value = urlValue,
                        onValueChange = { urlValue = it },
                        modifier = Modifier
                            .fillMaxWidth(),
                        maxLines = 2,
                        label = {
                            Text(text = stringResource(R.string.textfiel_image_url))
                        },
                        trailingIcon = {
                            if (urlValue.isNotEmpty()) {
                                Icon(
                                    Icons.Default.Clear,
                                    contentDescription = null,
                                    modifier = Modifier
                                        .clickable {
                                            urlValue = ""
                                        }
                                )
                            }
                        },
                        isError = urlValue.isNotEmpty() && !URLUtil.isValidUrl(urlValue),
                        supportingText = {
                            Text(text = if (urlValue.isNotEmpty() && !URLUtil.isValidUrl(urlValue)) stringResource(
                                R.string.textfield_message_invalid_url
                            ) else stringResource(R.string.textfield_message_error_required))
                        }
                    )

                    var emailValue by remember { mutableStateOf("") }

                    OutlinedTextField(
                        value = emailValue,
                        onValueChange = { emailValue = it },
                        modifier = Modifier
                            .fillMaxWidth(),
                        label = {
                            Text(text = stringResource(R.string.textfield_email))
                        },
                        trailingIcon = {
                            if (emailValue.isNotEmpty()) {
                                Icon(
                                    Icons.Default.Clear,
                                    contentDescription = null,
                                    modifier = Modifier
                                        .clickable {
                                            emailValue = ""
                                        }
                                )
                            }
                        },
//                        maxLines = 1
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email
                        )
                    )

                    var passwordValue by remember { mutableStateOf("") }
                    var isPasswordVisible by remember { mutableStateOf(false) }

                    OutlinedTextField(
                        value = passwordValue,
                        onValueChange = { passwordValue = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = CommonPaddingDefault),
                        trailingIcon = {
                            Icon(
                                imageVector = if (isPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                contentDescription = null,
                                modifier = Modifier.clickable { isPasswordVisible = !isPasswordVisible }
                            )
                        },
                        singleLine = true,
                        visualTransformation = if (isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation()
                    )

                }
            }
        }
    }
}

@Composable
fun CardContent(
    onSkipAd:() -> Unit,
    onContinueEvent: (message: String) -> Unit
) {
    ConstraintLayout(
        modifier = Modifier
            .fillMaxWidth()
            .padding(CommonPaddingDefault)
    ) {
        val (imgCard, textTitle, textDescription, buttonBuy, buttonSkip) = createRefs()

        Image(
            painter = painterResource(R.drawable.microsoft_logo),
            contentDescription = null,
            modifier = Modifier
                .constrainAs(imgCard) {
                    start.linkTo(parent.start)
                    top.linkTo(parent.top)
                }
                .size(ImgSize)
                .background(Color.White)
        )

        Text(
            text = stringResource(R.string.black_friday),
            modifier = Modifier
                .constrainAs(textTitle) {
                    start.linkTo(imgCard.end, margin = CommonPaddingDefault)
                    end.linkTo(parent.end)
                    top.linkTo(imgCard.top)
                    width = Dimension.fillToConstraints
                },
            style = Typography.headlineSmall
        )
        Text(
            text = stringResource(R.string.black_friday_description),
            modifier = Modifier
                .constrainAs(textDescription) {
                    start.linkTo(textTitle.start)
                    end.linkTo(textTitle.end)
                    top.linkTo(textTitle.bottom)
                    bottom.linkTo(imgCard.bottom)
                    width = Dimension.fillToConstraints
                },
            maxLines = 3,
            overflow = TextOverflow.Ellipsis,
            style = Typography.bodySmall
        )

        val buyMessage = stringResource(R.string.btn_buy)

        Button(
            onClick = { onContinueEvent(buyMessage) },
            modifier = Modifier
                .constrainAs(buttonBuy) {
                    end.linkTo(parent.end)
                    top.linkTo(textDescription.bottom, margin = CommonPaddingMin)
                    bottom.linkTo(parent.bottom)
            }
        ) {
            Icon(
                imageVector = Icons.Default.ShoppingCart,
                contentDescription = null
            )
            Text(text = stringResource(R.string.btn_buy))
        }

        OutlinedButton(
            onClick = onSkipAd,
            modifier = Modifier
                .constrainAs(buttonSkip) {
                    end.linkTo(buttonBuy.start, margin = CommonPaddingMin)
                    top.linkTo(buttonBuy.top)
                }
        ) {
            Icon(
                imageVector = Icons.Default.SkipNext,
                contentDescription = null
            )
            Text(text = stringResource(R.string.btn_skip))
        }
    }
}