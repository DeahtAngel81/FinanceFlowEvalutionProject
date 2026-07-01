package com.marcioposgraduacao.financeflowevalutionproject.ui.main

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.marcioposgraduacao.financeflowevalutionproject.data.local.database.DatabaseHandler
import com.marcioposgraduacao.financeflowevalutionproject.data.repository.LancamentoRepositoryImpl
import com.marcioposgraduacao.financeflowevalutionproject.domain.model.Lancamento
import com.marcioposgraduacao.financeflowevalutionproject.domain.repository.LancamentoRepository
import com.marcioposgraduacao.financeflowevalutionproject.domain.usecase.SalvarLancamentoUseCase
import com.marcioposgraduacao.financeflowevalutionproject.utils.CurrencyUtils
import com.marcioposgraduacao.financeflowevalutionproject.utils.ValidationUtils
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = DatabaseHandler.getDatabase(application).lancamentoDao()
    private val repository = LancamentoRepositoryImpl(dao)
    private val salvarUsercase = SalvarLancamentoUseCase(repository)

    val totalCreditos: LiveData<Double?> = repository.totalCreditos()
    val totalDebitos: LiveData<Double?> = repository.totalDebitos()

    private val _uiState = MutableLiveData(MainUiState())
    val uiState: LiveData<MainUiState> = _uiState

    fun salvaLancamento(tipo: String, valorTexto: String, data: String, descricao: String = "") {
        val tipoError = ValidationUtils.validarTipo(tipo)
        val valorError = ValidationUtils.validarValor(valorTexto)
        val dataError = ValidationUtils.validarData(data)


        if (tipoError != null || valorError != null || dataError != null) {
            _uiState.value = MainUiState(
                tipoError = tipoError,
                valorError = valorError,
                dataError = dataError
            )
            return
        }

        viewModelScope.launch {
            try {
                salvarUsercase(
                    Lancamento(
                        tipo = tipo,
                        valor = CurrencyUtils.parsear(valorTexto),
                        data = data,
                        descricao = descricao
                    )
                )
                _uiState.value = MainUiState(sucesso = true)
            } catch (e: Exception) {
                _uiState.value = MainUistate(erroGeral = e.message)
            }
        }
    }

    fun resetar Estado() {
        _uiState.value = MainUiState()
    }

    data class MainUistate(
        val tipoError: String? = null,
        val valorError: String? = null,
        val dataError: String? = null,
        val sucesso: Boolean = false,
        val erroGeral: String? = null
    )

}