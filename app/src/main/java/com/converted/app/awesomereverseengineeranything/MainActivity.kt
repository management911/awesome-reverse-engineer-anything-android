package com.converted.app.awesomereverseengineeranything

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.converted.app.awesomereverseengineeranything.ui.AppScreen
import com.converted.app.awesomereverseengineeranything.ui.AppViewModel
import com.converted.app.awesomereverseengineeranything.ui.theme.AwesomeReverseEngineerAnythingTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AwesomeReverseEngineerAnythingTheme {
                val viewModel: AppViewModel = viewModel()
                AppScreen(viewModel = viewModel)
            }
        }
    }
}