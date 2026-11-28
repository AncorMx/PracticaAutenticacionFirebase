package cortez.angel.practicaautenticacioncorteza.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.google.firebase.auth.FirebaseAuth
import cortez.angel.practicaautenticacioncorteza.screens.InicioScreen
import cortez.angel.practicaautenticacioncorteza.screens.LoginScreen
import cortez.angel.practicaautenticacioncorteza.screens.SignUpScreen

@Composable
fun NavigationWrapper(
    innerPadding: PaddingValues,
    navHostController: NavHostController,
    auth: FirebaseAuth
) {
    NavHost(navController = navHostController, startDestination = "initial") {
        composable("initial") {
            InicioScreen(
                navigateToLogin = { navHostController.navigate("logIn") },
                navigateToSignUp = { navHostController.navigate("signUp") }
            )
        }
        composable("logIn") {
            LoginScreen(auth, navigateBack = { navHostController.popBackStack() })
        }
        composable("signUp") {
            SignUpScreen(auth, navigateBack = { navHostController.popBackStack() })
        }
    }
}
