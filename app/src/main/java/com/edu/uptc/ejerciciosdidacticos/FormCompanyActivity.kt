package com.edu.uptc.ejerciciosdidacticos.company.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.edu.uptc.ejerciciosdidacticos.HomeActivity
import com.edu.uptc.ejerciciosdidacticos.company.data.CompanyDTO
import com.edu.uptc.ejerciciosdidacticos.company.data.CompanyDatabaseHelper
import com.edu.uptc.ejerciciosdidacticos.databinding.ActivityFormCompanyBinding

class FormCompanyActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFormCompanyBinding
    private lateinit var companyDb: CompanyDatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        this.binding = ActivityFormCompanyBinding.inflate(layoutInflater)
        this.companyDb = CompanyDatabaseHelper(this)
        setContentView(binding.root)

        val operationType = intent.getStringExtra("action_type")

        if(operationType.equals("UPDATE")) {
            binding.idTitleApp.text = "Actualizar Empresa"
            val companyId = intent.getIntExtra("company_id", -1)
            if(companyId == -1) {
                finish()
                return
            }

            val company = companyDb.getCompanyById(companyId)
            company?.let {
                binding.inputNit.setText(it.nit)
                binding.inputNombre.setText(it.nombre)
                binding.inputDireccion.setText(it.direccion)
                binding.inputTelefono.setText(it.telefono)
                binding.inputEmail.setText(it.email)
                binding.inputSector.setText(it.sector)
            }
        } else {
            binding.idTitleApp.text = "Registrar Empresa"
        }

        binding.buttonBack.setOnClickListener {
            if(operationType.equals("CREATE")) {
                startActivity(Intent(this, HomeActivity::class.java))
            } else {
                startActivity(Intent(this, ShowCompanyActivity::class.java))
            }
            finish()
        }

        binding.buttonAccept.setOnClickListener {
            if(validateFields()) {
                if(operationType.equals("CREATE")) {
                    createCompany()
                } else {
                    updateCompany()
                }
            }
        }
    }

    private fun validateFields(): Boolean {
        val nit = binding.inputNit.text.toString().trim()
        val nombre = binding.inputNombre.text.toString().trim()
        val direccion = binding.inputDireccion.text.toString().trim()
        val telefono = binding.inputTelefono.text.toString().trim()
        val email = binding.inputEmail.text.toString().trim()
        val sector = binding.inputSector.text.toString().trim()

        if(nit.isEmpty() || nombre.isEmpty() || direccion.isEmpty() ||
            telefono.isEmpty() || email.isEmpty() || sector.isEmpty()) {
            Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show()
            return false
        }

        if(!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Email inválido", Toast.LENGTH_SHORT).show()
            return false
        }

        if(telefono.length < 7) {
            Toast.makeText(this, "Teléfono debe tener al menos 7 dígitos", Toast.LENGTH_SHORT).show()
            return false
        }

        return true
    }

    private fun createCompany() {
        val nit = binding.inputNit.text.toString().trim()

        if(companyDb.companyExistsByNit(nit)) {
            Toast.makeText(this, "Ya existe una empresa con este NIT", Toast.LENGTH_SHORT).show()
            return
        }

        val company = CompanyDTO(
            id = 0,
            nit = nit,
            nombre = binding.inputNombre.text.toString().trim(),
            direccion = binding.inputDireccion.text.toString().trim(),
            telefono = binding.inputTelefono.text.toString().trim(),
            email = binding.inputEmail.text.toString().trim(),
            sector = binding.inputSector.text.toString().trim()
        )

        if(companyDb.insertCompany(company)) {
            Toast.makeText(this, "Empresa registrada exitosamente", Toast.LENGTH_SHORT).show()
            clearFields()
        } else {
            Toast.makeText(this, "Error al registrar empresa", Toast.LENGTH_SHORT).show()
        }
    }

    private fun updateCompany() {
        val companyId = intent.getIntExtra("company_id", -1)
        val nit = binding.inputNit.text.toString().trim()

        if(companyDb.companyExistsByNit(nit, companyId)) {
            Toast.makeText(this, "Ya existe otra empresa con este NIT", Toast.LENGTH_SHORT).show()
            return
        }

        val company = CompanyDTO(
            id = companyId,
            nit = nit,
            nombre = binding.inputNombre.text.toString().trim(),
            direccion = binding.inputDireccion.text.toString().trim(),
            telefono = binding.inputTelefono.text.toString().trim(),
            email = binding.inputEmail.text.toString().trim(),
            sector = binding.inputSector.text.toString().trim()
        )

        if(companyDb.updateCompany(company)) {
            Toast.makeText(this, "Empresa actualizada exitosamente", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, ShowCompanyActivity::class.java))
            finish()
        } else {
            Toast.makeText(this, "Error al actualizar empresa", Toast.LENGTH_SHORT).show()
        }
    }

    private fun clearFields() {
        binding.inputNit.setText("")
        binding.inputNombre.setText("")
        binding.inputDireccion.setText("")
        binding.inputTelefono.setText("")
        binding.inputEmail.setText("")
        binding.inputSector.setText("")
    }
}