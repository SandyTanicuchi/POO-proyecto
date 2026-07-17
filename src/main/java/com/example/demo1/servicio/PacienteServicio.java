package com.example.demo1.servicio;

import com.example.demo1.modelo.clases.Paciente;
import com.example.demo1.modelo.dao.PacienteDAO;

import java.util.List;

public class PacienteServicio implements InterfazServicio<Paciente> {
    private PacienteDAO pacienteDAO;

    public PacienteServicio(PacienteDAO pacienteDAO) {
        this.pacienteDAO = pacienteDAO;
    }

    @Override
    public Paciente buscar(Integer id) {
        return pacienteDAO.buscar(id);
    }

    @Override
    public List<Paciente> listarTodo() {
        return pacienteDAO.listarTodo();
    }

    @Override
    public void eliminar(Integer id) {
        pacienteDAO.eliminar(id);
    }

    @Override
    public void insertar(Paciente insertar) {
        pacienteDAO.insertar(insertar);
    }

    @Override
    public void actualizar(Paciente actualizar) {
        pacienteDAO.actualizar(actualizar);
    }
}
