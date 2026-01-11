/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package algoritmos.Parcial3;

/**
 *
 * @author 177263
 */
public class TreeNodeRedBlack<E> {
    public E key;
    public String color;
    public TreeNodeRedBlack<E> left, right, p;
    
    public TreeNodeRedBlack(E key){
        this.key = key;
    }
}
