
package plan_mejoramiento.plan_mejoramientoNivel_Intermedio;

import java.util.Scanner;

public class Promedio_N {
    static Scanner sc = new Scanner (System.in);
    
    //Función
    public static double promedioF(double [] nums) {
        double suma = 0;
        
        for (double x : nums) suma += x;
        
        return  suma / nums.length;
    }
    
    //Procedimiento
    public static void promedioP() {
        System.out.println("¿Cuántos números ingresará? ");
        int n = sc.nextInt();
        
        double[] nums = new double[n];
        
        System.out.println("Digite los números: ");
        for (int i = 0; i < n; i++) nums[i] = sc.nextDouble();
        
        System.out.println("Promedio = " + promedioF(nums));
    }
    public static void main(String[] args) {
        promedioP();
    }  
}
