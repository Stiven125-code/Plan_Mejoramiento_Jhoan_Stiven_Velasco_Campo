
package plan_mejoramiento.Nivel_Avanzado;

import java.util.Scanner;

public class Sudoku_Solver {
    static Scanner sc = new Scanner(System.in);
    static int [][] tablero = new int[9][9];
    
    //Procedimiento pedir el sodoku
    public static void sudokuP() {
        System.out.println("Ingrese el sudoku (0 para casillas vacías):");
        
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                tablero[i][j] = sc.nextInt();
            }
        }
        if (resolverF()) {
            imprimir();
        } else {
            System.out.println("No tiene solución. ");
        }  
    }
    //Función resolver sudoku
    public static boolean  resolverF() {
        for (int fila = 0; fila < 9; fila++) {
            for (int col = 0; col < 9; col++) {
                
                if (tablero[fila][col] == 0) {
                    
                    for (int num = 1; num <= 9; num++) {
                        if (esValido(num, fila, col)) {
                            tablero[fila][col] = num;
                            
                            if (resolverF()) return true;
                            tablero[fila][col] = 0;
                        }
                    }
                    return false;   
                }
            }
        }
        return true;
    }
    //Función 
    public static boolean esValido(int num, int fila, int col) {
        
        for (int i = 0; i < 9; i++)
            if (tablero[fila][i] == num || tablero[i][col] == num)
                return false;
        
        int boxFila = fila - fila % 3;
        int boxCol = col - col % 3;
        
        for (int i = boxFila; i < boxFila + 3; i++)
            for (int j = boxCol; j < boxCol + 3; j++)
                if (tablero[i][j] == num)
                    return false;
        
        return true;
    }
    public static void imprimir() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++)
                System.out.print(tablero[i][j] + " ");
            System.out.println();
        }
    }
    public static void  main(String[] args) {
        sudokuP();
    }
}

