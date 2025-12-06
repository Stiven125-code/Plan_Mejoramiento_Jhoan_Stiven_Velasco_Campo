
package plan_mejoramiento.plan_mejoramientoNivel_Intermedio;

import java.util.Scanner;

public class Tabla_Multiplicar {
    static Scanner sc = new Scanner(System.in);
    
    //Función
    public static String tablaF(int n) {
        String texto = "";
        for (int i= 1; i <= 10; i++) {
        texto += n + "x" + i + "=" + (n * i) + "\n";    
        }
        return texto;
    }
    
    //Procedimiento
    public static void tablaP() {
        System.out.println("Ingrese un número: ");
        int n = sc.nextInt();
        
        System.out.println(tablaF(n));
    }
    public static void main(String[] args) {
        tablaP();
    }    
}
