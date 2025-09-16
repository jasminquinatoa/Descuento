/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.descuento;

/**
 *
 * @author PC
 */
public class Descuento {

    public static void main(String[] args) {
         
        System.out.println(calcularDescuento(120, 40));  // Descuento 40%
        System.out.println(calcularDescuento(800, 5));   // Descuento 5%
        System.out.println(calcularDescuento(72.50, 8)); // Descuento 8%
    }

    static public double calcularDescuento(double valorCompra, double porcentajeDescuento) {
        double valorDescuento = valorCompra * porcentajeDescuento / 100;
        double valorFinal = valorCompra - valorDescuento;
        return valorFinal;
    }
}
    

