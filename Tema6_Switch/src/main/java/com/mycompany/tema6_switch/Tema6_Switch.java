/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tema6_switch;

/**
 *
 * @author PILARES
 */
public class Tema6_Switch {

    public static void main(String[] args) {
        /*String curso="historia";
        switch (curso){
            case "Algebra":
                System.out.println("Te registraste al curso de Algebra");
                break;
            case "Biología":
                System.out.println("Te registraste al curso de Biología");
                break;
            case "Historia":
                System.out.println("Te registraste al curso de Historia");
                break;
            case "Teatro":
                System.out.println("Te registraste en el curso de Teatro");
                break;
            default:System.out.println("Curso no encontrado");
                
        }*/
        
        int numero=30;
        String size="";
        switch (numero){
            case 29:
                size="pequeña";
                break;
            case 42:
                size="mediana";
                break;
            case 44:
                size="grande";
                break;
            case 48:
                size="extra grande";
                break;
            default: size="Desconocida";
        }
        System.out.println("Tamaño: "+size);
    }
}
