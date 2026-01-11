/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package algoritmos.Parcial2;

import algoritmos.Algoritmos;
import java.util.Random;
/**
 *
 * @author alang
 */
public class QuickSort {
     //Metodos
    public static int partition(int[] A,int p,int r) {
        int i,x;
        x = A[r];
        i = p-1;
        
        for (int j = p; j < r; j++) {
            Algoritmos.contadorQuick++;
            if(A[j] <= x ){
                i=i+1;
                int aux = A[i];
                A[i] = A[j];
                A[j] = aux;
            }
        }
        
        int aux2 = A[i+1];
        A[i+1] = A[r];
        A[r] = aux2;
        
        return i+1;
    }
    
    public static void quickSort(int[] A,int p,int r) {
        int q = 0;
        if (p < r){
            q = partition(A,p,r);
            quickSort( A, p, q-1);
            quickSort(A, q+1,r);
        }
    }
    
    public static int promediar2(Random rnd, int n, int m) {//promedia con el algoritmo de insert sort
        long comparaciones = 0;
        QuickSort b = new QuickSort();
        for (int i = 0; i < m; i++) {
            int A[] = construir(rnd, n);
            Algoritmos.contadorQuick = 0;
            b.quickSort(A, 0, A.length - 1);
            System.out.println("Arreglo ordenado:");
            for (int x : A) {
                System.out.print(x + " ");
            }

            comparaciones += Algoritmos.contadorQuick;
        }
        return (int) (comparaciones / m);
    }
    
    public static int[] construir(Random rnd, int n) {
        int A[] = new int[n];
        for (int i = 0; i < A.length; i++)
            A[i] = rnd.nextInt(100000);//crea numero random llenado de arreglo
        return A;
    }
}
