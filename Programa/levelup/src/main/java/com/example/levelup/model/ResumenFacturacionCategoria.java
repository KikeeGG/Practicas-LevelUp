package com.example.levelup.model;

public class ResumenFacturacionCategoria {

    private String nombreCategoria;
    private double totalFacturado;

    public ResumenFacturacionCategoria(String nombreCategoria, double totalFacturado) {
        this.nombreCategoria = nombreCategoria;
        this.totalFacturado = totalFacturado;
    }

    public String getNombreCategoria() {
        return nombreCategoria;
    }

    public double getTotalFacturado() {
        return totalFacturado;
    }
}