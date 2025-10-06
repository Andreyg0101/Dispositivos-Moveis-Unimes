package br.unimes.appviewmodel.viewmodel

import androidx.lifecycle.ViewModel
import br.unimes.appviewmodel.model.User

class UserViewModel: ViewModel() {
    private val users = mutableListOf<User>()

    fun logar(email: String, senha: String): String {
        val usuarioEncontrado = users.find { it.email == email }
        if (usuarioEncontrado == null) {
            return "Usuário não encontrado!"
        }
        if (usuarioEncontrado.bloqueado) {
            return "Usuário bloqueado! Contate o suporte."
        }
        if (usuarioEncontrado.senha == senha) {
            usuarioEncontrado.tentativas = 0
            return "Login realizado com sucesso!"
        }
        usuarioEncontrado.tentativas++
        if (usuarioEncontrado.tentativas >= 3) {
            usuarioEncontrado.bloqueado = true
            return "Usuário bloqueado por 3 tentativas inválidas!"
        }
        return "Senha incorreta! Restam ${3 - usuarioEncontrado.tentativas} tentativas"
    }
    fun cadastrar(email:String,senha:String): String{
        val usuarioCadastrado = User(email, senha)
        if (email.isBlank() || senha.isBlank()) return "Preencha todos os campos!"
        val usuarioExistente = users.any { it.email == email }
        if (usuarioExistente)
            return "Email já cadastrado!"
        users.add(usuarioCadastrado)
        return "Cadastrado com Sucesso!"
    }

}