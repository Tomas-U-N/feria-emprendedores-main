package com.feria.modelos;

import java.util.ArrayList;
import java.util.List;

public class Emprendedor {

    private String nombre;
    private String idEmprendedor;
    private String telefono;
    private String email;
    private String categoria;
    private List<Producto> productos;

    public Emprendedor(String nombre, String idEmprendedor, String telefono, String email, String categoria) {
        this.nombre = nombre;
        this.idEmprendedor = idEmprendedor;
        this.telefono = telefono;
        this.email = email;
        this.categoria = categoria;
        this.productos = new ArrayList<>();
    }

    public boolean esValido() {
        return nombre != null && !nombre.trim().isEmpty() &&
               idEmprendedor != null && !idEmprendedor.trim().isEmpty() &&
               email != null && email.contains("@");
    }

    public void agregarProducto(Producto producto) {
        if (producto != null) {
            this.productos.add(producto);
        }
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public String getIdEmprendedor() { return idEmprendedor; }
    public String getTelefono() { return telefono; }
    public String getEmail() { return email; }
    public String getCategoria() { return categoria; }
    public List<Producto> getProductos() { return productos; }
}