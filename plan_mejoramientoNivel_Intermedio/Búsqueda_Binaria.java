
package plan_mejoramiento.plan_mejoramientoNivel_Intermedio;

import java.util.Scanner;

public class Búsqueda_Binaria {
    static Scanner sc = new Scanner(System.in);
    
    //Función
    public static int busquedaBinariaF(int [] arr, int objetivo) {
        int inicio = 0, fin = arr.length - 1;
        
        while (inicio <= fin) {
            int mid = (inicio + fin) / 2;
            
            if (arr[mid] == objetivo) return mid;
            else if (arr[mid] < objetivo) inicio = mid + 1;
            else fin = mid - 1;
        }
        return -1; 
    }

    public Búsqueda_Binaria() {
    }
    
    //Procedimiento
    public static void busquedaBinariaP() {
        System.out.println("Cantidad de elementos: ");
        int n = sc.nextInt();
        
        int[] arr = new int[n];
        System.out.println("Ingrese el arreglo ORDENADO: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Elemento a buscar: ");
        int objetivo = sc.nextInt();
        
        int pos = busquedaBinariaF(arr, objetivo);
        if (pos == -1)
            System.out.println("No encontrado.");
        else
            System.out.println("Encontrado en la posición: " + pos);
    }
    public static void main(String[] args) {
        busquedaBinariaP();
    }   
}
