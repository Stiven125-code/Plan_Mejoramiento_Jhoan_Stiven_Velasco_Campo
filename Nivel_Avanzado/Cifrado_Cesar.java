
package plan_mejoramiento.Nivel_Avanzado;

import java.util.Scanner;

public class Cifrado_Cesar {
    static Scanner sc = new Scanner(System.in);
    
    //Procedimiento
    public static void cifradoP() {
        System.out.println("Texto a cifrar: ");
        String texto = sc.nextLine();
        
        System.out.println("Clave (numero");
        int clave = sc.nextInt();
        
        System.out.println("Texto cifrado: " + cifradoF(texto, clave));  
    }
    //Funcion
    public static  String cifradoF(String texto, int clave) {
        
        StringBuilder resultado =new StringBuilder();
        
        for (char c : texto.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                c = (char) ((c - base + clave)% 26 + base);
            }
            resultado.append(c);
        }
        return resultado.toString();
    }
    public static void main(String[] args) {
        cifradoP();
    } 
}
