package com.feria.servicios;

import com.feria.modelos.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GestorFeria {

    private final List<Emprendedor> emprendedores;
    private final List<Producto> productos;
    private final List<Venta> ventas;

    public GestorFeria() {
        this.emprendedores = new ArrayList<>();
        this.productos = new ArrayList<>();
        this.ventas = new ArrayList<>();
    }

    public void registrarEmprendedor(Emprendedor emprendedor) {
        if (emprendedor == null || !emprendedor.esValido()) {
            System.out.println("Error: Emprendedor inválido o nulo.");
            return;
        }

        emprendedores.add(emprendedor);
        
        for (Producto p : emprendedor.getProductos()) {
            productos.add(p);
        }
        System.out.println("Emprendedor '" +  emprendedor.getNombre() + "' registrado.");
    }

    public void registrarVenta(String idVenta, String empId, String prodNombre, int cantidad, double precio, String fecha) {
        Producto productoEncontrado = buscarProducto(prodNombre, empId);

        if (productoEncontrado == null) {
            System.out.println("Producto no encontrado");
            return;
        }

        if (productoEncontrado.getStock() < cantidad) {
            System.out.println("Stock insuficiente");
            return;
        }

        Venta v = new Venta(idVenta, empId, prodNombre, cantidad, precio, fecha);
        ventas.add(v);
        productoEncontrado.disminuirStock(cantidad);

        System.out.println("Venta registrada. Nuevo stock: " + productoEncontrado.getStock());
    }

    private Producto buscarProducto(String nombre, String emprendedorId) {
        for (Producto p : productos) {
            if (p.getNombre().equals(nombre) && p.getEmprendedorId().equals(emprendedorId)) {
                return p;
            }
        }
        return null;
    }

    public List<Emprendedor> getEmprendedoresConStockBajo() {
        List<Emprendedor> resultado = new ArrayList<>();
        for (Emprendedor e : emprendedores) {
            if (tieneAlgunProductoConStockBajo(e)) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    private boolean tieneAlgunProductoConStockBajo(Emprendedor e) {
        for (Producto p : e.getProductos()) {
            if (p.tieneStockBajo()) {
                return true;
            }
        }
        return false;
    }

    public void procesarVentasPendientesYCobrar() {
        double totalRecaudado = 0;
        for (Venta v : ventas) {
            if (!v.isPagoRealizado()) {
                double monto = v.calcularTotalConDescuento();
                totalRecaudado += monto;
                v.setPagoRealizado(true);
                System.out.println("Cobrada venta " + v.getIdVenta() + " por $" + monto);
            }
        }
        System.out.println("Total recaudado: $" + totalRecaudado);
    }

    public List<Emprendedor> getEmprendedores() { return Collections.unmodifiableList(emprendedores); }
    public List<Producto> getProductos() { return Collections.unmodifiableList(productos); }
    public List<Venta> getVentas() { return Collections.unmodifiableList(ventas); }
}