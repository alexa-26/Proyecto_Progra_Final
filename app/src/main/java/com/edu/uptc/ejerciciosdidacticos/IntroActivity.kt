package com.edu.uptc.ejerciciosdidacticos

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.edu.uptc.ejerciciosdidacticos.login.ui.LoginActivity
import com.edu.uptc.ejerciciosdidacticos.showuser.ui.FormUserActivity


class IntroActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_intro)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnLogin = findViewById<ConstraintLayout>(R.id.idButtonLogin)
        val btnRegister = findViewById<ConstraintLayout>(R.id.idButtonRegister)

        //abre login
        btnLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }

        //abre registro usuario
        btnRegister.setOnClickListener {
            startActivity(Intent(this, FormUserActivity::class.java))
        }
    }
}
