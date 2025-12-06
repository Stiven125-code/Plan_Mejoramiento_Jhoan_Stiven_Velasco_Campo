
package plan_mejoramiento.plan_mejoramientoNivel_Intermedio;

import java.util.Scanner;

public class Numeros_Primos {
    static Scanner sc = new Scanner (System.in);
    
    //función
    public static boolean  esPrimoF(int n) {
    if (n <= 1) return false;
    
    for (int i = 2; i <= Math.sqrt(n); i++) {
         if (n % i == 0) return false;
    }
    
    return true;
}

//Funcón: genera lista de primos
public static String listaPrimosF(int n) {
   String lista = "";
   for (int i = 2; i <= n; i++) {
        if (esPrimoF(i)) lista += i + "";
   }
   return lista;
}

//Procedimiento
public static void primosP(){
    System.out.println("Ingrse N: ");
    int n = sc.nextInt();

    System.out.println("Primos hasta "+ n + ":");
    System.out.println(listaPrimosF(n)); 
}
public static void main(String[] args) {
    primosP();

}
}
