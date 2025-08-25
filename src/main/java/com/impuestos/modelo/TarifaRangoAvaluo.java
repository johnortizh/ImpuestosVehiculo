package com.impuestos.modelo;

public class TarifaRangoAvaluo {
    private double desdeIncluido;
    private double hastaIncluido;
    private double porcentaje;

    public TarifaRangoAvaluo(double desdeIncluido, double hastaIncluido, double porcentaje) {
        this.desdeIncluido = desdeIncluido;
        this.hastaIncluido = hastaIncluido;
        this.porcentaje = porcentaje;
    }

    public boolean aplica(double avaluo) {
        return avaluo >= desdeIncluido && avaluo <= hastaIncluido;
    }

    public double getPorcentaje() {
        return porcentaje;
    }
}
