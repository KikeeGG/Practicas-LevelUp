package com.example.levelup.model;

public class ResumenProductoCategoria {

    private String nombre;
    private String tipoProducto;
    private double precio;
    private int stock;
    private String compania;
    private String categoria;
    private double totalRecaudadoCategoria;

    public ResumenProductoCategoria(String nombre, String tipoProducto, double precio,
                                    int stock, String compania, String categoria,
                                    double totalRecaudadoCategoria) {
        this.nombre = nombre;
        this.tipoProducto = tipoProducto;
        this.precio = precio;
        this.stock = stock;
        this.compania = compania;
        this.categoria = categoria;
        this.totalRecaudadoCategoria = totalRecaudadoCategoria;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipoProducto() {
        return tipoProducto;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public String getCompania() {
        return compania;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getTotalRecaudadoCategoria() {
        return totalRecaudadoCategoria;
    }
}