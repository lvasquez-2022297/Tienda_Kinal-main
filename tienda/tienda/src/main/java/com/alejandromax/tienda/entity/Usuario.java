package com.alejandromax.tienda.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo_usuario")
    private Integer codigoUsuario;

    @Column(name = "username", length = 100, nullable = false)
    private String username;

    @Column(name = "password", length = 255, nullable = false)
    private String password;

    @Column(name = "nombre_usuario", length = 50)
    private String nombreUsuario;

    @Column(name = "email", length = 60, unique = true)
    private String email;

    @Column(name = "rol", length = 45)
    private String rol;

    private Boolean estado;

    public Usuario() {}

    public Integer getCodigoUsuario() {
        return codigoUsuario; }

    public void setCodigoUsuario(Integer codigoUsuario)
    { this.codigoUsuario = codigoUsuario; }


    public String getUsername()
    { return username; }

    public void setUsername(String username)
    { this.username = username; }

    public String getPassword()
    { return password; }

    public void setPassword(String password)
    { this.password = password; }

    public String getNombreUsuario()
    { return nombreUsuario; }

    public void setNombreUsuario(String nombreUsuario)
    { this.nombreUsuario = nombreUsuario; }

    public String getEmail()
    { return email; }

    public void setEmail(String email)
    { this.email = email; }

    public String getRol()
    { return rol; }

    public void setRol(String rol)
    { this.rol = rol; }

    public Boolean getEstado()
    { return estado; }

    public void setEstado(Boolean estado)
    { this.estado = estado; }
}