
package plan_mejoramiento;

import java.util.Scanner;

public class Suma_de_Dos_Números {
    static Scanner sc = new Scanner (System.in);
    public static void suma1(){
    System.out.print ("Ingrese el primer número: ");
    int a = sc.nextInt();
        System.out.println("Ingresa el segundo númro: ");
        int b = sc.nextInt();
        System.out.println("La suma es: " + suma2 (a, b));
    }
    
    public static int suma2(int a, int b){
        return  a + b;
    }
    public static void main (String[] args){
        suma1();
    }  
}
