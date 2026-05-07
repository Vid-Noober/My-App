package kh.com.brovid.mediumtopappbar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import kh.com.brovid.mediumtopappbar.Component.ScreenBottomBar

import kh.com.brovid.mediumtopappbar.feature.Home.ScreenHome
import kh.com.brovid.mediumtopappbar.navigation.AppNavigation

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ScreenHome()


        }
    }
}


