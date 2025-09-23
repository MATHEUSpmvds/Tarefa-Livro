package com.matheus.tarefalivro
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close

import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.matheus.tarefalivro.datasource.Authentication
import com.matheus.tarefalivro.datasource.DataSource
import com.matheus.tarefalivro.ui.theme.Purple400
import com.matheus.tarefalivro.ui.theme.WHITE
import kotlinx.coroutines.launch


//criando uma nova tela

@OptIn(ExperimentalMaterial3Api::class) //recebendo uma nova versão

@Composable
fun CadastroLivro(navController: NavController) {

    var titulo by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("") }
    var autor by remember { mutableStateOf("") }
    var mensagem by remember { mutableStateOf("") }
    val dataSource = DataSource()

    val Auth = Authentication()

    val scope = rememberCoroutineScope()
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
                            "Cadastrar Livro",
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
                    onClick = { navController.navigate("ListaLivro") },
                    containerColor = Purple400
                ) {
                    Icon(Icons.Default.Menu, contentDescription = "Voltar", tint = WHITE)
                }
            }
        ) { innerPadding ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                // Card centralizado para o formulário
                androidx.compose.material3.Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight()
                        .padding(vertical = 12.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                    colors = androidx.compose.material3.CardDefaults.cardColors(
                        containerColor = Color(0xFFF5F5F5)
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        OutlinedTextField(
                            value = titulo,
                            onValueChange = { titulo = it },
                            label = { Text("Título do Livro") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.size(12.dp))
                        OutlinedTextField(
                            value = autor,
                            onValueChange = { autor = it },
                            label = { Text("Autor do Livro") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.size(12.dp))
                        OutlinedTextField(
                            value = genero,
                            onValueChange = { genero = it },
                            label = { Text("Gênero do Livro") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.size(24.dp))
                        Button(
                            onClick = {
                                if (titulo.isNotBlank() && autor.isNotBlank() && genero.isNotBlank())
                                    dataSource.salvarLivro(
                                        titulo,
                                        genero,
                                        autor,
                                        onSuccess = { mensagem = "😁👍 Livro Cadastrado!" },
                                        onFailure = { mensagem = "⚠❌ Erro no Cadastro" }
                                    )
                                titulo = ""
                                autor = ""
                                genero = ""
                            },
                            modifier = Modifier
                                .fillMaxWidth()                        // ocupa toda a largura do Card
                                .height(50.dp),                        // altura do botão
                            shape = androidx.compose.foundation.shape.RoundedCornerShape(20.dp), // bordas arredondadas
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Purple400,           // cor de fundo do botão
                                contentColor = WHITE                  // cor do texto
                            )
                        ) {
                            Text(
                                "Cadastrar Livro",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}