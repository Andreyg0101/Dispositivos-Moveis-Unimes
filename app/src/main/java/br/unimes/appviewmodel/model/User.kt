package br.unimes.appviewmodel.model

data class User (
    val email:String,
    val senha:String,
    var bloqueado: Boolean = false,
    var tentativas: Int = 0
)