/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyecto5x5;

/**
 *
 * @author JANETH
 */
import java.util.Scanner;
public class PROYECTO5X5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         int[][] matriz = new int[5][5];
         
         System.out.println("Ingreso de datos (Matriz 5x5)");
         for (int i = 0; i < 5; i++) {
             for (int j = 0; j < 5; j++) {
                 System.out.print("Fila [" + i + "] Columna [" + j + "]: ");
                 matriz[i][j] = sc.nextInt();
             }
         }
         
        System.out.println("\nMatriz ingesada:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
        sc.close();
    }
    }
