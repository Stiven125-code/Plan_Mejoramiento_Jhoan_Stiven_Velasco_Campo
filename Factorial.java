
package plan_mejoramiento;

import java.util.Scanner;

public class Factorial {
    static Scanner sc = new Scanner (System.in);
    
    public static long factorialF(int n){
        long f = 1;
        for (int i = 1; i <= n; i++){
            f*=i;
        }
        return  f;
    } 
    
    public static void factorialP(){
        System.out.println("Ingrese un  numero: ");
        int n = sc.nextInt();
        System.out.println("Factorial = " + factorialF(n));
    }
    public static void main(String[] args){
        factorialP();
    }
}
    

