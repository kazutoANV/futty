package uz.futty.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import uz.futty.app.ui.FuttyApp
import uz.futty.app.ui.theme.FuttyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FuttyTheme {
                FuttyApp()
            }
        }
    }
}
