/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package algoritmos.Parcial1;

/**
 *
 * @author alang
 */
public class InsertionSortGenericInstance<W extends Comparable<W>> {
    
    public void sort(W A[]) {
        for (int j = 1; j < A.length; j++) {
//            T elements[] = (T[]) Array.newInstance(A[0].getClass(), 10);
            W key = A[j];
            int i = j-1;
            while (i >= 0 && A[i].compareTo(key) > 0){
                A[i+1] = A[i];
                i--;
            }
            A[i+1] = key;
        }
    }
}
