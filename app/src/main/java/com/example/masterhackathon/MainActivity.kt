package com.example.masterhackathon

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.masterhackathon.screens.cache_page.CachePageScreen
import com.example.masterhackathon.screens.cpu_page.CpuPageScreen
import com.example.masterhackathon.screens.multitask_page.MultiTaskPageScreen
import com.example.masterhackathon.screens.ram_page.RamPageScreen
import com.example.masterhackathon.ui.theme.MasterHackathonTheme
import com.example.masterhackathon.util.Routes
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MasterHackathonTheme {
                val navController = rememberNavController()
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    NavHost(
                        navController = navController,
                        startDestination = Routes.CPU_PAGE
                    ) {
                        composable(Routes.CPU_PAGE) {
                            CpuPageScreen(
                                onNavigate = {
                                    navController.navigate(it.route)
                                })
                        }
                        composable(
                            route = Routes.CACHE_PAGE,
                        ) {
                            CachePageScreen(
                                onPopBackStack = {
                                    navController.popBackStack()
                                },
                                onNavigate = {
                                    navController.navigate(it.route)
                                }
                            )
                        }
                        composable(
                            route = Routes.RAM_PAGE
                        ) {
                            RamPageScreen(
                                onPopBackStack = {
                                    navController.popBackStack()
                                },
                                onNavigate = {
                                    navController.navigate(it.route)
                                }
                            )
                        }
                        composable(
                            route = Routes.MULTI_TASK_PAGE
                        ) {
                            MultiTaskPageScreen(onPopBackStack = {
                                navController.popBackStack()
                            }, onNavigate = {
                                navController.navigate(it.route)
                            })
                        }
                    }
                }
            }
        }
    }
}