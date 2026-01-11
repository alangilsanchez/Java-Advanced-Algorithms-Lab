/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package algoritmos.Parcial2;

/**
 *
 * @author 177263
 */
public class Queue <E extends Comparable<E>> {
    private NodoLista<E> head;//cabeza
    private NodoLista<E> tail;//cola

    public Queue() {
        head = null;
        tail = null;
    }

    public void enqueue(NodoLista<E> key) {
        NodoLista<E> nuevo = new NodoLista<>((E) key);
        if (tail == null) {
            head = nuevo;
            tail = nuevo;
        } else {
            tail.next = nuevo;
            nuevo.prev = tail;
            tail = nuevo;
        }
    }

 
    public NodoLista<E> dequeue() {
        NodoLista<E> x = null;
        if (head != null) {
            x = (NodoLista<E>) head.key;
            head = head.next;
            if (head == null) {
                tail = null; // Si head es null, la cola está vacía, y también ajustamos tail.
            }
        } else {
            System.out.println("Queue vacia");
        }
        return x;
    }
    
    public int size() {
        int count = 0;
        NodoLista<E> current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    
}
