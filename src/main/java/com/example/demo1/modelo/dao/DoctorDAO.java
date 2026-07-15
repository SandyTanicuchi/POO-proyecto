package com.example.demo1.modelo.dao;

import com.example.demo1.modelo.clases.Doctor;
import jakarta.persistence.*;
import java.util.List;

public class DoctorDAO implements InterfazDAO<Doctor>{
    private EntityManager em;

    public DoctorDAO(EntityManager em) {
        this.em = em;
    }

    @Override
    public Doctor buscar(Integer id) {
        try {
            if (id == null) {
                throw new IllegalArgumentException("El ID no puede ser null");
            }
            Doctor doctor = em.find(Doctor.class, id);
            if (doctor == null) {
                throw new EntityNotFoundException("No se encontró un doctor con ese ID: " + id);
            }
            return doctor;
        } catch (Exception e) {
            throw new RuntimeException("Error al buscar el doctor: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Doctor> listarTodo() {
        try {
            TypedQuery<Doctor> query = em.createQuery("SELECT p FROM Doctor p", Doctor.class);
            return query.getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Error al listar los doctor: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(Integer id) {
        try {
            if (id == null) {
                throw new IllegalArgumentException("El ID no puede ser null");
            }
            
            em.getTransaction().begin();

            Doctor doctor = em.find(Doctor.class, id);
            if (doctor == null) {
                throw new EntityNotFoundException("No se encontró doctor con ID: " + id);
            }
            
            em.remove(doctor);
            em.getTransaction().commit();
            
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al eliminar el doctor: " + e.getMessage(), e);
        }
    }

    @Override
    public void insertar(Doctor insertar) {
        try {
            if (insertar == null) {
                throw new IllegalArgumentException("EL doctor a insertar no puede ser null");
            }
            
            em.getTransaction().begin();
            em.persist(insertar);
            em.getTransaction().commit();
            
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al insertar el doctor: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(Doctor actualizar) {
        try {
            if (actualizar == null) {
                throw new IllegalArgumentException("El doctor a actualizar no puede ser null");
            }
            
            if (actualizar.getId() == null) {
                throw new IllegalArgumentException("El doctor debe tener un ID para actualizar");
            }
            
            em.getTransaction().begin();

            Doctor existente = em.find(Doctor.class, actualizar.getId());
            if (existente == null) {
                throw new EntityNotFoundException("No se encontró doctor con ID: " + actualizar.getId());
            }
            
            em.merge(actualizar);
            em.getTransaction().commit();
            
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al actualizar el doctor: " + e.getMessage(), e);
        }
    }
}

