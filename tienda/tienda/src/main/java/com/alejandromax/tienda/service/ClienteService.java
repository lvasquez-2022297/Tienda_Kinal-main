package com.alejandromax.tienda.service;

import com.alejandromax.tienda.entity.Cliente;
import java.util.List;

public interface ClienteService {
    List<Cliente> listarActivos();
    Cliente buscarPorId(Integer id);
    void guardar(Cliente cliente);
    void eliminar(Integer id);
}