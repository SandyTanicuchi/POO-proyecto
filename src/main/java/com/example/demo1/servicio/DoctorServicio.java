package com.example.demo1.servicio;

import com.example.demo1.modelo.clases.Doctor;
import com.example.demo1.modelo.dao.DoctorDAO;

import java.util.List;

public class DoctorServicio implements InterfazServicio<Doctor> {
    private DoctorDAO doctorDAO;

    public DoctorServicio(DoctorDAO doctorDAO) {
        this.doctorDAO = doctorDAO;
    }

    @Override
    public Doctor buscar(Integer id) {
        return doctorDAO.buscar(id);
    }

    @Override
    public List<Doctor> listarTodo() {
        return doctorDAO.listarTodo();
    }

    @Override
    public void eliminar(Integer id) {
        doctorDAO.eliminar(id);
    }

    @Override
    public void insertar(Doctor insertar) {
        doctorDAO.insertar(insertar);
    }

    @Override
    public void actualizar(Doctor actualizar) {
        doctorDAO.actualizar(actualizar);
    }
}
