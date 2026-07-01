package com.marcioposgraduacao.financeflowevalutionproject.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "lancamentos")
data class LancamentoEntity (
    @PrimaryKey(autoGenerate = true)
    val id: Long = OL,
    val tipo: String,
    val valor: Double,
    val data: String,
    val descricao: String = ""

)
