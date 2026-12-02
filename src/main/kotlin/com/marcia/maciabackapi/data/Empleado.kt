package com.marcia.maciabackapi.data

import jakarta.persistence.*

@Entity
@Table(name = "empleados")
class Empleado(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int? = null,

    @Column(nullable = false, length = 100)
    var nombre: String = "",

    @Column(nullable = false, length = 100)
    var apellido: String = "",

    @Column(nullable = false, unique = true)
    var dni: Int = 0,

    @Column(nullable = false, length = 50)
    var role: String = "",

    @Column(length = 255)
    var direccion: String = "",

    @Column(length = 100)
    var shifts: String = "",

    @Column(length = 20)
    var rating: String = ""
)