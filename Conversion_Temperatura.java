
package plan_mejoramiento;

import java.util.Scanner;

public class Conversion_Temperatura {
    static Scanner sc = new Scanner(System.in);
    
    public static double convertirF(double celsius){
        return (celsius * 9/5) + 32;
    }
    
    public static void convertirP(){
        System.out.println("Ingrese grados Celsius: ");
        double c = sc.nextDouble();
        double resultado = convertirF(c);
        if (resultado % 1 ==0){
            System.out.println("Fahrenheit: " + (int) resultado);
        } else{
            System.out.println("Fahrenheit: " + resultado);
        }
    }
    public static void main(String [] args){
        convertirP();
    }
    
}
