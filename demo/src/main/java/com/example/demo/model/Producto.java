package com.example.demo.model;
 
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
 
@Entity
@Table(name = "productos")
public class Producto {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idProducto;
 
    @Column(nullable = false)
    private String nombre;
 
    @Column(nullable = false)
    private String descripcion;
 
    @Column(nullable = false)
    private double precio;
 
    @Column(nullable = false)
    private String categoria;
 
    @Column(nullable = false)
    private int stock;
 
    // Relación inversa con Pedido (muchos a muchos)
    @ManyToMany(mappedBy = "productos")
    private List<Pedido> pedidos = new ArrayList<>();
 
    // constructor vacío
    public Producto() {}
 
    // constructor con parámetros
    public Producto(int idProducto, String nombre, String descripcion,
                    double precio, String categoria, int stock) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.categoria = categoria;
        this.stock = stock;
    }
 
    // getter y setter id
    public int getIdProducto() {
        return idProducto;
    }
 
    public void setIdProducto(int idProducto) {
        if (idProducto > 0) {
            this.idProducto = idProducto;
        } else {
            System.out.println("Error: el idProducto debe ser mayor a 0");
        }
    }
 
    // getter y setter nombre
    public String getNombre() {
        return nombre;
    }
 
    public void setNombre(String nombre) {
        if (nombre != null && !nombre.isBlank()) {
            this.nombre = nombre;
        } else {
            System.out.println("Error: nombre inválido");
        }
    }
 
    // getter y setter descripcion
    public String getDescripcion() {
        return descripcion;
    }
 
    public void setDescripcion(String descripcion) {
        if (descripcion != null && !descripcion.isBlank()) {
            this.descripcion = descripcion;
        } else {
            System.out.println("Error: la descripción no puede estar vacía");
        }
    }
 
    // getter y setter precio
    public double getPrecio() {
        return precio;
    }
 
    public void setPrecio(double precio) {
        if (precio > 0) {
            this.precio = precio;
        } else {
            System.out.println("Error: el precio debe ser mayor a 0");
        }
    }
 
    // getter y setter categoria
    public String getCategoria() {
        return categoria;
    }
 
    public void setCategoria(String categoria) {
        if (categoria != null && categoria.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
            this.categoria = categoria;
        } else {
            System.out.println("Error: categoría inválida");
        }
    }
 
    // getter y setter stock
    public int getStock() {
        return stock;
    }
 
    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        } else {
            System.out.println("Error: el stock no puede ser negativo");
        }
    }
 
    // getter pedidos
    public List<Pedido> getPedidos() {
        return pedidos;
    }
}