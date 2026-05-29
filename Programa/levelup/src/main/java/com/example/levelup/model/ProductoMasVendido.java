package com.example.levelup.model;

public class ProductoMasVendido {

    private String nombreProducto;
    private int cantidadVendida;
    private double totalFacturado;

    public ProductoMasVendido(String nombreProducto, int cantidadVendida, double totalFacturado) {
        this.nombreProducto = nombreProducto;
        this.cantidadVendida = cantidadVendida;
        this.totalFacturado = totalFacturado;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public int getCantidadVendida() {
        return cantidadVendida;
    }

    public double getTotalFacturado() {
        return totalFacturado;
    }
}