package com.impuestos.controlador;

import com.impuestos.modelo.*;
import com.impuestos.vista.VentanaPrincipal;

import javax.swing.*;

public class ControladorImpuestos {

    private final VentanaPrincipal vista;
    private final CalculadoraImpuestos calculadora;
    private final TablaTarifas tablaTarifas;

    public ControladorImpuestos(VentanaPrincipal vista,
            CalculadoraImpuestos calculadora,
            TablaTarifas tablaTarifas) {
        this.vista = vista;
        this.calculadora = calculadora;
        this.tablaTarifas = tablaTarifas;
    }

    public void procesarCalculo() {
        try {
            String marca = vista.getCampoMarca().getText().trim();
            String modelo = vista.getCampoModelo().getText().trim();
            int anio = Integer.parseInt(vista.getCampoAnio().getText().trim());
            int cilindraje = Integer.parseInt(vista.getCampoCilindraje().getText().trim());
            double avaluo = Double.parseDouble(vista.getCampoAvaluo().getText().trim());
            String tipoUso = (String) vista.getComboUso().getSelectedItem();
            String categoria = (String) vista.getComboCategoria().getSelectedItem();

            if (marca.isEmpty() || modelo.isEmpty()) {
                throw new IllegalArgumentException("Marca y modelo son obligatorios.");
            }
            if (anio < 1900) {
                throw new IllegalArgumentException("Año de fabricación no válido.");
            }
            if (cilindraje <= 0 || avaluo <= 0) {
                throw new IllegalArgumentException("Cilindraje y avalúo deben ser positivos.");
            }

            Vehiculo vehiculo = new Vehiculo(marca, modelo, anio, cilindraje, avaluo, tipoUso, categoria);
            ResultadoImpuesto resultado = calculadora.calcular(vehiculo, tablaTarifas);
            vista.getAreaResultado().setText(resultado.comoTextoDetallado());

        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(vista, "Verifica que año, cilindraje y avalúo sean numéricos.",
                    "Datos inválidos", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException iae) {
            JOptionPane.showMessageDialog(vista, iae.getMessage(),
                    "Validación", JOptionPane.WARNING_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Ocurrió un error: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void limpiarFormulario() {
        vista.getCampoMarca().setText("");
        vista.getCampoModelo().setText("");
        vista.getCampoAnio().setText("");
        vista.getCampoCilindraje().setText("");
        vista.getCampoAvaluo().setText("");
        vista.getComboUso().setSelectedIndex(0);
        vista.getComboCategoria().setSelectedIndex(0);
        vista.getAreaResultado().setText("");
    }
}
