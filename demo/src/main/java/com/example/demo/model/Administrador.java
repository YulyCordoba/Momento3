package com.example.demo.model;
 
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
 
@Entity
@Table(name = "administradores")
public class Administrador extends Usuario {
 
    @Column(nullable = false)
    private String rol;
 
    public Administrador() {}
 
    public Administrador(String rol) {
        super();
        this.rol = rol;
    }
 
    public Administrador(int idUsuario, String nombre, String apellido,
                         String email, String telefono,
                         String direccion, String contrasena,
                         String rol) {
        super(idUsuario, nombre, apellido, email, telefono, direccion, contrasena);
        this.rol = rol;
    }
 
    public void gestionar() {
        System.out.println("El administrador gestiona la tienda");
    }
 
    public String getRol() {
        return rol;
    }
 
    public void setRol(String rol) {
        this.rol = rol;
    }
 
    @Override
    public void mostrarRol() {
        System.out.println("Soy administrador con rol: " + rol);
    }
}
 