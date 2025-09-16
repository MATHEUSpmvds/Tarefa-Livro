package com.matheus.tarefalivro.datasource



import com.google.firebase.firestore.FirebaseFirestore

class DataSource {

    private val db = FirebaseFirestore.getInstance()

    fun salvarLivro(livro: String, genero: String,  autor: String, onSuccess: () -> Unit, onFailure : (Any?) -> Unit ,) { // passando  tarefa do tipo sting e a descrição tipo string, onSuccess função

        val livroMap= hashMapOf(
            "livro" to livro,
            "genero" to genero,
            "autor" to autor
        )

        db.collection("Livros")//Db=selecionando um colecao de dados, selecione tarefa
            .document(livro) //seleciona o documento
            .set(livroMap)
            .addOnSuccessListener {  //quando der certo, vai chamar sucesso
                onSuccess()
            }
            .addOnFailureListener{ //quando de errado, vai retornar a falha
                    erro -> onFailure( erro )  //passando um erro
            }
    }

    fun listarLivros(onResult: (List<Map<String, Any>>) -> Unit, onFailure: (Exception) -> Unit) { //chamndo variavel Resul, é uma listaMap= Varios tipos de dados e pode ter uma funçao ,pega
        db.collection("Livros") //
            .get()
            .addOnSuccessListener { result ->
                val lista = result.mapNotNull { it.data } //se conter algum resultado (seela n estiver vazia) pega o dados delas
                onResult(lista) //joga para lista
            }
            .addOnFailureListener { e ->
                onFailure(e)
            }
    }

    fun deletarLivro(livro: String){
        db.collection("Livros").document(livro).delete() //banco de dados selecione a coleçao Tarefas do documento tarefas e apague

    }
}