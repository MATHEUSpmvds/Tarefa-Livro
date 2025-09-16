import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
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

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(text = "Menu do App Livros", modifier = Modifier.padding(16.dp))
                NavigationDrawerItem(
                    label = { Text("Lista de Livros") },
                    selected = false,
                    onClick = { navController.navigate("ListaLivro") }
                )
                NavigationDrawerItem(
                    label = { Text("Cadastro de Livros") },
                    selected = false,
                    onClick = { navController.navigate("CadastroLivro") }
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Detalhes do Livro") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Purple400,
                        titleContentColor = WHITE
                    ),
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch {
                                if (drawerState.isClosed) drawerState.open()
                                else drawerState.close()
                            }
                        }) {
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
                BottomAppBar {
                    // Rodapé opcional
                }
            },
            floatingActionButton = {
                FloatingActionButton(onClick = { navController.navigate("CadastroLivro") }) {
                    Icon(Icons.Default.Add, contentDescription = "Adicionar")
                }
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp)
            ) {
                Text(text = "📌 $titulo", fontWeight = FontWeight.Bold)
                Text(text = "✍ Autor: $autor")
                Text(text = "📚 Gênero: $genero")
            }
        }
    }
}