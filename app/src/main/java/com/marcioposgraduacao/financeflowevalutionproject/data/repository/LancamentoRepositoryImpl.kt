package com.marcioposgraduacao.financeflowevalutionproject.data.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.map
import com.marcioposgraduacao.financeflowevalutionproject.data.local.dao.LancamentoDao
import com.marcioposgraduacao.financeflowevalutionproject.data.local.entity.LancamentoEntity
import com.marcioposgraduacao.financeflowevalutionproject.domain.model.Lancamento
import com.marcioposgraduacao.financeflowevalutionproject.domain.repository.LancamentoRepository

class LancamentoRepositoryImpl(
    private val dao: LancamentoDao
) : LancamentoRepository {

    override suspend fun salvar(lancamento: Lancamento) {
        dao.inserir(
            LancamentoEntity(
                id = lancamento.id,
                tipo = lancamento.tipo,
                valor = lancamento.valor,
                data = lancamento.data,
                descricao = lancamento.descricao
            )
        )
    }

    override fun listarTodos(): LiveData<List<Lancamento>> {
        return dao.listarTodos().map { lista ->
            lista.map {
                Lancamento(
                    id = it.id,
                    tipo = it.tipo,
                    valor = it.valor,
                    data = it.data,
                    descricao = it.descricao
                )
            }
        }
    }

    override fun totalCreditos(): LiveData<Double?> = dao.totalCreditos()

    override fun totalDebitos(): LiveData<Double?> = dao.totalDebitos()

    override suspend fun deletar(lancamento: Lancamento) {
        LancamentoEntity(
            id = lancamento.id,
            tipo = lancamento.tipo,
            valor = lancamento.valor,
            data = lancamento.data,
            descricao = lancamento.descricao
        )
    }


}
