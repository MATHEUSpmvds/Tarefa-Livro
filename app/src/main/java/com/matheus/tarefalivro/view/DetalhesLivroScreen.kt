package com.matheus.tarefalivro
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.matheus.tarefalivro.datasource.Authentication
import com.matheus.tarefalivro.ui.theme.Purple400
import com.matheus.tarefalivro.ui.theme.WHITE
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalhesLivroScreen(
    navController: NavController,
    titulo: String,
    autor: String,
    genero: String
) {
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val Auth = Authentication()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = Color(0xFFF5F5F5) // fundo claro do menu
            ) {
                // Título do menu
                Text(
                    text = "📚 Menu do App Livros",
                    modifier = Modifier.padding(16.dp),
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = Purple400
                )

                HorizontalDivider()

                // Email do usuário
                NavigationDrawerItem(
                    label = {
                        Text(
                            text = Auth.user?.email.toString(),
                            fontWeight = FontWeight.Medium,
                            color = Color.DarkGray
                        )
                    },
                    selected = false,
                    onClick = { },
                    modifier = Modifier.padding(vertical = 4.dp)
                )

                // Lista de livros
                NavigationDrawerItem(
                    label = {
                        Text("📖 Lista de Livros", fontSize = 16.sp)
                    },
                    selected = false,
                    onClick = { navController.navigate("ListaLivro") },
                    modifier = Modifier.padding(vertical = 4.dp)
                )

                // Cadastro de livros
                NavigationDrawerItem(
                    label = {
                        Text("➕ Cadastro de Livros", fontSize = 16.sp)
                    },
                    selected = false,
                    onClick = { navController.navigate("CadastroLivro") },
                    modifier = Modifier.padding(vertical = 4.dp)
                )

                // Logout
                NavigationDrawerItem(
                    label = {
                        Text("🚪 Logout", fontSize = 16.sp, color = Color.Red)
                    },
                    selected = false,
                    icon = { Icon(Icons.Default.Close, contentDescription = "Sair", tint = Color.Red) },
                    onClick = {
                        Auth.logout()
                        navController.navigate("Login")
                    },
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }
        }
    ) {

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            "Informações do livro" +
                                    "",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 26.sp,
                            color = WHITE
                        )
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Purple400,
                        titleContentColor = WHITE,
                    ),
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                scope.launch {
                                    if (drawerState.isClosed) drawerState.open() else drawerState.close()
                                }
                            }
                        ) {
                            Icon(
                                Icons.Default.Menu,
                                contentDescription = "Ícone do Menu",
                                tint = Color.White,
                                modifier = Modifier.size(30.dp)
                            )
                        }
                    }
                )
            },
            bottomBar = {
                BottomAppBar(
                    containerColor = Purple400,
                    contentColor = WHITE
                ) {
                    Text(
                        text = "© 2025 App Livros",
                        modifier = Modifier.padding(16.dp)
                    )
                }
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { navController.navigate("CadastroLivro") },
                    containerColor = Purple400
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Adicionar", tint = WHITE)
                }
            }
        ) { paddingValues ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(24.dp)
            ) {
                // Card estilizado para o livro
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE0E0E0)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight()
                        .padding(vertical = 12.dp, horizontal = 16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Text(
                            text = "📌 $titulo",
                            fontWeight = FontWeight.Bold,
                            fontSize = 28.sp,
                            color = Purple400
                        )
                        Spacer(modifier = Modifier.size(16.dp))
                        Text(
                            text = "🖋 Autor: $autor",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Spacer(modifier = Modifier.size(8.dp))
                        Text(
                            text = "📚 Gênero: $genero",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}