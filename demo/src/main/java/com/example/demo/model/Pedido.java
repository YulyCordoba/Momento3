package com.example.demo.model;
 
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
 
@Entity
@Table(name = "pedidos")
public class Pedido {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idPedido;
 
    @Column(nullable = false)
    private String direccionEnvio;
 
    @Column(nullable = false)
    private String estado;
 
    // Relación: un pedido pertenece a un cliente
    @ManyToOne
    @JoinColumn(name = "id_cliente", nullable = false)
    private Cliente cliente;
 
    // Relación: un pedido puede tener muchos productos
    @ManyToMany
    @JoinTable(
        name = "pedido_productos",
        joinColumns = @JoinColumn(name = "id_pedido"),
        inverseJoinColumns = @JoinColumn(name = "id_producto")
    )
    private List<Producto> productos = new ArrayList<>();
 
    // constructor vacío
    public Pedido() {}
 
    // constructor con parámetros
    public Pedido(int idPedido, String direccionEnvio, String estado) {
        this.idPedido = idPedido;
        this.direccionEnvio = direccionEnvio;
        this.estado = estado;
    }
 
    // getter y setter idPedido
    public int getIdPedido() {
        return idPedido;
    }
 
    public void setIdPedido(int idPedido) {
        if (idPedido > 0) {
            this.idPedido = idPedido;
        } else {
            System.out.println("Error: el id debe ser mayor a 0");
        }
    }
 
    // getter y setter direccion
    public String getDireccionEnvio() {
        return direccionEnvio;
    }
 
    public void setDireccionEnvio(String direccionEnvio) {
        if (direccionEnvio != null && !direccionEnvio.trim().isEmpty()) {
            this.direccionEnvio = direccionEnvio.trim();
        } else {
            System.out.println("La dirección es obligatoria.");
        }
    }
 
    // getter y setter estado
    public String getEstado() {
        return estado;
    }
 
    public void setEstado(String estado) {
        if (estado != null && !estado.isBlank()) {
            this.estado = estado;
        } else {
            System.out.println("El estado no puede estar vacío.");
        }
    }
 
    // getter y setter cliente
    public Cliente getCliente() {
        return cliente;
    }
 
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
 
    // getter y setter productos
    public List<Producto> getProductos() {
        return productos;
    }
 
    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }
 
    // método auxiliar para agregar producto al pedido
    public void agregarProducto(Producto producto) {
        this.productos.add(producto);
    }
 
    // método confirmar pedido
    public void confirmarPedido() {
        System.out.println("Confirmando pedido...");
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        this.estado = "Confirmado";
        System.out.println("Pedido confirmado exitosamente.");
    }
 
    // método verificar estado
    public void verificarEstado() {
        System.out.println("Verificando estado del pedido...");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Estado actual: " + estado);
    }
}