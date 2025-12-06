//Hola Mundo Personalizado
package plan_mejoramiento;

import java.util.Scanner;

public class Plan_Mejoramiento {
    static Scanner sc = new Scanner(System.in);

    // PROCEDIMIENTO
    // Lee el nombre y muestra el saludo
    public static void holaPersonalizado() {
        System.out.print("Ingresa tu nombre: ");
        String nombre = sc.nextLine();
        System.out.println(holaPersonalizadoF(nombre)); // llama a la función
    }

    //FUNCIÓN 
    // Recibe el nombre y retorna el mensaje
    public static String holaPersonalizadoF(String nombre) {
        return "¡Hola, " + nombre + "!\nBienvenido";
    }

   
    public static void main(String[] args) {
        holaPersonalizado();   // llamar el procedimiento
    }
}


    
    
 
  
        
    

