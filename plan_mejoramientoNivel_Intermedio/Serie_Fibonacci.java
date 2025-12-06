
package plan_mejoramiento.plan_mejoramientoNivel_Intermedio;

import java.util.Scanner;

public class Serie_Fibonacci {
    
    static Scanner sc = new Scanner(System.in);
    
    //Función
     public static String fibonacciF(int n){
         int a = 0, b = 1;
         String serie = "";
         
         for (int i= 0; i < n; i++) {
             serie += a + "";
             int temp = a + b;
             a = b;
             b = temp;
         }
         
         return serie;
     }
     
     //Procedimiento
     public static void fibonacciP(){
         System.out.println("Ingrese N: ");
         int n = sc.nextInt();
         
         System.out.println("Serie Fibonacci: ");
         System.out.println(fibonacciF(n));
     }
     public static void main(String[] args) {
         fibonacciP();
    }
         
}

     
     

         
         


