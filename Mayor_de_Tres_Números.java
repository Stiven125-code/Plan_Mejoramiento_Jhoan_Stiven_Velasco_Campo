package plan_mejoramiento;

import java.util.Scanner;
public class Mayor_de_Tres_Números {
    static Scanner sc = new Scanner (System.in);
    
    public static void mayorP(){
        System.out.println("Num 1: ");
        int a = sc.nextInt();
        System.out.println("Num 2: ");
        int b = sc.nextInt();
        System.out.println("Num 3: ");
        int c = sc.nextInt();
        System.out.println("El mayor es: " + mayorF(a, b, c));
    }
    public static int mayorF(int a, int b, int c){
        return Math.max(a, Math.max(a, c));
    }
    
    public static void main (String[] args){
        mayorP();
    }
}
