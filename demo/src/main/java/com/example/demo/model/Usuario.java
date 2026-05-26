package com.example.demo.model;
 
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;
 
@Entity
@Table(name = "usuarios")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Usuario {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idUsuario;
 
    @Column(nullable = false)
    private String nombre;
 
    @Column(nullable = false)
    private String apellido;
 
    @Column(nullable = false, unique = true)
    private String email;
 
    @Column(nullable = false)
    private String telefono; // Cambiado a String para soportar +57, 0...
 
    @Column(nullable = false)
    private String direccion;
 
    @Column(nullable = false)
    private String contrasena;
 
    // constructor vacío
    public Usuario() {}
 
    // constructor con parámetros
    public Usuario(int idUsuario, String nombre, String apellido,
                   String email, String telefono,
                   String direccion, String contrasena) {
        setIdUsuario(idUsuario);
        setNombre(nombre);
        setApellido(apellido);
        setEmail(email);
        setTelefono(telefono);
        setDireccion(direccion);
        setContrasena(contrasena);
    }
 
    // método abstracto para herencia
    public abstract void mostrarRol();
 
    // getters y setters
    public int getIdUsuario() {
        return idUsuario;
    }
 
    public void setIdUsuario(int idUsuario) {
        if (idUsuario > 0) {
            this.idUsuario = idUsuario;
        } else {
            System.out.println("Error: El ID debe ser mayor a 0.");
        }
    }
 
    public String getNombre() {
        return nombre;
    }
 
    public void setNombre(String nombre) {
        if (nombre != null && nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ]+")) {
            this.nombre = nombre;
        } else {
            System.out.println("Error: nombre inválido.");
        }
    }
 
    public String getApellido() {
        return apellido;
    }
 
    public void setApellido(String apellido) {
        if (apellido != null && apellido.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ]+")) {
            this.apellido = apellido;
        } else {
            System.out.println("Error: apellido inválido.");
        }
    }
 
    public String getEmail() {
        return email;
    }
 
    public void setEmail(String email) {
        if (email != null && email.contains("@")) {
            this.email = email;
        } else {
            System.out.println("Error: email inválido.");
        }
    }
 
    public String getTelefono() {
        return telefono;
    }
 
    public void setTelefono(String telefono) {
        if (telefono != null && !telefono.isBlank()) {
            this.telefono = telefono;
        } else {
            System.out.println("Error: teléfono inválido.");
        }
    }
 
    public String getDireccion() {
        return direccion;
    }
 
    public void setDireccion(String direccion) {
        if (direccion != null && !direccion.isBlank()) {
            this.direccion = direccion;
        } else {
            System.out.println("Error: dirección inválida.");
        }
    }
 
    public String getContrasena() {
        return contrasena;
    }
 
    public void setContrasena(String contrasena) {
        if (contrasena != null && contrasena.length() >= 8) {
            this.contrasena = contrasena;
        } else {
            System.out.println("Error: contraseña inválida (mínimo 8 caracteres).");
        }
    }
}