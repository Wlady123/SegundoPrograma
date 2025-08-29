/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyectodos;

public class ProyectoDos {

    // Función para mostrar la matriz en consola
    public static void mostrarMatriz(int[][] matriz) {
        for (int[] matriz1 : matriz) {
            for (int j = 0; j < matriz1.length; j++) {
                System.out.print(matriz1[j] + "\t");
            }
            System.out.println();
        }
    }

    // Función que ordena una fila específica usando Bubble Sort
    public static void bubbleSortFila(int[][] matriz, int fila) {
        int n = matriz[fila].length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (matriz[fila][j] > matriz[fila][j + 1]) {
                    int temp = matriz[fila][j];
                    matriz[fila][j] = matriz[fila][j + 1];
                    matriz[fila][j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        int[][] matriz = {
            {9, 6, 3},
            {7, 1, 5},
            {2, 8, 6}
        };

        System.out.println("Matriz original:");
        mostrarMatriz(matriz);

        bubbleSortFila(matriz, 2); // Ordena la fila 1 (segunda fila)

        System.out.println("\nMatriz con la fila 1 ordenada:");
        mostrarMatriz(matriz);
    }
}
