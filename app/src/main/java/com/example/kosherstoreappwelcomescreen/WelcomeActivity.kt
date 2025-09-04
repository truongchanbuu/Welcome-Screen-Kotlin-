package com.example.kosherstoreappwelcomescreen

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Apps
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.kosherstore.ui.theme.AppTheme
import com.example.kosherstoreappwelcomescreen.ui.welcome.OnboardingPage
import com.example.kosherstoreappwelcomescreen.ui.welcome.WelcomeScreen

class WelcomeActivity : ComponentActivity() {

    private fun goToLoginAndClearTask() {
        val i = Intent(this, LoginActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
        }
        startActivity(i)
        finish()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AppTheme  {
                var loading by remember { mutableStateOf(true) }
                var loggedIn by remember { mutableStateOf(false) }

                LaunchedEffect(Unit) {
                    loggedIn = SessionStore.isLoggedIn(this@WelcomeActivity)
                    loading = false
                    if (loggedIn) goToLoginAndClearTask()
                }

                Surface(color = MaterialTheme.colorScheme.surface) {
                    if (loading) {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator()
                        }
                    } else {
                        val pages = listOf(
                            OnboardingPage(
                                title = "Curated apps",
                                description = "Only the apps you approve appear in your store.",
                                icon = Icons.Outlined.Apps
                            ),
                            OnboardingPage(
                                title = "Safe & simple",
                                description = "No clutter. No ads. A focused, private catalog.",
                                icon = Icons.Outlined.Lock
                            ),
                            OnboardingPage(
                                title = "Ready to sign in?",
                                description = "Continue to your existing login to access apps.",
                                icon = Icons.Outlined.Person
                            )
                        )

                        WelcomeScreen(
                            pages = pages,
                            onSkip = { goToLoginAndClearTask() },
                            onDone = { goToLoginAndClearTask() }
                        )
                    }
                }
            }
        }
    }
}
