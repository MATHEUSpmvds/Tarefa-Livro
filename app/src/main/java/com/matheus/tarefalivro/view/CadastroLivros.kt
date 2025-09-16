import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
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
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.matheus.tarefalivro.datasource.DataSource
import com.matheus.tarefalivro.ui.theme.Purple400
import com.matheus.tarefalivro.ui.theme.WHITE
import kotlinx.coroutines.launch


//criando uma nova tela

@OptIn(ExperimentalMaterial3Api::class) //recebendo uma nova versão

@Composable
fun CadastroLivro(navController: NavController){ //criando uma função Cadastro Tarefa

    var titulo by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("") }
    var autor by remember { mutableStateOf("") }
    var mensagem by remember { mutableStateOf("") } //mensagem de erro
    val dataSource = DataSource()

    var scope= rememberCoroutineScope()

    var DrawerState = rememberDrawerState(initialValue = DrawerValue.Closed) //guardar/lembrar o estado do meu Drawer, vendo o Menu

    //Menu de navegação
    ModalNavigationDrawer( //toda parte em branco
        drawerState = DrawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(text= "Menu do App Livros", //aba do menu
                    modifier = Modifier.padding(16.dp))
                HorizontalDivider() //traço dividindo
                NavigationDrawerItem(
                    label = { Text(text = "Lista de Livros") }, //puxando lista de tarefas no menu
                    selected = false,
                    onClick = {navController.navigate("ListaLivros")}
                )
                NavigationDrawerItem(
                    label = { Text(text = "Cadastro de Livros") }, //puxando cadastro de tarefas no menu
                    selected = false,
                    onClick = {navController.navigate("CadastroLivros")}
                )
            }
        }
    ) {


        Scaffold(modifier = Modifier.fillMaxSize(),
            topBar = {

                //icone
                TopAppBar(title = { Text("Cadastrar Livro") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Purple400,
                        titleContentColor = WHITE,
                    ),
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                scope.launch {
                                    DrawerState.apply {
                                        if (isClosed) open() else close()
                                    }
                                }
                            }) {

                            //icone de navegação do  menu
                            Icon(Icons.Default.Menu,
                                contentDescription = "Icone do Menu",
                                tint = Color.White,
                                modifier = Modifier.size(30.dp))
                        }
                    }

                )
            },
            bottomBar = {
                BottomAppBar {
                }
            },
            floatingActionButton = {
                FloatingActionButton(onClick = { navController.navigate("ListaLivro") }) {
                    Icon(Icons.Default.Menu, contentDescription = "Adicionar")
                }
            }) { innerPadding ->
            Column (
                modifier = Modifier.fillMaxSize().padding(innerPadding),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                OutlinedTextField(
                    value = titulo,
                    onValueChange = { novoTitulo ->
                        titulo = novoTitulo
                    },
                    label = { Text (text = "Titulo do Livro") }
                )
                OutlinedTextField(
                    value = autor,
                    onValueChange = { novoAutor ->
                        autor= novoAutor
                    },
                    label = { Text (text = "Autor do Livro") }
                )
                OutlinedTextField(
                    value = genero,
                    onValueChange = { novaDescricao ->
                        genero = novaDescricao
                    },
                    label = { Text (text = "Gênero do Livro") }
                )
                Button(
                    onClick = {
                        if(titulo.isNotBlank() && autor.isNotBlank() && genero.isNotBlank()) //se esses dois campos nao estiver vazio
                            dataSource.salvarLivro( //acessa data Sorce e salvando a Tarefa, tem titulo descrição, sucesso e falha
                                titulo,
                                genero,
                                autor,
                                onSuccess = {
                                    mensagem = "😁👍 Livro Cadastrado! "
                                },
                                onFailure = {
                                        erro -> mensagem = "⚠❌ Erro no Cadastro" //Pegando o erro
                                }
                            )
                        titulo = ""
                        autor = ""
                        genero = ""
                    }
                ) {
                    Text(text = " Cadastrar Livro")
                }
                Spacer(modifier = Modifier.size(20.dp))
                Text(text = mensagem) //se deu errado
            }

        }
    }
}