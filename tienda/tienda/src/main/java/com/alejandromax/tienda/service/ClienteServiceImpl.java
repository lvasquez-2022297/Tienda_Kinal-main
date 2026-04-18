package com.alejandromax.tienda.service;

import com.alejandromax.tienda.entity.Cliente;
import com.alejandromax.tienda.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClienteServiceImpl implements ClienteService {

    @Autowired private ClienteRepository repo;

    @Override
    public List<Cliente> listarActivos() {
        return repo.findAll();
    }

    @Override
    public Cliente buscarPorId(Integer id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void guardar(Cliente cliente) {
        repo.save(cliente);
    }

    @Override
    public void eliminar(Integer id) {
        repo.deleteById(id);
    }
}