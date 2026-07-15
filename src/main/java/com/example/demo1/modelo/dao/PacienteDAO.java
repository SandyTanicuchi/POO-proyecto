package com.example.demo1.modelo.dao;

import com.example.demo1.modelo.clases.Paciente;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class PacienteDAO implements InterfazDAO<Paciente>{
    private EntityManager em;

    public PacienteDAO(EntityManager em) {
        this.em = em;
    }

    @Override
    public Paciente buscar(Integer id) {
        try {
            if (id == null) {
                throw new IllegalArgumentException("El ID no puede ser null");
            }
            Paciente paciente = em.find(Paciente.class, id);
            if (paciente == null) {
                throw new EntityNotFoundException("No se encontró un paciente con ese ID: " + id);
            }
            return paciente;
        } catch (Exception e) {
            throw new RuntimeException("Error al buscar el paciente: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Paciente> listarTodo() {
        try {
            TypedQuery<Paciente> query = em.createQuery("SELECT p FROM Paciente p", Paciente.class);
            return query.getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Error al listar los paciente: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(Integer id) {
        try {
            if (id == null) {
                throw new IllegalArgumentException("El ID no puede ser null");
            }
            
            em.getTransaction().begin();
            
            Paciente paciente = em.find(Paciente.class, id);
            if (paciente == null) {
                throw new EntityNotFoundException("No se encontró paciente con ID: " + id);
            }
            
            em.remove(paciente);
            em.getTransaction().commit();
            
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al eliminar el paciente: " + e.getMessage(), e);
        }
    }

    @Override
    public void insertar(Paciente insertar) {
        try {
            if (insertar == null) {
                throw new IllegalArgumentException("EL paciente a insertar no puede ser null");
            }
            
            em.getTransaction().begin();
            em.persist(insertar);
            em.getTransaction().commit();
            
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al insertar el paciente: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(Paciente actualizar) {
        try {
            if (actualizar == null) {
                throw new IllegalArgumentException("El paciente a actualizar no puede ser null");
            }
            
            if (actualizar.getId() == null) {
                throw new IllegalArgumentException("El paciente debe tener un ID para actualizar");
            }
            
            em.getTransaction().begin();
            
            Paciente existente = em.find(Paciente.class, actualizar.getId());
            if (existente == null) {
                throw new EntityNotFoundException("No se encontró paciente con ID: " + actualizar.getId());
            }
            
            em.merge(actualizar);
            em.getTransaction().commit();
            
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al actualizar el paciente: " + e.getMessage(), e);
        }
    }
}
