package com.matheus.tarefalivro
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.matheus.tarefalivro.datasource.Authentication
import com.matheus.tarefalivro.ui.theme.Purple400
import com.matheus.tarefalivro.ui.theme.WHITE
import com.matheus.tarefalivro.datasource.DataSource
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaLivro(navController: NavController) {

    val dataSource = DataSource()
    var listaLivros by remember { mutableStateOf(listOf<Map<String, Any>>()) }
    var mensagem by remember { mutableStateOf("") }

    val Auth = Authentication()

    val scope = rememberCoroutineScope()

    // Carregar lista ao abrir a tela
    LaunchedEffect(Unit) {
        dataSource.listarLivros(
            onResult = { livros -> listaLivros = livros },
            onFailure = { e -> mensagem = "Erro: ${e.message}" }
        )
    }

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    // Menu de navegação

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
                            "Lista de Livros",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 28.sp,
                            color = WHITE
                        )
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Purple400,
                        titleContentColor = WHITE
                    ),
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                scope.launch {
                                   drawerState.apply {
                                       if(isClosed) open() else close()
                                   }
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
        ) { innerPadding ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(12.dp)
            ) {

                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(listaLivros) { livro ->
                        val t = livro["livro"] as? String ?: "Sem título"
                        val g = livro["genero"] as? String ?: "Sem gênero"
                        val a = livro["autor"] as? String ?: "Sem autor"

                        Card (
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp, horizontal = 8.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column {
                                    Text(
                                        "📌 $t",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 22.sp,
                                        color = Purple400)
                                }

                                Row {
                                    IconButton(
                                        onClick = {
                                            dataSource.deletarLivro(t)
                                            navController.navigate("ListaLivro")
                                        }
                                    ) {
                                        Icon(
                                            Icons.Default.Delete,
                                            contentDescription = "Apagar",
                                            tint = Color.Red,
                                            modifier = Modifier
                                                .size(30.dp)
                                        )
                                    }

                                    Spacer(modifier = Modifier.size(8.dp))
                                    IconButton(
                                        onClick = {
                                            navController.navigate(
                                                "DetalhesLivro/${t}/${a}/${g}"
                                            )
                                        }
                                    ) {
                                        Icon(
                                            Icons.Default.Info,
                                            contentDescription = "Detalhes",
                                            tint = Color.Blue,
                                            modifier = Modifier
                                                .size(30.dp)
                                        )
                                    }

                                }
                            }
                        }
                    }
                }

                if (mensagem.isNotEmpty()) {
                    Text(
                        text = mensagem,
                        color = Color.Red,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }
        }
    }
}