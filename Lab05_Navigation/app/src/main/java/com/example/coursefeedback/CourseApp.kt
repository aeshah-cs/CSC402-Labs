package com.example.coursefeedback

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

// All the routes in one place so there are no typos in strings.
object Routes {
    const val HOME = "home"
    const val NEWS = "news"
    const val RATE = "rate/{code}"

    // encode so a code with a space ("CSC 402") is still a valid route
    fun rate(code: String) = "rate/${Uri.encode(code)}"
}

@Composable
fun CourseApp(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME,
        modifier = modifier
    ) {
        composable(Routes.HOME) {
            HomeScreen(
                onRateClick = { code -> navController.navigate(Routes.rate(code)) },
                onNewsClick = { navController.navigate(Routes.NEWS) }
            )
        }

        composable(
            route = Routes.RATE,
            arguments = listOf(navArgument("code") { type = NavType.StringType })
        ) { backStackEntry ->
            val code = Uri.decode(backStackEntry.arguments?.getString("code") ?: "?")
            CourseRatingRoute(
                code = code,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.NEWS) {
            CampusNewsScreen(onBack = { navController.popBackStack() })
        }
    }
}
