package com.example.demo.model;
 
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
 
@Entity
@Table(name = "clientes")
public class Cliente extends Usuario {
 
    @Column(nullable = false)
    private String tipoCliente;
 
    // Relación: un cliente puede tener muchos pedidos
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Pedido> pedidos = new ArrayList<>();
 
    public Cliente() {}
 
    public Cliente(String tipoCliente) {
        super();
        this.tipoCliente = tipoCliente;
    }
 
    public Cliente(int idUsuario, String nombre, String apellido,
                   String email, String telefono,
                   String direccion, String contrasena,
                   String tipoCliente) {
        super(idUsuario, nombre, apellido, email, telefono, direccion, contrasena);
        this.tipoCliente = tipoCliente;
    }
 
    public void comprar() {
        System.out.println("El cliente va a comprar");
    }
 
    public String getTipoCliente() {
        return tipoCliente;
    }
 
    public void setTipoCliente(String tipoCliente) {
        this.tipoCliente = tipoCliente;
    }
 
    public List<Pedido> getPedidos() {
        return pedidos;
    }
 
    public void setPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }
 
    // Método auxiliar para agregar un pedido
    public void agregarPedido(Pedido pedido) {
        pedidos.add(pedido);
        pedido.setCliente(this);
    }
 
    @Override
    public void mostrarRol() {
        System.out.println("Soy cliente " + tipoCliente);
    }
}
 