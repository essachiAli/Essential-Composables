package com.solicode.essential_composables

import android.os.Bundle

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.solicode.essential_composables.ui.MainScreen
import com.solicode.essential_composables.ui.theme.EssentialComposablesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { EssentialComposablesTheme { MainScreen() } }

    }
}