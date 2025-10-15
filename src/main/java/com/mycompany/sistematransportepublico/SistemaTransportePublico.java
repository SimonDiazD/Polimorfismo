/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistematransportepublico;

/**
 *
 * @author Usuario
 */
public class SistemaTransportePublico {

     public static void main(String[] args) {
        System.out.println(" SISTEMA DE TRANSPORTE PUBLICO MASIVO - COLOMBIA ");
       
        BusArticulado miBus = new BusArticulado();
        Teleferico miTeleferico = new Teleferico();
        
        // Procesar viaje en Bus Articulado
        System.out.println(" VIAJE 1: BUS ARTICULADO ");
        CentralControl.procesarViaje(miBus, 5);
        
        // Procesar viaje en Teleférico
        System.out.println(" VIAJE 2: TELEFERICO ");
        CentralControl.procesarViaje(miTeleferico, 2);
        
        System.out.println(" VIAJE 3: BUS ARTICULADO (DISTANCIA DIFERENTE) ");
        CentralControl.procesarViaje(miBus, 15);
        
        System.out.println(" VIAJE 4: TELEFERICO (DISTANCIA LARGA) ");
        CentralControl.procesarViaje(miTeleferico, 8);
    }
}
