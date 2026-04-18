package com.alejandromax.tienda.controller;

import com.alejandromax.tienda.entity.Venta;
import com.alejandromax.tienda.service.ClienteService;
import com.alejandromax.tienda.service.VentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@Controller
@RequestMapping("/ventas")
public class VentaController {

    @Autowired
    private VentaService ventaService;

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("ventas", ventaService.listarTodas());
        model.addAttribute("venta", new Venta());
        model.addAttribute("clientes", clienteService.listarActivos());
        return "ventas";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("ventas", ventaService.listarTodas());
        model.addAttribute("venta", ventaService.buscarPorId(id));
        model.addAttribute("clientes", clienteService.listarActivos());
        return "ventas";
    }

    @PostMapping
    public String guardar(@ModelAttribute Venta venta) {
        if (venta.getCodigoVenta() == null) {
            venta.setFechaVenta(LocalDate.now());
            venta.setEstado(true);
            venta.setTotal(0.0);
            venta.setUsuariosCodigoUsuario(1);
        }
        ventaService.guardar(venta);
        return "redirect:/ventas";
    }

    @PutMapping("/{id}")
    public String actualizar(@PathVariable Integer id, @ModelAttribute Venta venta) {
        Venta existente = ventaService.buscarPorId(id);
        venta.setCodigoVenta(id);
        venta.setFechaVenta(existente.getFechaVenta());
        venta.setEstado(existente.getEstado());
        venta.setUsuariosCodigoUsuario(existente.getUsuariosCodigoUsuario());
        ventaService.guardar(venta);
        return "redirect:/ventas";
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Integer id) {
        ventaService.eliminar(id);
        return "redirect:/ventas";
    }
}