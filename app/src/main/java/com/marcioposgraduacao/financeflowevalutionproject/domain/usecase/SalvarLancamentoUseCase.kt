package com.marcioposgraduacao.financeflowevalutionproject.domain.usecase

import com.marcioposgraduacao.financeflowevalutionproject.domain.model.Lancamento
import com.marcioposgraduacao.financeflowevalutionproject.domain.repository.LancamentoRepository

class SalvarLancamentoUseCase(private val repository: LancamentoRepository) {

    suspend operator fun invoke(lancamento: Lancamento) {
        require(lancamento.valor > 0) {
            "Valor deve ser maior que zero"
        }
        require(lancamento.tipo.isNotBlank()) {
            "Tipo não pode ser vazio"
        }
        require(lancamento.data.isNotBlank()) {
            "Data não deve estar vazia"
        }
        repository.salvar(lancamento)

    }
}