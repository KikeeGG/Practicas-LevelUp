package com.example.levelup.model;

public class ResumenFacturacionCliente {

    private String nombreCliente;
    private double totalFacturado;

    public ResumenFacturacionCliente(String nombreCliente, double totalFacturado) {
        this.nombreCliente = nombreCliente;
        this.totalFacturado = totalFacturado;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public double getTotalFacturado() {
        return totalFacturado;
    }
}