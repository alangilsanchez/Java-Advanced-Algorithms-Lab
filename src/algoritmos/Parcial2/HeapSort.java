/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package algoritmos.Parcial2;

import java.util.Random;
import algoritmos.Algoritmos;
/**
 *
 * @author alang
 */
public class HeapSort {
    //metodos
    public static int parent(int i){
        return (i/2);
    }
    public static int left(int i){
        return 2*i;
    }
    public static int right(int i){
        return 2*i + 1;
    }
        
    
    public static void build_max_heap(int A[]){
        int n = A.length;

        // Construir un maxheap.
        for (int i = (n / 2 ); i >= 0; i--) {
            max_heapify(A, n, i);
        }
    }
    
    public static boolean compara(int x, int y) {
        Algoritmos.contadorHeap++;
        return x > y;
    }
    
     public static void max_heapify(int[] A, int heapsize, int i) {
         int largest = i;
         int l = left(i);
         int r = right(i);

         if (l < heapsize && compara(A[l], A[largest])) {
             largest = l;
         }

         if (r < heapsize && compara(A[r], A[largest])) {
             largest = r;
         }

         if (largest != i) {
             // Intercambiar los valores en las posiciones i y largest.
             
             int temp = A[i];
             A[i] = A[largest];
             A[largest] = temp;
 
             max_heapify(A, heapsize, largest);
         }
    }

    public static void heapSort(int[] A) {
        int heapsize = A.length;
        build_max_heap(A);

        // Extraer elementos del maxheap uno por uno.
        for (int i = A.length - 1; i > 0; i--) {//recorre el arreglo del ultimo hasta el primero
            // Intercambiar el elemento máximo con el último elemento del montículo.
            int aux = A[0];
            A[0] = A[i];
            A[i] = aux;
            
            heapsize = heapsize-1;
            // Reducir el tamaño del montículo en 1 y restaurar la propiedad del montículo máximo.
            max_heapify(A, heapsize, 0);
        }
    }
    
    public static int promediar(Random rnd, int n, int m) {//promedia con el algoritmo de insert sort
        long comparaciones = 0;
        for (int i = 0; i < m; i++) {
            int A[] = construir(rnd, n);
            Algoritmos.contadorHeap = 0;
            heapSort(A);
            System.out.println("Arreglo ordenado:");
            for (int x : A) {
                System.out.print(x + " ");
            }

            comparaciones += Algoritmos.contadorHeap;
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
