package com.alejandromax.tienda.service;

import com.alejandromax.tienda.entity.Usuario;
import com.alejandromax.tienda.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.List;

@Service
public class UsuarioServiceImpl implements UsuarioService, UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Email no encontrado: " + email));

        String role = usuario.getRol().toUpperCase().startsWith("ROLE_")
                ? usuario.getRol().toUpperCase()
                : "ROLE_" + usuario.getRol().toUpperCase();

        return new User(
                usuario.getEmail(),
                usuario.getPassword(),
                usuario.getEstado() != null ? usuario.getEstado() : true,
                true, true, true,
                Collections.singletonList(new SimpleGrantedAuthority(role))
        );
    }

    @Override
    public Usuario guardar(Usuario usuario) {
        if (usuario.getUsername() == null || usuario.getUsername().isEmpty()) {
            usuario.setUsername(usuario.getEmail());
        }
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        usuario.setEstado(true);
        return usuarioRepository.save(usuario);
    }

    @Override
    public List<Usuario> listarTodos() { return usuarioRepository.findAll(); }

    @Override
    public Usuario buscarPorId(Integer id) { return usuarioRepository.findById(id).orElse(null); }

    @Override
    public void eliminar(Integer id) { usuarioRepository.deleteById(id); }

    @Override
    public Usuario buscarPorUsername(String username) { return usuarioRepository.findByUsername(username).orElse(null); }
}