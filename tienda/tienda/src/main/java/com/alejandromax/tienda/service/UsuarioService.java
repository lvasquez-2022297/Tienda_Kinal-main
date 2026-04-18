package com.alejandromax.tienda.service;

import com.alejandromax.tienda.entity.Usuario;
import java.util.List;

public interface UsuarioService {
    List<Usuario> listarTodos();
    Usuario buscarPorId(Integer id);
    Usuario guardar(Usuario usuario);
    void eliminar(Integer id);
    Usuario buscarPorUsername(String username);
}