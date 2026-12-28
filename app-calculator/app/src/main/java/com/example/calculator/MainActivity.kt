package com.example.calculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import com.example.calculator.ui.theme.BackgroundColor
import com.example.calculator.ui.theme.CalculatorTheme
import com.example.calculator.ui.view.MainView
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculatorTheme {

                val scope = rememberCoroutineScope()
                val snackbarHS = remember { SnackbarHostState() }

                Scaffold(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(BackgroundColor),
                    snackbarHost = {
                        SnackbarHost(hostState = snackbarHS)
                    }
                ) { innerPadding ->
                    MainView(
                        Modifier.padding(innerPadding),
                        onShowMessage = { message ->
                            scope.launch {
                                snackbarHS.showSnackbar(getString(message))
                            }
                        }
                    )
                }
            }
        }
    }
}