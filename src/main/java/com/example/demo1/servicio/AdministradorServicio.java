package com.example.demo1.servicio;

import com.example.demo1.modelo.clases.Administrador;
import com.example.demo1.modelo.dao.AdministradorDAO;

import java.util.List;

public class AdministradorServicio implements InterfazServicio<Administrador>{
    private AdministradorDAO administradorDAO;

    public AdministradorServicio(AdministradorDAO administradorDAO) {
        this.administradorDAO = administradorDAO;
<<<<<<< HEAD
    }
=======
    } 
>>>>>>> modelo

    @Override
    public Administrador buscar(Integer id) {
        return administradorDAO.buscar(id);
    }

    @Override
    public List<Administrador> listarTodo() {
        return administradorDAO.listarTodo();
    }

    @Override
    public void eliminar(Integer id) {
        administradorDAO.eliminar(id);
    }

    @Override
    public void insertar(Administrador insertar) {
        administradorDAO.insertar(insertar);
    }

    @Override
    public void actualizar(Administrador actualizar) {
        administradorDAO.actualizar(actualizar);
    }
}
