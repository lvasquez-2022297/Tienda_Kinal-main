package com.alejandromax.tienda.service;

import com.alejandromax.tienda.entity.DetalleVenta;
import com.alejandromax.tienda.repository.DetalleVentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DetalleVentaServiceImpl implements DetalleVentaService {

    @Autowired private DetalleVentaRepository repo;

    @Override
    public List<DetalleVenta> listarTodos() {
        return repo.findAll();
    }

    @Override
    public DetalleVenta buscarPorId(Integer id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void guardar(DetalleVenta detalle) {
        repo.save(detalle);
    }

    @Override
    public void eliminar(Integer id) {
        repo.deleteById(id);
    }
}