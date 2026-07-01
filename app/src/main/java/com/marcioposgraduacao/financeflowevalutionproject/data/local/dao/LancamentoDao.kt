package com.marcioposgraduacao.financeflowevalutionproject.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.marcioposgraduacao.financeflowevalutionproject.data.local.entity.LancamentoEntity

@Dao
interface LancamentoDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserir(lancamento: LancamentoEntity)

    @Query("SELECT * FROM lancamentos ORDER BY id DESC")
    fun listarTodos(): LiveData<List<LancamentoEntity>>

    @Query("SELECT * FROM lancamentos WHERE tipo = :tipo ORDER BY id DESC")
    fun listarPorTipo(tipo: String): LiveData<List<LancamentoEntity>>

    @Query("SELECT SUM(valor) FROM lancamentos WHERE tipo = 'Crédito'")
    fun totalCreditos(): LiveData<Double?>

    @Query("SELECT SUM(valor) FROM lancamentos WHERE tipo = 'Débito'")
    fun totalDebitos(): LiveData<Double?>

    @Delete
    suspend fun deletar(lancamento: LancamentoEntity)
}