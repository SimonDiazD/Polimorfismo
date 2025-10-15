/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistematransportepublico;
/**
 *
 * @author Usuario
 */
public class BusArticulado implements ISistemaTarifario {
    private static final double TARIFA_FIJA = 3910.0;
    
    @Override
    public double calcularTarifa(double distancia) {
        // La tarifa es fija, no depende de la distancia
        System.out.println("La tarifa del BusArticulado es: ");
        System.out.println(TARIFA_FIJA);
        return TARIFA_FIJA;
    }
    
    @Override
    public void mostrarRuta() {
        System.out.println("Ruta de Copacabana a Estacion Niquia (estandar de $3910 COP)");
    }
}

