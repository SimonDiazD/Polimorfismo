/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistematransportepublico;

/**
 *
 * @author Usuario
 */

interface ISistemaTarifario {
    
    double calcularTarifa(double distancia); /*Calcula la tarifa según la distancia recorrida*/
    void mostrarRuta(); /*Muestra información sobre la ruta del vehículo*/
    
}
