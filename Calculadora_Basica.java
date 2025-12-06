
package plan_mejoramiento;

import java.util.Scanner;

public class Calculadora_Basica {
    static Scanner sc = new Scanner(System.in);
    
    public static double calculadoraF(double n1, double n2, char operador){
        switch (operador){
            case '+' -> {
                return n1 + n2;
            }
            case '-' -> {
                return n1 - n2;
            }
            case '*' -> {
                return n1 * n2;
            }
            case '/' -> {
                if (n2 == 0){
                    System.out.println("No se puede dividir entre 0.");
                    return 0;
                }
                return  n1 / n2;
            }
                default -> {
                    System.out.println("operador invalido.");
                    return 0;
            }
        }   
    }
    public static void calculadoraP(){
        System.out.println("Ingrese el primer número: ");
        double n1 = sc.nextDouble();
        
        System.out.println("Ingrese el segundo número: ");
        double n2 = sc.nextDouble();
        
        System.out.println("Ingrese la operación (+, -, *, /): ");
        char operador = sc.next().charAt(0);
        
        double resultado = calculadoraF(n1, n2, operador);
        if (resultado % 1 ==0){
            System.out.println("Resultado:" + (int)resultado);
        } else {
            System.out.println("Resultado: " + resultado);
        }
    }
    public static void main(String[] args){
        calculadoraP();
    }  
}
