
package plan_mejoramiento.plan_mejoramientoNivel_Intermedio;

import java.util.Scanner;

public class Inversión_Cadena {
    static Scanner sc = new Scanner(System.in);
    
    //Función 
    public static String invertirCadenaF(String texto) {
        String invertida = "";
        
        for (int i = texto.length() - 1; i >= 0; i--) {
            invertida += texto.charAt(i);
        }
        return invertida;
    }
    
    //Procedimiento
    public static void invertirCadenaP() {
        System.out.println("Ingrese un texto: ");
        String texto = sc.nextLine();
        
        System.out.println("Invertida: " + invertirCadenaF(texto));
    }
    public static void main(String[] args) {
        invertirCadenaP();
    }  
}
