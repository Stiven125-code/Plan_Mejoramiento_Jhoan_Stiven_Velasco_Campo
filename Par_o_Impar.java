
package plan_mejoramiento;

import java.util.Scanner;

public class Par_o_Impar {
    static Scanner sc = new Scanner(System.in);
    
    public static void parImpar1(){
        System.out.println("Ingrese un número: ");
        int n = sc.nextInt();
        System.out.println(parImpar2(n));
    }
    public static String parImpar2(int n){
        return (n % 2 == 0) ? "Es par" : "Es impar"; 
    }
    public static void main (String[] args){
        parImpar1();
    }
}

