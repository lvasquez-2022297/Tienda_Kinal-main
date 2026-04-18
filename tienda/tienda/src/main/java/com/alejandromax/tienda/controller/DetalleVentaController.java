package com.alejandromax.tienda.controller;

import com.alejandromax.tienda.entity.DetalleVenta;
import com.alejandromax.tienda.service.DetalleVentaService;
import com.alejandromax.tienda.service.ProductoService;
import com.alejandromax.tienda.service.VentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/detalles")
public class DetalleVentaController {

    @Autowired private DetalleVentaService detalleService;
    @Autowired private ProductoService productoService;
    @Autowired private VentaService ventaService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("detalles", detalleService.listarTodos());
        model.addAttribute("detalle", new DetalleVenta());
        model.addAttribute("productos", productoService.listarActivos());
        model.addAttribute("ventas", ventaService.listarTodas());
        return "detalle_ventas";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("detalles", detalleService.listarTodos());
        model.addAttribute("detalle", detalleService.buscarPorId(id));
        model.addAttribute("productos", productoService.listarActivos());
        model.addAttribute("ventas", ventaService.listarTodas());
        return "detalle_ventas";
    }

    @PostMapping
    public String guardar(@ModelAttribute DetalleVenta detalle) {
        detalleService.guardar(detalle);
        return "redirect:/detalles";
    }

    @PutMapping("/{id}")
    public String actualizar(@PathVariable Integer id, @ModelAttribute DetalleVenta detalle) {
        detalle.setCodigoDetalleVenta(id);
        detalleService.guardar(detalle);
        return "redirect:/detalles";
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Integer id) {
        detalleService.eliminar(id);
        return "redirect:/detalles";
    }
}