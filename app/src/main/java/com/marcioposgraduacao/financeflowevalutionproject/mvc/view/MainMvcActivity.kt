package com.marcioposgraduacao.financeflowevalutionproject.mvc.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.marcioposgraduacao.financeflowevalutionproject.mvc.controller.MainController

// View MVC — recebe eventos do usuário e delega ao Controller.
// A Activity aqui é a View; ela não contém regras de negócio.
class MainMvcActivity : AppCompatActivity() {

    private val controller = MainController()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Esta Activity serve como demonstração do padrão MVC.
        // Para uso em produção, utilize MainActivity com ViewModel (MVVM).
    }
}