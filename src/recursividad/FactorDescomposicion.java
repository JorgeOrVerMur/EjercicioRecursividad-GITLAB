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
public class FactorDescomposicion {
    
    int a;
    int b;
    int c;    
    
    int i=0;

    public int getA() {
        return a;
    }

    public void setA(int a) {
        this.a = a;
    }

    public int getB() {
        return b;
    }

    public void setB(int b) {
        this.b = b;
    }

    public int getC() {
        return c;
    }

    public void setC(int c) {
        this.c = c;
    }
    
/*
    X=7 Y=3
    6+1
    5+1+1
    4+1+1+1
    */
    
    
public void Descomposicion(int d, int e){
    int x=0;
    i=i+1;
    

        if(e== 0){
            //System.out.println("X "+ d);
        }else
        {        
            System.out.print(" "+ (d-1));
            //System.out.println("I "+ i);
            while(x<i) {
                x=x+1;
              System.out.print("+1");  
            }
            System.out.println("\n");
            
            
            System.out.println("A "+d+" B "+e);
            Descomposicion(d-1,e-1);

        }
        
}


    public void Imprimir(int x){
        if(x<= 5){
            System.out.println(x + " ");
            Imprimir(x + 1);
        }
    }

public int Suma(int a, int b){

    
    if (b==0){ /* condici´on de parada */
    c=a;
    
    }else {
    Suma(a,b-1);
    c=c+1;
    }
    return c;
}



}