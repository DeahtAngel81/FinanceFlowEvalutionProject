package com.marcioposgraduacao.financeflowevalutionproject.domain.model

data class Lancamento(
    val id: Long = OL,
    val tipo: String,
    val valor: Double,
    val data: String,
    val descricao: String = ""
)
