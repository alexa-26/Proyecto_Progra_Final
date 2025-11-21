package com.edu.uptc.ejerciciosdidacticos.worker.ui

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.edu.uptc.ejerciciosdidacticos.company.data.CompanyDatabaseHelper
import com.edu.uptc.ejerciciosdidacticos.databinding.ActivityFormWorkerBinding
import com.edu.uptc.ejerciciosdidacticos.worker.data.WorkerDTO
import com.edu.uptc.ejerciciosdidacticos.worker.data.WorkerDatabaseHelper

class FormWorkerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFormWorkerBinding
    private lateinit var workerDb: WorkerDatabaseHelper
    private lateinit var companyDb: CompanyDatabaseHelper

    private var workerId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFormWorkerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        workerDb = WorkerDatabaseHelper(this)
        companyDb = CompanyDatabaseHelper(this)

        loadSpinner()

        val type = intent.getStringExtra("action_type")
        workerId = intent.getIntExtra("worker_id", -1)

        if (type == "UPDATE") {
            binding.titleWorker.text = "Actualizar Trabajador"
            binding.buttonAccept.text = "Actualizar"
            loadWorker(workerId)
        } else {
            binding.titleWorker.text = "Registrar Trabajador"
            binding.buttonAccept.text = "Registrar"
        }

        binding.buttonAccept.setOnClickListener {
            if (validateInputs()) {
                if (type == "UPDATE") updateWorker()
                else insertWorker()
            }
        }

        binding.buttonBack.setOnClickListener {
            finish()
        }
    }

    private fun loadSpinner() {
        val companies = companyDb.getCompanies()
        val companyNames = companies.map { "${it.id} - ${it.nombre}" }

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, companyNames)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerEmpresa.adapter = adapter
    }

    private fun loadWorker(id: Int) {
        val worker = workerDb.getWorkerById(id) ?: return

        binding.inputNombre.setText(worker.nombre)
        binding.inputApellido.setText(worker.apellido)
        binding.inputCedula.setText(worker.cedula)
        binding.inputCargo.setText(worker.cargo)
        binding.inputSalario.setText(worker.salario.toString())
        binding.inputFecha.setText(worker.fechaIngreso)

        // Selecciona la empresa en el spinner
        val spinnerAdapter = binding.spinnerEmpresa.adapter
        for (i in 0 until spinnerAdapter.count) {
            val item = spinnerAdapter.getItem(i).toString()
            if (item.startsWith("${worker.empresaId} -")) {
                binding.spinnerEmpresa.setSelection(i)
                break
            }
        }
    }

    private fun validateInputs(): Boolean {
        return when {
            binding.inputNombre.text.isEmpty() -> {
                Toast.makeText(this, "Ingrese el nombre", Toast.LENGTH_SHORT).show()
                false
            }
            binding.inputApellido.text.isEmpty() -> {
                Toast.makeText(this, "Ingrese el apellido", Toast.LENGTH_SHORT).show()
                false
            }
            binding.inputCedula.text.isEmpty() -> {
                Toast.makeText(this, "Ingrese la cédula", Toast.LENGTH_SHORT).show()
                false
            }
            binding.inputCargo.text.isEmpty() -> {
                Toast.makeText(this, "Ingrese el cargo", Toast.LENGTH_SHORT).show()
                false
            }
            binding.inputSalario.text.isEmpty() -> {
                Toast.makeText(this, "Ingrese el salario", Toast.LENGTH_SHORT).show()
                false
            }
            binding.inputFecha.text.isEmpty() -> {
                Toast.makeText(this, "Ingrese la fecha de ingreso", Toast.LENGTH_SHORT).show()
                false
            }
            else -> true
        }
    }

    private fun insertWorker() {
        val empresaId = binding.spinnerEmpresa.selectedItem.toString().split(" - ")[0].toInt()

        val worker = WorkerDTO(
            id = 0,
            nombre = binding.inputNombre.text.toString(),
            apellido = binding.inputApellido.text.toString(),
            cedula = binding.inputCedula.text.toString(),
            cargo = binding.inputCargo.text.toString(),
            salario = binding.inputSalario.text.toString().toDouble(),
            fechaIngreso = binding.inputFecha.text.toString(),
            empresaId = empresaId
        )

        workerDb.insertWorker(worker)
        Toast.makeText(this, "Trabajador registrado exitosamente", Toast.LENGTH_SHORT).show()
        finish()
    }

    private fun updateWorker() {
        val empresaId = binding.spinnerEmpresa.selectedItem.toString().split(" - ")[0].toInt()

        val worker = WorkerDTO(
            id = workerId,
            nombre = binding.inputNombre.text.toString(),
            apellido = binding.inputApellido.text.toString(),
            cedula = binding.inputCedula.text.toString(),
            cargo = binding.inputCargo.text.toString(),
            salario = binding.inputSalario.text.toString().toDouble(),
            fechaIngreso = binding.inputFecha.text.toString(),
            empresaId = empresaId
        )

        workerDb.updateWorker(worker)
        Toast.makeText(this, "Trabajador actualizado exitosamente", Toast.LENGTH_SHORT).show()
        finish()
    }
}