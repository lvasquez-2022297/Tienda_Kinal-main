package com.alejandromax.tienda.controller;

import com.alejandromax.tienda.entity.Usuario;
import com.alejandromax.tienda.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("usuarios", usuarioService.listarTodos());
        model.addAttribute("usuario", new Usuario());
        return "usuarios";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("usuarios", usuarioService.listarTodos());
        model.addAttribute("usuario", usuarioService.buscarPorId(id));
        return "usuarios";
    }

    @PostMapping
    public String guardar(@ModelAttribute Usuario usuario) {
        usuario.setEstado(true);
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        usuarioService.guardar(usuario);
        return "redirect:/usuarios";
    }

    @PutMapping("/{id}")
    public String actualizar(@PathVariable Integer id, @ModelAttribute Usuario usuario) {
        Usuario usuarioExistente = usuarioService.buscarPorId(id);
        if (usuario.getPassword() == null || usuario.getPassword().isEmpty()) {
            usuario.setPassword(usuarioExistente.getPassword());
        } else {
            usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        }
        usuario.setCodigoUsuario(id);
        usuarioService.guardar(usuario);
        return "redirect:/usuarios";
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Integer id) {
        usuarioService.eliminar(id);
        return "redirect:/usuarios";
    }
}