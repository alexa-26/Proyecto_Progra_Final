package com.edu.uptc.ejerciciosdidacticos.company.data

data class CompanyDTO(
    var id: Int,
    var nit: String,
    var nombre: String,
    var direccion: String,
    var telefono: String,
    var email: String,
    var sector: String
)
