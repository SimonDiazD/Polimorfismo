/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistematransportepublico;

/**
 *
 * @author Usuario
 */
public class Teleferico implements ISistemaTarifario {
    
    private static final double TARIFA_BASE = 1000.0;
    private static final double COSTO_POR_KM = 500.0;
    
    @Override
    public double calcularTarifa(double distancia) {
        // Tarifa variable: base + costo por kilómetro
        double tarifa = TARIFA_BASE + (COSTO_POR_KM * distancia);
        System.out.println("La tarifa del teleferico es: ");
        System.out.println(tarifa);
        return tarifa;
    }
    
    @Override
    public void mostrarRuta() {
        System.out.println("Ruta de conexion veredal (tarifa variable, base $1000 COP)");
    }
}
