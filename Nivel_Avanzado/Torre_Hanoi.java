
package plan_mejoramiento.Nivel_Avanzado;

import java.util.Scanner;

public class Torre_Hanoi {
    static Scanner sc = new Scanner(System.in);
    
    //Procedimiento
    public static void torresHanoiP() {
        System.out.println("Ingrese el numero de discos: ");
        int n = sc.nextInt();
        resolverHanoiF(n, 'A', 'C', 'B');
    }
    
    //Función
    public static void resolverHanoiF(int n, char origen, char destino, char auxiliar) {
        if (n == 1) {
            System.out.println("Mover disco 1 de "  +  origen +  " a "  +  destino);
            return;  
        }
        resolverHanoiF( n - 1, origen, auxiliar, destino);
        System.out.println("Mover disco "  + n +  " de " +  origen  +  " a "  +  destino);
        resolverHanoiF(n - 1, auxiliar, destino, origen);
    }
    public static void main(String[] args) {
        torresHanoiP();
    } 
} 
