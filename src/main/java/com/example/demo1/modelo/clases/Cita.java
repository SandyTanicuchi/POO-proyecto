package com.example.demo1.modelo.clases;

import java.time.LocalDateTime;
import jakarta.persistence.*;

@Entity
@Table(name = "cita")
public class Cita {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private Integer id_usuario;

    @Column(nullable = false)
    private Integer id_doctor;

    @Column(nullable = false, length = 50)
    private String estado;

    private LocalDateTime fecha;

    public Cita() {
    }

    public Cita(Integer id_usuario, Integer id_doctor, String estado, LocalDateTime fecha) {
        this.id_usuario = id_usuario;
        this.id_doctor = id_doctor;
        this.estado = estado;
        this.fecha = fecha;
    }

    public Cita(Integer id, Integer id_usuario, Integer id_doctor, String estado, LocalDateTime fecha) {
        this.id = id;
        this.id_usuario = id_usuario;
        this.id_doctor = id_doctor;
        this.estado = estado;
        this.fecha = fecha;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(Integer id_usuario) {
        this.id_usuario = id_usuario;
    }

    public Integer getId_doctor() {
        return id_doctor;
    }

    public void setId_doctor(Integer id_doctor) {
        this.id_doctor = id_doctor;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fechaCita) {
        this.fecha = fechaCita;
    }

    @Override
    public String toString() {
        return ("Cita: " + "id=" + id + 
        ", id_usuario=" + id_usuario + 
        ", id_doctor=" + id_doctor +
        ", estado=" + estado +
        ", fechaCita=" + fecha);
    }

}
