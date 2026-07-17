package com.example.demo1.modelo.dao;

import java.util.List;

import com.example.demo1.modelo.clases.Cita;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.EntityNotFoundException;

public class CitaDAO implements InterfazDAO<Cita> {
    private EntityManager em;

    public CitaDAO(EntityManager em) {
        this.em = em;
    }

    @Override
    public Cita buscar(Integer id) {
        try {
            if (id == null) {
                throw new IllegalArgumentException("El ID no puede ser null");
            }
            Cita cita = em.find(Cita.class, id);
            if (cita == null) {
                throw new EntityNotFoundException("No se encontró cita con ID: " + id);
            }
            return cita;
        } catch (Exception e) {
            throw new RuntimeException("Error al buscar la cita: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Cita> listarTodo() {
        try {
            TypedQuery<Cita> query = em.createQuery("SELECT c FROM Cita c", Cita.class);
            return query.getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Error al listar las citas: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(Integer id) {
        try {
            if (id == null) {
                throw new IllegalArgumentException("El ID no puede ser null");
            }
            
            em.getTransaction().begin();
            
            Cita cita = em.find(Cita.class, id);
            if (cita == null) {
                throw new EntityNotFoundException("No se encontró cita con ID: " + id);
            }
            
            em.remove(cita);
            em.getTransaction().commit();
            
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al eliminar la cita: " + e.getMessage(), e);
        }
    }

    @Override
    public void insertar(Cita insertar) {
        try {
            if (insertar == null) {
                throw new IllegalArgumentException("La cita a insertar no puede ser null");
            }
            
            em.getTransaction().begin();
            em.persist(insertar);
            em.getTransaction().commit();
            
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al insertar la cita: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(Cita actualizar) {
        try {
            if (actualizar == null) {
                throw new IllegalArgumentException("La cita a actualizar no puede ser null");
            }
            
            if (actualizar.getId() == null) {
                throw new IllegalArgumentException("La cita debe tener un ID para actualizar");
            }
            
            em.getTransaction().begin();
            
            Cita existente = em.find(Cita.class, actualizar.getId());
            if (existente == null) {
                throw new EntityNotFoundException("No se encontró cita con ID: " + actualizar.getId());
            }
            
            em.merge(actualizar);
            em.getTransaction().commit();
            
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al actualizar la cita: " + e.getMessage(), e);
        }
    }
}