package com.matheus.tarefalivro




import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

import com.matheus.tarefalivro.ui.theme.TarefaLivroTheme
import com.matheus.tarefalivro.view.Cadastro
import com.matheus.tarefalivro.view.Login

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TarefaLivroTheme {
                val navController = rememberNavController()

                NavHost(navController, startDestination = "Login") {
                    composable(route = "Login") {
                        Login(navController)
                    }


                    composable(route = "Cadastro") {
                        Cadastro(navController)
                    }

                    // Tela de cadastro de livros
                    composable(route = "CadastroLivro") {
                        CadastroLivro(navController)
                    }

                    // Tela de lista de livros
                    composable(route = "ListaLivro") {
                        ListaLivro(navController)
                    }

                    // Tela de detalhes do livro com parâmetros
                    composable(
                        route = "DetalhesLivro/{titulo}/{autor}/{genero}",
                        arguments = listOf(
                            navArgument("titulo") { type = NavType.StringType },
                            navArgument("autor") { type = NavType.StringType },
                            navArgument("genero") { type = NavType.StringType }
                        )
                    ) { backStackEntry ->

                        val titulo = backStackEntry.arguments?.getString("titulo")?.replace("%20", " ") ?: ""
                        val autor = backStackEntry.arguments?.getString("autor")?.replace("%20", " ") ?: ""
                        val genero = backStackEntry.arguments?.getString("genero")?.replace("%20", " ") ?: ""

                        DetalhesLivroScreen(
                            navController = navController,
                            titulo = titulo,
                            autor = autor,
                            genero = genero
                        )
                    }
                }
            }
        }
    }
}