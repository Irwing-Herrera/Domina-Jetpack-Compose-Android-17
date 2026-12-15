package com.irwing.counter

import android.os.Bundle
import android.os.PersistableBundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.irwing.counter.ui.theme.CounterTheme

class MainActivity : ComponentActivity() {

    var count: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CounterTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainView(
                        modifier = Modifier.padding(innerPadding),
                        count = count,
                        onSetCount = { currentCount ->
                            count = currentCount
                        }
                    )
                }
            }
        }

        Log.i("CounterTAG", "onCreate: ")
    }

    override fun onStart() {
        super.onStart()
        Log.i("CounterTAG", "onStart: ")
    }

    override fun onResume() {
        super.onResume()
        Log.i("CounterTAG", "onResume: ")
        Log.i("CounterTAG", "Count: $count")
    }

    override fun onPause() {
        super.onPause()
        Log.i("CounterTAG", "onPause: ")
    }

    override fun onStop() {
        super.onStop()
        Log.i("CounterTAG", "onStop: ")
    }

    override fun onRestart() {
        super.onRestart()
        Log.i("CounterTAG", "onRestart: ")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.i("CounterTAG", "onDestroy: ")
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt(PARAM_COUNT, count)
        super.onSaveInstanceState(outState)
        Log.i("CounterTAG", "onSaveInstanceState: ")
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        count = savedInstanceState.getInt(PARAM_COUNT)
        super.onRestoreInstanceState(savedInstanceState)
        Log.i("CounterTAG", "onRestoreInstanceState: ")
    }

    companion object {
        const val PARAM_COUNT: String = "param_count"
    }
}