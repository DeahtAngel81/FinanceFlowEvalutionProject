package com.marcioposgraduacao.financeflowevalutionproject.utils


import java.text.SimpleDateFormat
import java.util.Locale


object DateUtils {

    fun hoje(): String {
        val formato = SimpleDateFormat(
            "dd/MM/yyyy",
            Locale("pt", "BR")
        )
        return formato.format(java.util.Date())
    }

    fun formatar(ano: Int, mes: Int, dia: Int): String {
        return "%02d/%02d/%04d".format(dia, mes + 1, ano)
    }
}