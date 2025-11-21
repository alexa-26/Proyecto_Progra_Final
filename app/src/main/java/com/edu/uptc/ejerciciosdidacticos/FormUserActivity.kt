package com.edu.uptc.ejerciciosdidacticos.showuser.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.edu.uptc.ejerciciosdidacticos.databinding.ActivityFormUserBinding
import com.edu.uptc.ejerciciosdidacticos.login.data.UserDTO
import com.edu.uptc.ejerciciosdidacticos.login.data.UserDatabaseHelper

class FormUserActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFormUserBinding
    private lateinit var db: UserDatabaseHelper
    private var userId: Int = -1
    private var isUpdateMode: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFormUserBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = UserDatabaseHelper(this)

        isUpdateMode = intent.getStringExtra("action_type") == "UPDATE"
        userId = intent.getIntExtra("user_id", -1)

        if (isUpdateMode && userId != -1) {
            // Carga los datos del usuario para actualizar
            loadUserData(userId)
            binding.buttonAccept.text = "Actualizar"
        } else {
            binding.buttonAccept.text = "Registrar"
        }

        // Botón Volver
        binding.buttonBack.setOnClickListener {
            finish()
        }

        // Botón Aceptar/Actualizar
        binding.buttonAccept.setOnClickListener {
            val username = binding.inputUserName.text.toString().trim()
            val password = binding.inputPassword.text.toString().trim()

            // Validaciones
            when {
                username.isEmpty() -> {
                    Toast.makeText(this, "Por favor ingrese un nombre de usuario", Toast.LENGTH_SHORT).show()
                    binding.inputUserName.requestFocus()
                }
                username.length < 3 -> {
                    Toast.makeText(this, "El usuario debe tener al menos 3 caracteres", Toast.LENGTH_SHORT).show()
                    binding.inputUserName.requestFocus()
                }
                password.isEmpty() -> {
                    Toast.makeText(this, "Por favor ingrese una contraseña", Toast.LENGTH_SHORT).show()
                    binding.inputPassword.requestFocus()
                }
                password.length < 4 -> {
                    Toast.makeText(this, "La contraseña debe tener al menos 4 caracteres", Toast.LENGTH_SHORT).show()
                    binding.inputPassword.requestFocus()
                }
                !isUpdateMode && db.userExists(username) -> {
                    // Solo validar si el usuario existe cuando es modo registro
                    Toast.makeText(this, "El usuario ya existe", Toast.LENGTH_SHORT).show()
                    binding.inputUserName.requestFocus()
                }
                else -> {
                    if (isUpdateMode) {
                        // actualiza el usuario
                        updateUser(username, password)
                    } else {
                        // registra nuevo usuario
                        insertUser(username, password)
                    }
                }
            }
        }
    }

    private fun loadUserData(id: Int) {
        val user = db.getUserById(id)
        user?.let {
            binding.inputUserName.setText(it.username)
            binding.inputPassword.setText(it.password)
        }
    }

    private fun insertUser(username: String, password: String) {
        val newUser = UserDTO(
            id = 0, // Se autogenera
            username = username,
            password = password
        )

        val success = db.insertUser(newUser)

        if (success) {
            Toast.makeText(this, "Usuario registrado exitosamente", Toast.LENGTH_SHORT).show()
            finish()
        } else {
            Toast.makeText(this, "Error al registrar el usuario", Toast.LENGTH_SHORT).show()
        }
    }

    private fun updateUser(username: String, password: String) {
        val updatedUser = UserDTO(
            id = userId,
            username = username,
            password = password
        )

        val success = db.updateUser(updatedUser)

        if (success) {
            Toast.makeText(this, "Usuario actualizado exitosamente", Toast.LENGTH_SHORT).show()
            finish()
        } else {
            Toast.makeText(this, "Error al actualizar el usuario", Toast.LENGTH_SHORT).show()
        }
    }
}