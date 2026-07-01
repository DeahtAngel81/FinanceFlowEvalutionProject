package com.marcioposgraduacao.financeflowevalutionproject.ui.lancamentos

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.marcioposgraduacao.financeflowevalutionproject.data.local.database.DatabaseHandler
import com.marcioposgraduacao.financeflowevalutionproject.data.repository.LancamentoRepositoryImpl
import com.marcioposgraduacao.financeflowevalutionproject.domain.model.Lancamento
import com.marcioposgraduacao.financeflowevalutionproject.domain.usecase.ListarLancamentosUseCase
import kotlinx.coroutines.launch

class LancamentosViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = DatabaseHandler.getDatabase(application).lancamentoDao()
    private val repository = LancamentoRepositoryImpl(dao)
    private val listarUseCase = ListarLancamentosUseCase(repository)

    val lancamentos: LiveData<List<Lancamento>> = listarUseCase()

    fun deletar(lancamento: Lancamento) {
        viewModelScope.launch {
            repository.deletar(lancamento)
        }
    }
}