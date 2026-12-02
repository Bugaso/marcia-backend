package com.marcia.maciabackapi.dtos

import com.marcia.maciabackapi.data.Empleado

data class EmpleadoRequest(
    val nombre: String,
    val apellido: String,
    val dni: Int,
    val role: String,
    val direccion: String = "",
    val shifts: String = "",
    val rating: String = ""
)

data class EmpleadoUpdateRequest(
    val nombre: String? = null,
    val apellido: String? = null,
    val dni: Int? = null,
    val role: String? = null,
    val direccion: String? = null,
    val shifts: String? = null,
    val rating: String? = null
)

data class EmpleadoResponse(
    val id: Int,
    val nombre: String,
    val apellido: String,
    val dni: Int,
    val role: String,
    val direccion: String,
    val shifts: String,
    val rating: String
)

fun Empleado.toResponse() = EmpleadoResponse(
    id = this.id ?: 0,
    nombre = this.nombre,
    apellido = this.apellido,
    dni = this.dni,
    role = this.role,
    direccion = this.direccion,
    shifts = this.shifts,
    rating = this.rating
)