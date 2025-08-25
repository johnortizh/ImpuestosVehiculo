package com.impuestos.vista;

import com.impuestos.controlador.ControladorImpuestos;
import com.impuestos.modelo.CalculadoraImpuestos;
import com.impuestos.modelo.TablaTarifas;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {
    private JTextField campoMarca;
    private JTextField campoModelo;
    private JTextField campoAnio;
    private JTextField campoCilindraje;
    private JTextField campoAvaluo;
    private JComboBox<String> comboUso;
    private JComboBox<String> comboCategoria;
    private JTextArea areaResultado;

    private JButton botonCalcular;
    private JButton botonLimpiar;

    private ControladorImpuestos controlador;

    public VentanaPrincipal() {
        setTitle("Cálculo de Impuestos de Vehículo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650, 520);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        inicializarComponentes();
        armarDiseno();

        controlador = new ControladorImpuestos(
                this, new CalculadoraImpuestos(), TablaTarifas.crearPorDefecto()
        );

        botonCalcular.addActionListener(e -> controlador.procesarCalculo());
        botonLimpiar.addActionListener(e -> controlador.limpiarFormulario());
    }

    private void inicializarComponentes() {
        campoMarca = new JTextField();
        campoModelo = new JTextField();
        campoAnio = new JTextField();
        campoCilindraje = new JTextField();
        campoAvaluo = new JTextField();

        comboUso = new JComboBox<>(new String[]{"Particular", "Público"});
        comboCategoria = new JComboBox<>(new String[]{"Automóvil", "Camioneta"});

        areaResultado = new JTextArea(10, 40);
        areaResultado.setEditable(false);
        areaResultado.setFont(new Font("Monospaced", Font.PLAIN, 13));

        botonCalcular = new JButton("Calcular");
        botonLimpiar = new JButton("Limpiar");
    }

    private void armarDiseno() {
        JPanel panelFormulario = new JPanel(new GridLayout(0, 2, 8, 8));
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        panelFormulario.add(new JLabel("Marca:"));
        panelFormulario.add(campoMarca);

        panelFormulario.add(new JLabel("Modelo:"));
        panelFormulario.add(campoModelo);

        panelFormulario.add(new JLabel("Año de fabricación:"));
        panelFormulario.add(campoAnio);

        panelFormulario.add(new JLabel("Cilindraje (cc):"));
        panelFormulario.add(campoCilindraje);

        panelFormulario.add(new JLabel("Avalúo comercial (COP):"));
        panelFormulario.add(campoAvaluo);

        panelFormulario.add(new JLabel("Tipo de uso:"));
        panelFormulario.add(comboUso);

        panelFormulario.add(new JLabel("Categoría:"));
        panelFormulario.add(comboCategoria);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBotones.add(botonLimpiar);
        panelBotones.add(botonCalcular);

        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.add(panelFormulario, BorderLayout.CENTER);
        panelSuperior.add(panelBotones, BorderLayout.SOUTH);

        JScrollPane scroll = new JScrollPane(areaResultado);
        scroll.setBorder(BorderFactory.createTitledBorder("Resultado de la liquidación"));

        add(panelSuperior, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
    }

    public JTextField getCampoMarca() { return campoMarca; }
    public JTextField getCampoModelo() { return campoModelo; }
    public JTextField getCampoAnio() { return campoAnio; }
    public JTextField getCampoCilindraje() { return campoCilindraje; }
    public JTextField getCampoAvaluo() { return campoAvaluo; }
    public JComboBox<String> getComboUso() { return comboUso; }
    public JComboBox<String> getComboCategoria() { return comboCategoria; }
    public JTextArea getAreaResultado() { return areaResultado; }
}
