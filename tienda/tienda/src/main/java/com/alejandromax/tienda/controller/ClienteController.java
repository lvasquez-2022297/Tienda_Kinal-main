package com.alejandromax.tienda.controller;

import com.alejandromax.tienda.entity.Cliente;
import com.alejandromax.tienda.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("clientes", clienteService.listarActivos());
        model.addAttribute("cliente", new Cliente());
        return "clientes";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("clientes", clienteService.listarActivos());
        model.addAttribute("cliente", clienteService.buscarPorId(id));
        return "clientes";
    }

    @PostMapping
    public String guardar(@ModelAttribute Cliente cliente) {
        cliente.setEstado(true);
        clienteService.guardar(cliente);
        return "redirect:/clientes";
    }

    @PutMapping("/{id}")
    public String actualizar(@PathVariable Integer id, @ModelAttribute Cliente cliente) {
        cliente.setDpiCliente(id);
        cliente.setEstado(true);
        clienteService.guardar(cliente);
        return "redirect:/clientes";
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Integer id) {
        clienteService.eliminar(id);
        return "redirect:/clientes";
    }
}