package com.edu.uptc.ejerciciosdidacticos.worker.data
data class WorkerDTO(var id: Int, var nombre: String, var apellido: String, var cedula: String, var cargo: String, var salario: Double,
    var fechaIngreso: String, var empresaId: Int
)