
package plan_mejoramiento;

import java.util.Scanner;

public class Contador_Dígitos {
    static Scanner sc = new Scanner (System.in);
    
    public static int contarDigitosF(int n){
        n = Math.abs(n);
        if (n == 0) return 1;
        int cont = 0;
        while (n > 0){
            cont++;
            n /= 10;
        }
        return cont;
    }
    public static void contarDigitosP(){
        System.out.println("Ingrese un numero: ");
        int n = sc.nextInt();
        System.out.println("Cantidad de dígitos: " + contarDigitosF(n));
    }
    public static void main(String[] args){
        contarDigitosP();
    }
}
