package com.madhur.omdbassignment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.madhur.omdbassignment.ui.navigation.NavGraph
import com.madhur.omdbassignment.ui.theme.OMDBAssignmentTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OMDBAssignmentTheme(dynamicColor = false) {
                val navController = rememberNavController()
                NavGraph(navController = navController)
            }
        }
    }
}
