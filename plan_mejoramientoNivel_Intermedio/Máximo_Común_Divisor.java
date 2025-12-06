
package plan_mejoramiento.plan_mejoramientoNivel_Intermedio;

import java.util.Scanner;

public class Máximo_Común_Divisor {
    static Scanner sc = new Scanner(System.in);
    
    public static int mcdF(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    
    //Procedimiento
    public static void mcdP() {
        System.out.println("Ingrese número 1: ");
        int a = sc.nextInt();
        
        System.out.println("Ingrese número 2: ");
        int b = sc.nextInt();
        
        System.out.println("MCD = " + mcdF(a, b));
    }
    public static void main(String[] args) {
        mcdP();
    }
}
