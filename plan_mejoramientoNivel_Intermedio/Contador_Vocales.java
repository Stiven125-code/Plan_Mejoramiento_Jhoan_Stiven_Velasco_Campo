
package plan_mejoramiento.plan_mejoramientoNivel_Intermedio;

import java.util.Scanner;

public class Contador_Vocales {
    static Scanner sc = new Scanner(System.in);
    
    //Función
    public static int contarVocalesF(String frase) {
        frase = frase.toLowerCase();
        int contador = 0;
        
        for (int i = 0; i < frase.length(); i++) {
            char c = frase.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
            contador++;    
            }
        }
        return contador;
    }
    public static void contarVocalesP() {
        System.out.println("Ingrese una frase: ");
        String frase = sc.nextLine();
        
        System.out.println("Cantidad de vocales: " + contarVocalesF(frase));  
    }
    public static void main(String[] args) {
        contarVocalesP();
    }  
}
