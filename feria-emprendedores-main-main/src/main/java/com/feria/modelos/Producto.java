package com.feria.modelos;

public class Producto {

    private String nombre;
    private double precio;
    private int stock;
    private String categoriaProducto;
    private String emprendedorId;

   public Producto(String nombre, double precio, int stock, String categoriaProducto, String emprendedorId) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.categoriaProducto = categoriaProducto;
        this.emprendedorId = emprendedorId;
    }

    public double calcularValorTotal() {
        return precio * stock;
    }

    public String obtenerInformacionFormateada() {
        return nombre + " - $" + precio + " (stock: " + stock + ")";
    }

    public boolean tieneStockBajo() {
        return stock < 5;
    }

    public void disminuirStock(int cantidad) {
        this.stock -= cantidad;
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }
    public String getCategoriaProducto() { return categoriaProducto; }
    public String getEmprendedorId() { return emprendedorId; }
}