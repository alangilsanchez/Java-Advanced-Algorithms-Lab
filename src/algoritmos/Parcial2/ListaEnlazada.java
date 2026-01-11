/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package algoritmos.Parcial2;

/**
 *
 * @author alang
 */
public class ListaEnlazada<E> {
     public NodoLista<E> nil;
        
    public ListaEnlazada(){
        nil = new NodoLista<E>(null);
        nil.prev = nil;
        nil.next = nil;
    }
    
    public void listdelete(NodoLista<E> x){
        x.prev.next = x.next;
        x.next.prev = x.prev;
    }
    
    public NodoLista<E> listsearch (E k){
        NodoLista<E> x = nil.next;
        while(x!=nil && !x.key.equals(k)){
            x = x.next;
        }
        return x;
    }
    
    public void listinsert(NodoLista<E> x){
        x.next = nil.next;
        nil.next.prev = x;
        nil.next = x;
        x.prev = nil;
    }
    
    @Override
    public String toString (){
        NodoLista<E> x = nil.next;
        String str = "";
        while(x != nil){
            str += x.key + ",";
            x = x.next;
        }
        return str;
    }
}
