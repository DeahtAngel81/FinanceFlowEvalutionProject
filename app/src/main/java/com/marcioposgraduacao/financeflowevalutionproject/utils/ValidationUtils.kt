package com.marcioposgraduacao.financeflowevalutionproject.utils

object ValidationUtils {

    fun validarTipo(tipo: String): String? {
        return if (tipo.isBlank()) "Selecione qual é o tipo de lançamento" else null
    }

    fun validarValor(valor: String): String? {
        if (valor.isBlank()) return "Insira o valor"
        val numero = valor.replace(",", ".").toDoubleOrNull()
            ?: return "Valor Inválido"
        if (numero <= 0) return "Valor inserido deve ser maior que zero"
        return null
    }

    fun validarData(data: String): String? {
        return if (data.isBlank()) "Deve informar a data"
        else null
    }
}