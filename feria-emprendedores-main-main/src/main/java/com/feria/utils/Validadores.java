package com.feria.utils;

import com.feria.modelos.Emprendedor;

public class Validadores {

    public static boolean validarPrecioStock(double precio, int stock) {
        return precio >= 0 && stock >= 0;
    }

    public static boolean validarEmprendedorCompleto(Emprendedor e) {
        if (e == null) return false;
        if (e.getEmail() == null || !e.getEmail().contains("@")) return false;
        if (e.getTelefono() == null || e.getTelefono().trim().isEmpty()) return false;
        if (e.getNombre() == null || e.getNombre().length() < 2) return false;
        if (e.getCategoria() == null) return false;
        return true;
    }

    public static boolean categoriaPermitida(String categoria) {
        String[] permitidas = {"comida", "artesania", "tecnologia", "ropa"};
        for (String c : permitidas) {
            if (c.equals(categoria)) return true;
        }
        return false;
    }
}