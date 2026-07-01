package com.marcioposgraduacao.financeflowevalutionproject.ui.lancamentos

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.marcioposgraduacao.financeflowevalutionproject.databinding.ActivityLancamentosBinding
import com.marcioposgraduacao.financeflowevalutionproject.domain.model.Lancamento

class LancamentosActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLancamentosBinding
    private val viewModel: LancamentosViewModel by viewModels()
    private lateinit var adapter: LancamentoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLancamentosBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecyclerView()
        observarViewModel()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "Lançamentos"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener { finish() }
    }

    private fun setupRecyclerView() {
        adapter = LancamentoAdapter { lancamento ->
            confirmarDelecao(lancamento)
        }
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun observarViewModel() {
        viewModel.lancamentos.observe(this) { lista ->
            adapter.submitList(lista)
            binding.tvEmptyState.visibility =
                if (lista.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
        }
    }

    private fun confirmarDelecao(lancamento: Lancamento) {
        AlertDialog.Builder(this)
            .setTitle("Excluir lançamento")
            .setMessage("Deseja excluir este lançamento de ${lancamento.tipo}?")
            .setPositiveButton("Excluir") { _, _ -> viewModel.deletar(lancamento) }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}