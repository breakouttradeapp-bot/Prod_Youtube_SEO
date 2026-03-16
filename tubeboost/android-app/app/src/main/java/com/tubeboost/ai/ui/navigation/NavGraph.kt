package com.tubeboost.ai.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.tubeboost.ai.ui.screens.*

// ─── Routes ───────────────────────────────────────────────────────────────────
object Routes {
    const val SPLASH = "splash"
    const val HOME = "home"
    const val INPUT = "input/{type}"
    const val RESULT = "result/{type}/{topic}"
    const val HISTORY = "history"
    const val PRIVACY_POLICY = "privacy_policy"
    const val TERMS = "terms"

    fun input(type: String) = "input/$type"
    fun result(type: String, topic: String) = "result/$type/${topic.encodeForNav()}"

    private fun String.encodeForNav() = java.net.URLEncoder.encode(this, "UTF-8")
}

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {
        composable(Routes.SPLASH) {
            SplashScreen(
                onSplashComplete = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.HOME) {
            HomeScreen(
                onFeatureClick = { type -> navController.navigate(Routes.input(type)) },
                onHistoryClick = { navController.navigate(Routes.HISTORY) },
                onPrivacyClick = { navController.navigate(Routes.PRIVACY_POLICY) }
            )
        }

        composable(
            route = Routes.INPUT,
            arguments = listOf(navArgument("type") { type = NavType.StringType })
        ) { backStackEntry ->
            val type = backStackEntry.arguments?.getString("type") ?: return@composable
            InputScreen(
                type = type,
                onGenerate = { topic ->
                    navController.navigate(Routes.result(type, topic))
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.RESULT,
            arguments = listOf(
                navArgument("type") { type = NavType.StringType },
                navArgument("topic") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val type = backStackEntry.arguments?.getString("type") ?: return@composable
            val topic = backStackEntry.arguments?.getString("topic")
                ?.let { java.net.URLDecoder.decode(it, "UTF-8") } ?: return@composable
            ResultScreen(
                type = type,
                topic = topic,
                onBack = { navController.popBackStack() },
                onHistoryClick = { navController.navigate(Routes.HISTORY) }
            )
        }

        composable(Routes.HISTORY) {
            HistoryScreen(
                onBack = { navController.popBackStack() },
                onItemClick = { type, topic ->
                    navController.navigate(Routes.result(type, topic))
                }
            )
        }

        composable(Routes.PRIVACY_POLICY) {
            PrivacyPolicyScreen(onBack = { navController.popBackStack() })
        }

        composable(Routes.TERMS) {
            TermsScreen(onBack = { navController.popBackStack() })
        }
    }
}
