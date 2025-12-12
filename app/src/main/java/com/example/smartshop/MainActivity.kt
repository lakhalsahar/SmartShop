package com.example.smartshop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.example.smartshop.auth.AuthScreen
import com.example.smartshop.ui.theme.HomeScreen
import com.example.smartshop.ui.theme.SmartShopTheme
import com.google.firebase.auth.FirebaseAuth

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val auth = FirebaseAuth.getInstance()

        setContent {
            SmartShopTheme {
                var isLoggedIn by remember { mutableStateOf(auth.currentUser != null) }

                if (isLoggedIn) {
                    HomeScreen()
                } else {
                    AuthScreen(
                        onLoginSuccess = { isLoggedIn = true }
                    )
                }
            }
        }
    }
}
