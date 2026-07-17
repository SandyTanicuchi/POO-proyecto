package com.example.demo1.servicio;

import java.util.List;

public interface InterfazServicio<T> {
    public T buscar(Integer id);
    public List<T> listarTodo();
    public void eliminar(Integer id);
    public void insertar(T insertar);
    public void actualizar(T actualizar);
}
