package com.feria.servicios;

import com.feria.modelos.*;

public class Reportes {

    public String generarReportePorCategoria(GestorFeria gestor, String categoria) {
        StringBuilder reporte = new StringBuilder("=== REPORTE DE EMPRENDEDORES - CATEGORÍA: " + categoria + " ===\n");
        for (Emprendedor emprendedor : gestor.getEmprendedores()) {
            if (emprendedor.getCategoria().equals(categoria)) {
                reporte.append(construirInfoEmprendedor(emprendedor));
                reporte.append("---\n");
            }
        }
        return reporte.toString();
    }

    public double calcularVentasTotales(GestorFeria gestor) {
        double totalFacturado = 0;
        for (Venta venta : gestor.getVentas()) {
            totalFacturado += venta.calcularTotalConDescuento();
        }
        return totalFacturado;
    }

    public void imprimirResumenEjecutivo(GestorFeria gestor) {
        System.out.println("========== RESUMEN EJECUTIVO ==========");
        System.out.println("Total emprendedores: " + gestor.getEmprendedores().size());
        System.out.println("Total productos: " + gestor.getProductos().size());
        System.out.println("Total ventas: " + gestor.getVentas().size());
        System.out.println("Total facturado: $" + calcularVentasTotales(gestor));
        System.out.println("Emprendedores con stock bajo: " + gestor.getEmprendedoresConStockBajo().size());
        System.out.println("=======================================");
    }

    private String construirInfoEmprendedor(Emprendedor emprendedor) {
        StringBuilder info = new StringBuilder("Emprendedor: " + emprendedor.getNombre() + "\n");
        info.append("ID: ").append(emprendedor.getIdEmprendedor()).append("\n");
        info.append("Contacto: ").append(emprendedor.getTelefono()).append(" | ").append(emprendedor.getEmail()).append("\n");
        info.append("Categoría: ").append(emprendedor.getCategoria()).append("\n");

        if (!emprendedor.esValido()) {
            info.append("⚠️ REVISAR DATOS DE REGISTRACIÓN: CONTIENE ERRORES O CAMPOS INCOMPLETOS\n");
        }

        info.append("Productos:\n");
        for (Producto producto : emprendedor.getProductos()) {
            info.append("  - ").append(producto.getNombre()).append(" ($").append(producto.getPrecio()).append(")\n");
        }
        return info.toString();
    }
}