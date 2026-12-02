package com.marcia.maciabackapi.controladores


import com.marcia.maciabackapi.dtos.EmpleadoRequest
import com.marcia.maciabackapi.dtos.EmpleadoResponse
import com.marcia.maciabackapi.dtos.EmpleadoUpdateRequest
import com.marcia.maciabackapi.servicios.EmpleadoService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/empleados")
@CrossOrigin(origins = ["*"])
class EmpleadoController(
    private val empleadoService: EmpleadoService
) {

    // Listado completo
    @GetMapping
    fun listar(): ResponseEntity<List<EmpleadoResponse>> =
        ResponseEntity.ok(empleadoService.listarTodos())

    // Consulta por ID
    @GetMapping("/{id}")
    fun obtenerPorId(@PathVariable id: Int): ResponseEntity<EmpleadoResponse> =
        ResponseEntity.ok(empleadoService.obtenerPorId(id))

    // Alta de empleado
    @PostMapping
    fun crear(@RequestBody request: EmpleadoRequest): ResponseEntity<EmpleadoResponse> =
        ResponseEntity.status(HttpStatus.CREATED).body(empleadoService.crear(request))

    // Modificación de empleado
    @PutMapping("/{id}")
    fun actualizar(
        @PathVariable id: Int,
        @RequestBody request: EmpleadoUpdateRequest
    ): ResponseEntity<EmpleadoResponse> =
        ResponseEntity.ok(empleadoService.actualizar(id, request))

    // Baja de empleado
    @DeleteMapping("/{id}")
    fun eliminar(@PathVariable id: Int): ResponseEntity<Void> {
        empleadoService.eliminar(id)
        return ResponseEntity.noContent().build()
    }
}