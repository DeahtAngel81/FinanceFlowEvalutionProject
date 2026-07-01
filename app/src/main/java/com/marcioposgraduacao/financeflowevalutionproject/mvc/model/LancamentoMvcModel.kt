package com.marcioposgraduacao.financeflowevalutionproject.mvc.model

// Modelo MVC — representa os dados sem lógica de persistência.
// Usado apenas para fins didáticos e demonstração do padrão MVC.
data class LancamentoMvcModel(
    val id: Long = 0L,
    val tipo: String,
    val valor: Double,
    val data: String,
    val descricao: String = ""
)