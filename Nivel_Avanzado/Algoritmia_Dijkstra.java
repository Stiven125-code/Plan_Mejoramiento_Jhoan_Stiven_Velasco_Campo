
package plan_mejoramiento.Nivel_Avanzado;

import java.util.Scanner;

public class Algoritmia_Dijkstra {
    static Scanner sc = new Scanner(System.in);
    
    public static void dijkstraP() {
        System.out.println("Numero de nodos: ");
        int n = sc.nextInt();
        
        int [][] grafo = new int [n][n];
        
        System.out.println("Ingrese la matris de adyacencia: ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grafo[i][j] = sc.nextInt();
            }
        }
        System.out.println("Nodo origen: ");
        int origen = sc.nextInt();
        
        dijkstraF(grafo, origen, n);
    }
    //Función realiza Dijkstra
    public static void dijkstraF(int [][] grafo, int origen, int n) {
        int[] dist = new int[n];
        boolean[] visitado = new boolean[n];
        
        for (int i = 0; i < n; i++) {
            dist[i] = Integer.MAX_VALUE;
        }
        dist[origen] = 0;
        
        for (int i = 0; i <  n -1; i++) {
            int u = minDistancia(dist, visitado, n);
            visitado[u] = true;
            
            for (int v = 0; v < n; v++) {
                if (!visitado[v] && grafo[u][v] != 0 &&
                        dist[u] != Integer.MAX_VALUE &&
                        dist[u] + grafo[u][v] < dist[v]) {
                    dist[v] = dist[u] + grafo[u][v];
                }
            }
        }
        System.out.println("Distancia desde el nodo origen: ");
        for (int i = 0; i < n; i++) {
            System.out.println("A nodo " + i + ":" + dist[i]);
        }
    }
    
    //Función auxiliar
    public static int minDistancia(int[] dist, boolean[] visitado, int n) {
        int min = Integer.MAX_VALUE, index = -1;
          
        for (int i = 0; i < n; i++) {
            if (!visitado[i] && dist[i] <= min) {
                min = dist[i];
                index = i;
            }
        }
          return index;
        }
        public static void main(String[] args) {
            dijkstraP();
        }  
    }

