package com.marcioposgraduacao.financeflowevalutionproject.domain.repository

import androidx.lifecycle.LiveData
import com.marcioposgraduacao.financeflowevalutionproject.domain.model.Lancamento

interface LancamentoRepository {
    suspend fun salvar(lancamento: Lancamento)
    fun listarTodos(): LiveData<List<Lancamento>>
    fun totalCreditos(): LiveData<Double?>
    fun totalDebitos(): LiveData<Double?>
    suspend fun deletar(lancamento: Lancamento)
}