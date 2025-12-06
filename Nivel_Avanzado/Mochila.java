
package plan_mejoramiento.Nivel_Avanzado;

import java.util.Scanner;

public class Mochila {
    static Scanner sc = new Scanner(System.in);
    
    public static void mochilaP() {
        System.out.println("Cantidad de items: ");
        int n = sc.nextInt();
        
        int[] pesos = new int[n];
        int[] valores = new int[n];
        
        System.out.println("Ingrese pesos:");
        for (int i= 0; i < n; i++) valores[i] = sc.nextInt();
        
        System.out.println("Ingrese valores: ");
        for (int i = 0; i < n; i++) valores[i] = sc.nextInt();
        
        System.out.println("Capacidad de la mochila: ");
        int capacidad = sc.nextInt();
        
        int maximo = mochilaF(pesos,valores, capacidad, n);
        System.out.println("Valor maximo; " + maximo);   
        }
    //Funcion
    public static int mochilaF(int [] w, int[] v, int cap, int n) {
        int[][] dp = new int[n +1][cap + 1];
        
        for (int i = 1; i <= n; i++) {
            for (int c = 1; c <= cap; c++) {
                if (w[i - 1] <= c)
                    dp[i][c] = Math.max(v[i - 1] + dp[i - 1][c - w[i -1]], dp[i - 1][c]);
                else
                    dp[i][c] = dp[i - 1][c];
            }
        }
            return dp[n][cap];
        }
    public static void main(String[] args) {
        mochilaP();
    }
    }
    
    
    

