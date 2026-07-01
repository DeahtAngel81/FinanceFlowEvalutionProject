package com.marcioposgraduacao.financeflowevalutionproject.ui.main

import android.R
import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import com.marcioposgraduacao.financeflowevalutionproject.databinding.ActivityMainBinding
import com.marcioposgraduacao.financeflowevalutionproject.ui.main.lancamentos.LancamentosActivity
import com.marcioposgraduacao.financeflowevalutionproject.utils.CurrencyUtils
import java.util.Calendar
import kotlin.jvm.java

class main {
}

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupDropdownTipo()
        setupDatePicker()
        setupBotoes()
        observarViewModel()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "Novo Lançamento"
    }

    private fun setupDropdownTipo() {
        val tipos = listOf("Crédito", "Débito")
        val adapter = ArrayAdapter(this,
            android.R.layout.simple_list_item_1, tipos)
        binding.actvTipo.setAdapter(adapter)
    }

    private fun setupDatePicker() {
        binding.etData.setText(DateUtils.hoje())
        binding.etData.setOnClickListener { abrirDatePicker() }
        binding.tilData.setEndIconOnClickListener { abrirDatePicker() }

    }

    private fun abrirDatePicker() {
        val calendar = Calendar.getInstance()
        DatePickerDialog(
            this,
            { _, ano, mes, dia ->
                binding.etData.setText(DateUtils.formatar(ano, mes, dia))
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun setupBotoes() {
        binding.btnLancar.setOnClickListener {
            viewModel.salvarLancamento(
                tipo = binding.actvTipo.text.toString(),
                valorTexto = binding.etValor.text.toString(),
                data = binding.etData.text.toString(),
                descricao = binding.etDescricao.text.toString()
            )
        }

        binding.btnVerLancamentos.setOnClickListener {
            startActivity(Intent(this, LancamentosActivity::class.java))
        }
    }
    private fun observarViewModel() {
        viewModel.uiState.observe(this) { state ->
            binding.tilTipo.error = state.tipoError
            binding.tilValor.error = state.valorError
            binding.tilData.error = state.dataError

            if (state.sucesso) {
                limparFormulario()
                Snackbar.make(binding.root, "Lançamento salvo com sucesso!", Snackbar.LENGTH_SHORT).show()
                viewModel.resetarEstado()
            }

            state.erroGeral?.let {
                Snackbar.make(binding.root, it, Snackbar.LENGTH_LONG).show()
                viewModel.resetarEstado()
            }
        }

        viewModel.totalCreditos.observe(this) { total ->
            binding.tvTotalCreditos.text = "Créditos: ${CurrencyUtils.formatar(total ?: 0.0)}"
        }

        viewModel.totalDebitos.observe(this) { total ->
            binding.tvTotalDebitos.text = "Débitos: ${CurrencyUtils.formatar(total ?: 0.0)}"
        }
    }
    private fun limparFormulario() {
        binding.actvTipo.text?.clear()
        binding.etValor.text?.clear()
        binding.etDescricao.text?.clear()
        binding.etData.setText(DateUtils.hoje())
    }
}




}