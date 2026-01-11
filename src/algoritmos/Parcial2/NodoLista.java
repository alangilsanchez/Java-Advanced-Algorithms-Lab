/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package algoritmos.Parcial2;

/**
 *
 * @author alang
 */
public class NodoLista<E>{
    
    public E key;
    public NodoLista<E> prev, next;
        
    public NodoLista(){
        key = null;
        next = null;
        prev = null;
    }
    
    public NodoLista(E key){
        this.key = key;
        next = null;
        prev = null;
    }
    
    public String toString(){
        String str;
        if(key != null){
            str = key.toString();
        }else{
            str = "";
        }
        
        return str;
    }
    
}