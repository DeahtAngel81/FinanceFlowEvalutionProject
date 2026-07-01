package com.marcioposgraduacao.financeflowevalutionproject.domain.usecase

import androidx.lifecycle.LiveData
import com.marcioposgraduacao.financeflowevalutionproject.domain.model.Lancamento
import com.marcioposgraduacao.financeflowevalutionproject.domain.repository.LancamentoRepository

class ListarLancamentosUseCase(private val repository: LancamentoRepository) {

    operator fun invoke(): LiveData<List<Lancamento>> {
        return repository.listarTodos()
    }
}