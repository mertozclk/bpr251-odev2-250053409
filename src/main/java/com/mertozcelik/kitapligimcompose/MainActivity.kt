package com.mertozcelik.kitapligimcompose

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mertozcelik.kitapligimcompose.ui.theme.KitapligimComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val kimlikSatiri = "BPR251 Ödev 2 | Mert Özçelik | 250053409"
        Log.i("ODEV", kimlikSatiri)

        setContent {
            KitapligimComposeTheme {
                val viewModel: KitapViewModel = viewModel()
                KitapligimNavHost(
                    viewModel = viewModel,
                    kimlikSatiri = kimlikSatiri
                )
            }
        }
    }
}