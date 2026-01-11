/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package algoritmos.Parcial2;

/**
 *
 * @author alang
 */
public class Lista<E extends Comparable<E>> {
    //Atributo clase lista
    NodoLista<E> head;
    //Constructor
    public Lista() {
        head = new NodoLista<E>();
        head.prev = null;
        head.next = null;     
        
    }
    
    //Metodo Buscar lista retorna un nodo 
    /*NOSE POR QUE TENGO UN NODO ULTIMO QUE APUNTA A OTRO NODO SIN RELLENAR COMO FANTASMA
    public NodoLista<E> listSearch(Lista<E> L,E k) {
        //ListNode aux = L.head
        NodoLista<E> x = L.head;
        while (x != null && !x.key.equals(k) ) {
            x = x.next;
        }
        return x;
    }*/
    
    //
    public NodoLista<E> listSearch(Lista<E> L, E k) {
    NodoLista<E> x = L.head;
    while (x != null) {
        if (k == null) {
            if (x.key == null) {
                return x;
            }
        } else if (k.equals(x.key)) {
            return x;
        }
        x = x.next;
    }
    return null; // Elemento no encontrado
}
    
    
    //Metodo Insertar inserta a la lista en un head de Lista
    public void insert(Lista<E> L, NodoLista<E> x) {
        x.next = L.head;
        if (L.head != null) {
            L.head.prev = x;
        }
        L.head = x;
        x.prev = null;
    }
    
    //Metodo Eliminar
    public void listDelete(Lista<E> L,NodoLista<E> x){
        //
        if(x == null){
            return ;//nose hace nada
        }
        //
        if (x.prev != null) {
            x.prev.next = x.next;
        }else{
            L.head = x.next;
        }
        if(x.next != null){
            x.next.prev = x.prev;
        }
    }
    
    
    //Sobrescribimos el metodo to String de object
    //mostrar cualquier tipo
    @Override
    public String toString(){
        NodoLista<E> x = head;
        String str = "";
        while(x != null){
            
            if(x.key != null){
                str += x.key.toString() + ",";
            }           
            x = x.next;
        }
        return str;
        
    }
    
}

