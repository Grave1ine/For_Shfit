package com.project.presentation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.project.domain.model.User
import com.project.presentation.screen.UserDetailsScreen
import com.project.presentation.screen.UserListScreen


@Composable
fun MyApp(padding: PaddingValues) {
    val navController = rememberNavController()

    NavHost(navController = navController,
            startDestination = "userList",
            modifier = Modifier.padding(padding)) {
        composable("userList") {
            UserListScreen(
                onUserClick = { user ->
                    navController.currentBackStackEntry?.savedStateHandle?.set("user", user)
                    navController.navigate("userDetails")
                }
            )
        }

        composable("userDetails") {
            val user = navController.previousBackStackEntry
                ?.savedStateHandle
                ?.get<User>("user")
            user?.let {
                UserDetailsScreen(user = it)
            }
        }
    }
}