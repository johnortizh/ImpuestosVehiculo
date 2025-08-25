package com.impuestos.modelo;

import java.time.Year;

public class Vehiculo {
    private String marca;
    private String modelo;
    private int anioFabricacion;
    private int cilindraje;
    private double avaluoComercial;
    private String tipoUso;
    private String categoria; 

    public Vehiculo(String marca, String modelo, int anioFabricacion, int cilindraje,
                    double avaluoComercial, String tipoUso, String categoria) {
        this.marca = marca;
        this.modelo = modelo;
        this.anioFabricacion = anioFabricacion;
        this.cilindraje = cilindraje;
        this.avaluoComercial = avaluoComercial;
        this.tipoUso = tipoUso;
        this.categoria = categoria;
    }

    public int calcularAntiguedad() {
        int anioActual = Year.now().getValue();
        return Math.max(0, anioActual - anioFabricacion);
    }

    // Getters
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public int getAnioFabricacion() { return anioFabricacion; }
    public int getCilindraje() { return cilindraje; }
    public double getAvaluoComercial() { return avaluoComercial; }
    public String getTipoUso() { return tipoUso; }
    public String getCategoria() { return categoria; }
}
