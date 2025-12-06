
package plan_mejoramiento;

import java.util.Scanner;

public class Palíndromo {
    static Scanner sc = new Scanner(System.in);
    //FUNCIÓN
    public static boolean esPalindromoF(String palabra){
        palabra = palabra.toLowerCase();
        int i = 0, j = palabra.length() - 1;
        
        while (i<=j){
            if (palabra.charAt(i)!= palabra.charAt(j)) return false;
            i++;
            j--;
    }
        return true;  
}
    //PROCEDIMIENTO 
    public static  void esPalindromoP(){
        String p = sc.nextLine();
        
        if (esPalindromoF(p))
            System.out.println("Es palindromo");
        else
            System.out.println("No es palindromo");
    }
    public static  void main (String[] args){
        esPalindromoP();
    }
}