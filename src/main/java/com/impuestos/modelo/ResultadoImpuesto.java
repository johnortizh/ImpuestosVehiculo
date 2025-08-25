package com.impuestos.modelo;

import java.text.NumberFormat;
import java.util.Locale;

public class ResultadoImpuesto {
    private double baseGravable;
    private double porcentajeBase;
    private double impuestoBase;
    private double recargoUso;      
    private double ajusteAntiguedad;
    private double ajusteCategoria; 
    private double total;

    public ResultadoImpuesto(double baseGravable, double porcentajeBase, double impuestoBase,
                             double recargoUso, double ajusteAntiguedad, double ajusteCategoria, double total) {
        this.baseGravable = baseGravable;
        this.porcentajeBase = porcentajeBase;
        this.impuestoBase = impuestoBase;
        this.recargoUso = recargoUso;
        this.ajusteAntiguedad = ajusteAntiguedad;
        this.ajusteCategoria = ajusteCategoria;
        this.total = total;
    }

    public String formatearCOP(double valor) {
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("es", "CO"));
        return nf.format(valor);
    }

    public String comoTextoDetallado() {
        StringBuilder sb = new StringBuilder();
        sb.append("Base gravable (avalúo): ").append(formatearCOP(baseGravable)).append("\n");
        sb.append("Porcentaje base aplicado: ").append(String.format("%.2f", porcentajeBase * 100)).append(" %\n");
        sb.append("Impuesto base: ").append(formatearCOP(impuestoBase)).append("\n");
        sb.append("Ajuste por uso: ").append(formatearCOP(recargoUso)).append("\n");
        sb.append("Ajuste por antigüedad: ").append(formatearCOP(ajusteAntiguedad)).append("\n");
        sb.append("Ajuste por categoría: ").append(formatearCOP(ajusteCategoria)).append("\n");
        sb.append("----------------------------------------\n");
        sb.append("TOTAL A PAGAR: ").append(formatearCOP(total)).append("\n");
        return sb.toString();
    }

    public double getTotal() { return total; }
}
