package com.impuestos.modelo;

public class CalculadoraImpuestos {

    public ResultadoImpuesto calcular(Vehiculo vehiculo, TablaTarifas tabla) {
        double base = vehiculo.getAvaluoComercial();

        double porcentajeBase = tabla.obtenerPorcentajePorAvaluo(base);
        double impuestoBase = base * porcentajeBase;

        double factorUso = tabla.obtenerFactorPorUso(vehiculo.getTipoUso());
        double factorAntiguedad = tabla.obtenerFactorPorAntiguedad(vehiculo.calcularAntiguedad());
        double factorCategoria = tabla.obtenerFactorPorCategoria(vehiculo.getCategoria());

        double impuestoTrasUso = impuestoBase * factorUso;
        double recargoUso = impuestoTrasUso - impuestoBase;

        double impuestoTrasAntig = impuestoTrasUso * factorAntiguedad;
        double ajusteAntiguedad = impuestoTrasAntig - impuestoTrasUso; 

        double impuestoTrasCategoria = impuestoTrasAntig * factorCategoria;
        double ajusteCategoria = impuestoTrasCategoria - impuestoTrasAntig;

        double total = impuestoTrasCategoria;

        return new ResultadoImpuesto(
                base, porcentajeBase, impuestoBase,
                recargoUso, ajusteAntiguedad, ajusteCategoria, total
        );
    }
}
