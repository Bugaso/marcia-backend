package com.marcia.maciabackapi.repositorios



import com.marcia.maciabackapi.data.Empleado
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository



@Repository
interface EmpleadoRepository : JpaRepository<Empleado, Int> {
    fun existsByDni(dni: Int): Boolean
}