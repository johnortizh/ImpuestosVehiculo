package com.impuestos.modelo;

import java.util.ArrayList;
import java.util.List;

public class TablaTarifas {
    private final List<TarifaRangoAvaluo> rangos = new ArrayList<>();

    private double factorUsoPublico = 1.20;
    private double factorCategoriaAutomovil = 1.00;
    private double factorCategoriaCamioneta = 1.05;

    public TablaTarifas(List<TarifaRangoAvaluo> rangos) {
        this.rangos.addAll(rangos);
    }

    public static TablaTarifas crearPorDefecto() {
        List<TarifaRangoAvaluo> r = new ArrayList<>();
        r.add(new TarifaRangoAvaluo(0, 50_000_000, 0.015));
        r.add(new TarifaRangoAvaluo(50_000_000.01, 120_000_000, 0.025));
        r.add(new TarifaRangoAvaluo(120_000_000.01, Double.MAX_VALUE, 0.035));
        return new TablaTarifas(r);
    }

    public double obtenerPorcentajePorAvaluo(double avaluo) {
        return rangos.stream()
                .filter(r -> r.aplica(avaluo))
                .findFirst()
                .map(TarifaRangoAvaluo::getPorcentaje)
                .orElse(0.0);
    }

    public double obtenerFactorPorUso(String tipoUso) {
        if (tipoUso == null) return 1.0;
        return "Público".equalsIgnoreCase(tipoUso) ? factorUsoPublico : 1.0;
    }

    public double obtenerFactorPorCategoria(String categoria) {
        if (categoria == null) return 1.0;
        if ("Camioneta".equalsIgnoreCase(categoria)) return factorCategoriaCamioneta;
        return factorCategoriaAutomovil;
    }


    public double obtenerFactorPorAntiguedad(int anios) {
        if (anios >= 20) return 0.80;
        if (anios >= 10) return 0.90;
        return 1.00;
    }

    public void setFactorUsoPublico(double factorUsoPublico) { this.factorUsoPublico = factorUsoPublico; }
    public void setFactorCategoriaAutomovil(double f) { this.factorCategoriaAutomovil = f; }
    public void setFactorCategoriaCamioneta(double f) { this.factorCategoriaCamioneta = f; }
}
