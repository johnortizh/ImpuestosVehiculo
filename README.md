
# **Calculadora de Impuestos para Vehículos** 🚗💰

## **Descripción**
Este proyecto es una aplicación de escritorio desarrollada en **Java** con **NetBeans**, diseñada para facilitar la **gestión y el cálculo de impuestos de vehículos**.  
Implementa el patrón **MVC (Modelo-Vista-Controlador)** para garantizar una arquitectura organizada, modular y fácil de mantener.

---

## **Características principales**
- Cálculo automático del impuesto según el **avalúo** del vehículo.
- Administración de tarifas y rangos definidos.
- Interfaz gráfica sencilla e intuitiva.
- Separación clara de responsabilidades mediante **MVC**:
  - **Modelo:** Manejo de datos, reglas de negocio y cálculo de impuestos.
  - **Vista:** Interfaz gráfica para la interacción con el usuario.
  - **Controlador:** Conecta la lógica del modelo con la vista.

---

## **Estructura del proyecto**
```bash
src/
└── com/impuestos/
    ├── modelo/
    │   ├── Vehiculo.java
    │   ├── TarifaRangoAvalúo.java
    │   ├── TablaTarifas.java
    │   ├── ResultadoImpuesto.java
    │   └── CalculadoraImpuestos.java
    ├── controlador/
    │   └── ControladorImpuestos.java
    └── vista/
        ├── VentanaPrincipal.java
        └── Aplicacion.java
