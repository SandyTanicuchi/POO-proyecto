package com.example.demo1.servicio;

import com.example.demo1.modelo.clases.Cita;
import com.example.demo1.modelo.dao.CitaDAO;

import java.util.List;

public class CitaServicio implements InterfazServicio<Cita> {
    private CitaDAO citaDAO;

    public CitaServicio(CitaDAO citaDAO) {
        this.citaDAO = citaDAO;
    }

    @Override
    public Cita buscar(Integer id) {
        return citaDAO.buscar(id);
    }

    @Override
    public List<Cita> listarTodo() {
        return citaDAO.listarTodo();
    }

    @Override
    public void eliminar(Integer id) {
        citaDAO.eliminar(id);
    }

    @Override
    public void insertar(Cita insertar) {
        citaDAO.insertar(insertar);
    }

    @Override
    public void actualizar(Cita actualizar) {
        citaDAO.actualizar(actualizar);
    }
}
