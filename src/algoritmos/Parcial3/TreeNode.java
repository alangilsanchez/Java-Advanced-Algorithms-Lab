/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package algoritmos.Parcial3;

/**
 *
 * @author alang
 */
public class TreeNode<E extends Comparable<E>> {
    // Atributos
    TreeNode<E>  p;
    TreeNode<E> left;
    TreeNode<E> right;
    E key;
    
    public TreeNode(E key){
        this.key = key;
        p = null;
        left = null;
        right = null;
    }
}
