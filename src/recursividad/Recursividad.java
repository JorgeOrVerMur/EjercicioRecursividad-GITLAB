/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package recursividad;

import java.util.Scanner;

/**
 *
 * @author Jorge Orlando Vera
 */
public class Recursividad {
 int x;
 int y;
    public static void main(String[] args) {
    FactorDescomposicion factorDescomposicion = new FactorDescomposicion();

    Scanner sc = new Scanner(System.in);
        System.out.println("A: ");
    int a = Integer.parseInt(sc.nextLine());   
        System.out.println("B: ");
    int b = Integer.parseInt(sc.nextLine());  
    
    System.out.println("La descomposicion: ");
    factorDescomposicion.Descomposicion(a, b);   
    } 
}
