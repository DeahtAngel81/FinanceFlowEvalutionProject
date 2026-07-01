package com.marcioposgraduacao.financeflowevalutionproject.ui.lancamentos

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.marcioposgraduacao.financeflowevalutionproject.R
import com.marcioposgraduacao.financeflowevalutionproject.databinding.ItemLancamentoBinding
import com.marcioposgraduacao.financeflowevalutionproject.domain.model.Lancamento
import com.marcioposgraduacao.financeflowevalutionproject.utils.CurrencyUtils

class LancamentoAdapter(
    private val onDeletar: (Lancamento) -> Unit
) : ListAdapter<Lancamento, LancamentoAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(private val binding: ItemLancamentoBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(lancamento: Lancamento) {
            binding.tvTipo.text = lancamento.tipo
            binding.tvValor.text = CurrencyUtils.formatar(lancamento.valor)
            binding.tvData.text = lancamento.data
            binding.tvDescricao.text = lancamento.descricao.ifBlank { "Sem descrição" }

            val corTipo = if (lancamento.tipo == "Crédito") {
                ContextCompat.getColor(binding.root.context, R.color.credito_color)
            } else {
                ContextCompat.getColor(binding.root.context, R.color.debito_color)
            }
            binding.tvTipo.setTextColor(corTipo)
            binding.tvValor.setTextColor(corTipo)

            binding.btnDeletar.setOnClickListener { onDeletar(lancamento) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemLancamentoBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<Lancamento>() {
        override fun areItemsTheSame(oldItem: Lancamento, newItem: Lancamento) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Lancamento, newItem: Lancamento) =
            oldItem == newItem
    }
}