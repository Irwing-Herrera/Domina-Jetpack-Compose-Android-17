package com.irwing.components

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.irwing.components.ui.theme.ComponentsTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val scope = rememberCoroutineScope()
            val snackbarHS = remember { SnackbarHostState() }
            val recordMessage = stringResource(R.string.message_record)

            ComponentsTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    snackbarHost = { SnackbarHost(hostState = snackbarHS) }
                ) { innerPadding ->
                    MainView(
                        modifier = Modifier.padding(innerPadding),
                        onContinueEvent = { message ->
                            scope.launch {
                                val result = snackbarHS.showSnackbar(
                                    message = message,
                                    actionLabel = recordMessage,
                                    duration = SnackbarDuration.Indefinite
                                )

                                when(result) {
                                    SnackbarResult.ActionPerformed -> {
                                        Toast.makeText(
                                            this@MainActivity,
                                            recordMessage,
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                    SnackbarResult.Dismissed -> {}
                                }
                            }
                        }
                    )
                }
            }
        }
    }
}