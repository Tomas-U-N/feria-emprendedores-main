package com.feria.modelos;

public class Venta {

    private String idVenta;
    private String emprendedorId;
    private String productoNombre;
    private int cantidad;
    private double precioUnitario;
    private String fecha;
    private boolean pagoRealizado;

    public Venta(String idVenta, String emprendedorId, String productoNombre, int cantidad, double precioUnitario, String fecha) {
        this.idVenta = idVenta;
        this.emprendedorId = emprendedorId;
        this.productoNombre = productoNombre;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.fecha = fecha;
        this.pagoRealizado = false;
    }

    public double calcularTotalConDescuento() {
        double total = cantidad * precioUnitario;
        if (cantidad > 10) {
            total *= 0.9;
        }
        if (total > 5000) {
            total *= 0.95;
        }
        return total;
    }

    // Getters y Setters
    public String getIdVenta() { return idVenta; }
    public String getEmprendedorId() { return emprendedorId; }
    public String getProductoNombre() { return productoNombre; }
    public int getCantidad() { return cantidad; }
    public double getPrecioUnitario() { return precioUnitario; }
    public String getFecha() { return fecha; }
    public boolean isPagoRealizado() { return pagoRealizado; }
    public void setPagoRealizado(boolean pagoRealizado) { this.pagoRealizado = pagoRealizado; }
}