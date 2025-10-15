/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistematransportepublico;

/**
 *
 * @author Usuario
 */
public class CentralControl {

    public static void procesarViaje(ISistemaTarifario vehiculo, double km) {
        System.out.println("PROCESANDO VIAJE...");
        // Mostrar información de la ruta
        vehiculo.mostrarRuta();
        // Calcular y mostrar la tarifa
        double tarifa = vehiculo.calcularTarifa(km);
        System.out.printf("Distancia recorrida: ");
        System.out.println(km);
        System.out.printf("Tarifa a cobrar: ");
        System.out.println(tarifa);
    }
    
}

