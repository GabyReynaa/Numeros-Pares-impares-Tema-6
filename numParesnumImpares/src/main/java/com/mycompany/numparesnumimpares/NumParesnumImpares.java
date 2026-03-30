/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.numparesnumimpares;

/**
 *
 * @author PILARES
 */
public class NumParesnumImpares {
    //Programa para números pares

    public static void main(String[] args) {
        int n=20;
        int i=1;
        
       //Números pares
        while(i<=n){
            if(i%2==0){//1%20==0 me sirve para saber cuando un número es par
            System.out.println("i="+i);
            
            }
            i++;
        }
         //Números Impares
         i=1;
         System.out.println("Números impares: ");
         while (i<=n){
             if(i%2==1){//1%2==1 nos ayuda para saber cuando son los numeros impares
                 System.out.println("i="+i);
             }
             i++;
         }
         //Serie de Fobonacci
         
         n=10;
         int primerTermino=0, segundoTermino=1;
         for (int j=1;j<=n;j++){
             System.out.println(primerTermino+", ");
             //calcula el siguiente termino
             int siguienteTermino=primerTermino+segundoTermino;
             primerTermino=segundoTermino;
             segundoTermino=siguienteTermino;
         }
    }
   
}
