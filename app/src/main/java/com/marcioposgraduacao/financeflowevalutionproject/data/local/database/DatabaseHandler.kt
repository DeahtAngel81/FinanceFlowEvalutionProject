package com.marcioposgraduacao.financeflowevalutionproject.data.local.database

import android.content.Context

object DatabaseHandler {
    fun getDatabase(context: Context): AppDatabase {
        return AppDatabase.getInstance(context)
    }
}