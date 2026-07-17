package com.example.demo1.modelo.dao;
import java.util.List;

public interface InterfazDAO<T> {
    public T buscar(Integer id);
    public List<T> listarTodo();
    public void eliminar(Integer id);
    public void insertar(T insertar);
    public void actualizar(T actualizar);
}
