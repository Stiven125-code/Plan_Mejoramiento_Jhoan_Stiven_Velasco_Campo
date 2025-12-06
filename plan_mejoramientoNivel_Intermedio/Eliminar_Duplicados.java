
package plan_mejoramiento.plan_mejoramientoNivel_Intermedio;

import java.util.Scanner;


public class Eliminar_Duplicados {
    static Scanner sc = new Scanner(System.in);
    
    //Función 
    public static int [] eliminarDuplicadosF(int [] arr) {
        int[] temp = new int[arr.length];
        int contador = 0;
        
        for (int i = 0; i < arr.length; i++) {
            boolean repetido = false;
            
            for (int j = 0; j < contador; j++) {
                if (arr[i] == temp[j]) {
                    repetido = true;
                    break;
                }
            }
            if (!repetido){
                temp[contador] = arr[i];
                contador++;
            }
        }
        int[] resultado = new int[contador];
        for (int i = 0; i < contador; i++) {
            resultado[i] = temp[i];
        }
        return resultado;
    }
    
    //Procedimiento
    public static void eliminarDuplicadosP() {
        System.out.println("Cantidad de elemtos: ");
        int n = sc.nextInt();
        
        int[] arr = new int[n];
        System.out.println("Ingrese los números: ");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        
        int[] sinDuplicados = eliminarDuplicadosF(arr);
        
        System.out.println("Arreglo sin duplicados: ");
        for (int x : sinDuplicados) System.out.print(x + " ");
    }
    public static void main(String[] args) {
        eliminarDuplicadosP();
    } 
}
