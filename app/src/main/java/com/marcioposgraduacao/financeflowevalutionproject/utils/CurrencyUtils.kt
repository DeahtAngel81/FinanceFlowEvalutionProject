package com.marcioposgraduacao.financeflowevalutionproject.utils

import java.text.NumberFormat
import java.util.Locale

object CurrencyUtils {

    fun formatar(valor: Double): String {
        val formato = NumberFormat.getCurrencyInstance(
            Locale("pt", "BR")
        )
        return formato.format(valor)
    }

    fun parsear(texto: String): Double {
        return texto.replace("[^\\d,.]".toRegex(), "")
            .replace(",", ".")
            .toDoubleOrNull() ?: 0.0
    }
}