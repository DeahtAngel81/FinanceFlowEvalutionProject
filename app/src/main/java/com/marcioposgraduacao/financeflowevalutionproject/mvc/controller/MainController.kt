package com.marcioposgraduacao.financeflowevalutionproject.mvc.controller

import com.marcioposgraduacao.financeflowevalutionproject.mvc.model.LancamentoMvcModel

// Controller MVC — recebe ações da View, valida e devolve resultado.
// No MVC, o Controller conhece tanto o Model quanto a View.
class MainController {

    private val lancamentos = mutableListOf<LancamentoMvcModel>()

    fun validar(tipo: String, valor: String, data: String): Map<String, String?> {
        return mapOf(
            "tipo" to if (tipo.isBlank()) "Selecione o tipo" else null,
            "valor" to if (valor.isBlank()) "Informe o valor"
            else if (valor.replace(",", ".").toDoubleOrNull() == null) "Valor inválido"
            else null,
            "data" to if (data.isBlank()) "Informe a data" else null
        )
    }

    fun salvar(tipo: String, valor: String, data: String, descricao: String = ""): LancamentoMvcModel {
        val model = LancamentoMvcModel(
            id = System.currentTimeMillis(),
            tipo = tipo,
            valor = valor.replace(",", ".").toDouble(),
            data = data,
            descricao = descricao
        )
        lancamentos.add(model)
        return model
    }

    fun listar(): List<LancamentoMvcModel> = lancamentos.toList()
}