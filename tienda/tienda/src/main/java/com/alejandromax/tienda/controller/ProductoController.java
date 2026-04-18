package com.alejandromax.tienda.controller;

import com.alejandromax.tienda.entity.Producto;
import com.alejandromax.tienda.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("productos", productoService.listarActivos());
        model.addAttribute("producto", new Producto());
        return "productos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        Producto producto = productoService.listarActivos().stream()
                .filter(p -> p.getCodigoProducto().equals(id))
                .findFirst()
                .orElse(new Producto());
        model.addAttribute("productos", productoService.listarActivos());
        model.addAttribute("producto", producto);
        return "productos";
    }

    @PostMapping
    public String guardar(@ModelAttribute Producto producto) {
        producto.setEstado(true);
        productoService.guardar(producto);
        return "redirect:/productos";
    }

    @PutMapping("/{id}")
    public String actualizar(@PathVariable Integer id, @ModelAttribute Producto producto) {
        producto.setCodigoProducto(id);
        producto.setEstado(true);
        productoService.guardar(producto);
        return "redirect:/productos";
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Integer id) {
        productoService.eliminar(id);
        return "redirect:/productos";
    }
}