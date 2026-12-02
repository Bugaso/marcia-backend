package com.marcia.maciabackapi.servicios

import com.marcia.maciabackapi.data.Empleado
import com.marcia.maciabackapi.dtos.EmpleadoRequest
import com.marcia.maciabackapi.dtos.EmpleadoResponse
import com.marcia.maciabackapi.dtos.EmpleadoUpdateRequest
import com.marcia.maciabackapi.dtos.toResponse
import com.marcia.maciabackapi.repositorios.EmpleadoRepository
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.server.ResponseStatusException

@Service
class EmpleadoService(
    private val empleadoRepository: EmpleadoRepository
) {

    @Transactional(readOnly = true)
    fun listarTodos(): List<EmpleadoResponse> =
        empleadoRepository.findAll().map { it.toResponse() }

    @Transactional(readOnly = true)
    fun obtenerPorId(id: Int): EmpleadoResponse {
        val empleado = empleadoRepository.findById(id)
            .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Empleado no encontrado con ID: $id") }
        return empleado.toResponse()
    }

    @Transactional
    fun crear(request: EmpleadoRequest): EmpleadoResponse {
        if (empleadoRepository.existsByDni(request.dni)) {
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Ya existe un empleado con el DNI ${request.dni}")
        }

        val nuevoEmpleado = Empleado(
            nombre = request.nombre,
            apellido = request.apellido,
            dni = request.dni,
            role = request.role,
            direccion = request.direccion,
            shifts = request.shifts,
            rating = request.rating
        )

        return empleadoRepository.save(nuevoEmpleado).toResponse()
    }

    @Transactional
    fun actualizar(id: Int, request: EmpleadoUpdateRequest): EmpleadoResponse {
        val empleado = empleadoRepository.findById(id)
            .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Empleado no encontrado con ID: $id") }

        request.nombre?.let { empleado.nombre = it }
        request.apellido?.let { empleado.apellido = it }
        request.role?.let { empleado.role = it }
        request.direccion?.let { empleado.direccion = it }
        request.shifts?.let { empleado.shifts = it }
        request.rating?.let { empleado.rating = it }

        request.dni?.let { nuevoDni ->
            if (nuevoDni != empleado.dni && empleadoRepository.existsByDni(nuevoDni)) {
                throw ResponseStatusException(HttpStatus.BAD_REQUEST, "El DNI $nuevoDni ya pertenece a otro empleado")
            }
            empleado.dni = nuevoDni
        }

        return empleadoRepository.save(empleado).toResponse()
    }

    @Transactional
    fun eliminar(id: Int) {
        if (!empleadoRepository.existsById(id)) {
            throw ResponseStatusException(HttpStatus.NOT_FOUND, "Empleado no encontrado con ID: $id")
        }
        empleadoRepository.deleteById(id)
    }
}