
package plan_mejoramiento.plan_mejoramientoNivel_Intermedio;

import java.util.Scanner;

public class Ordenamiento_Burbuja {
    static Scanner sc = new Scanner (System.in);
    
    //Función
    public static int [] burbujaF(int [] arr){
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
    }
    
    //Procedimiento
    public static void burbujaP() {
        System.out.println("Ingrese cantidad de números: ");
        int n = sc.nextInt();
        
        int[] arr = new int[n];
        
        System.out.println("Ingrese los números: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        int[] ordenado = burbujaF(arr);
        System.out.println("Arreglo ordenado: ");
        for (int x : ordenado) System.out.print(x + "");
    }
    public static void main(String[] args) {
        burbujaP();
    }  
}
