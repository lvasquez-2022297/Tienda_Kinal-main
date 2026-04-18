package com.alejandromax.tienda.service;

import com.alejandromax.tienda.entity.Venta;
import com.alejandromax.tienda.repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VentaServiceImpl implements VentaService {

    @Autowired private VentaRepository repo;

    @Override
    public List<Venta> listarTodas() {
        return repo.findAll();
    }

    @Override
    public Venta buscarPorId(Integer id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void guardar(Venta venta) {
        repo.save(venta);
    }

    @Override
    public void eliminar(Integer id) {
        repo.deleteById(id);
    }
}