package com.example.demo1.modelo.dao;

import java.util.List;

import com.example.demo1.modelo.clases.Administrador;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.TypedQuery;

public class AdministradorDAO implements InterfazDAO<Administrador> {
    private EntityManager em;

    public AdministradorDAO(EntityManager em) {
        this.em = em;
    }

    @Override
    public Administrador buscar(Integer id) {
        try {
            if (id == null) {
                throw new IllegalArgumentException("El ID no puede ser null");
            }
            Administrador administrador = em.find(Administrador.class, id);
            if (administrador == null) {
                throw new EntityNotFoundException("No se encontró un administrador con ese ID: " + id);
            }
            return administrador;
        } catch (Exception e) {
            throw new RuntimeException("Error al buscar el administrador: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Administrador> listarTodo() {
        try {
            TypedQuery<Administrador> query = em.createQuery("SELECT a FROM Administrador a", Administrador.class);
            return query.getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Error al listar los administradores: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(Integer id) {
        try {
            if (id == null) {
                throw new IllegalArgumentException("El ID no puede ser null");
            }

            em.getTransaction().begin();

            Administrador administrador = em.find(Administrador.class, id);
            if (administrador == null) {
                throw new EntityNotFoundException("No se encontró administrador con ID: " + id);
            }

            em.remove(administrador);
            em.getTransaction().commit();

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al eliminar el administrador: " + e.getMessage(), e);
        }
    }

    @Override
    public void insertar(Administrador insertar) {
        try {
            if (insertar == null) {
                throw new IllegalArgumentException("EL administrador a insertar no puede ser null");
            }

            em.getTransaction().begin();
            em.persist(insertar);
            em.getTransaction().commit();

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al insertar el administrador: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(Administrador actualizar) {
        try {
            if (actualizar == null) {
                throw new IllegalArgumentException("El administrador a actualizar no puede ser null");
            }

            if (actualizar.getId() == null) {
                throw new IllegalArgumentException("El administrador debe tener un ID para actualizar");
            }

            em.getTransaction().begin();

            Administrador administrador = em.find(Administrador.class, actualizar.getId());
            if (administrador == null) {
                throw new EntityNotFoundException("No se encontró administrador con ID: " + actualizar.getId());
            }

            em.merge(actualizar);
            em.getTransaction().commit();

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al actualizar el administrador: " + e.getMessage(), e);
        }
    }
}
