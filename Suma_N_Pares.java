
package plan_mejoramiento;

import java.util.Scanner;

public class Suma_N_Pares {
    static Scanner sc = new Scanner (System.in);
    //FUNCIÓN
    public static int sumaParesF(int n){
        int suma = 0;
        for (int i = 2; i<= n; i+= 2){
            suma += i;
        }
        return suma;
    }
    //PROCEDIMIENTO
    public static void sumaParesP(){
        System.out.println("Ingrese hasta que numero quiere sumar los pares: ");
        int n = sc.nextInt();
        System.out.println("Suma de pares = "+ sumaParesF(n));
    }
    public static void main(String[] args) {
        sumaParesP();
    }
}
