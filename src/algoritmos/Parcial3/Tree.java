/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package algoritmos.Parcial3;

/**
 *
 * @author alang
 */
public class Tree<E extends Comparable<E>> {
    //atributo
    TreeNode root;
    //constructor
    public Tree(){
        root = null;
    }
    
    
    
    public void inorder_tree_walk(TreeNode<E> x) {
        if (x != null) {
            inorder_tree_walk(x.left);
            System.out.print(x.key+"-");
            inorder_tree_walk(x.right);
        }
    }
    //VERSION INORDER PRACTICO
    public void inorder_version_tree_walk(TreeNode<E> x) {
        TreeNode<E> s = tree_minimum(x);
        TreeNode<E> s2 = null;
        System.out.print(s.key+"-");
        while(s != null && tree_succesor(s) != null){
           s2 = tree_succesor(s);
           if(s2.key == null){
               s = null;
           }else{
               System.out.print(s2.key+"-");
               s = s2;
           }         
           
        }   
    }
    
    public void order_tree_walk(TreeNode<E> x) {
        if (x != null) {
            inorder_tree_walk(x.left);            
            inorder_tree_walk(x.right);
            System.out.print(x.key+"-");
        }
    }
    
    
    public void postorder_tree_walk(TreeNode<E> x) {
        if (x != null) {
            System.out.print(x.key+"-");
            inorder_tree_walk(x.left);            
            inorder_tree_walk(x.right);            
        }
    }
    
    
    //Recursivo tree_search
    public TreeNode tree_search(TreeNode<E> x,E k){
        if(x == null || k.compareTo(x.key) == 0){
            return x;
        }
        else if(k.compareTo(x.key)< 0){
            return tree_search(x.left,k);
        }else{
            return tree_search(x.right,k);
        }
    }
    
    //iterativo tree search
    public TreeNode iterative_tree_search(TreeNode<E> x,E k){
        while (x!=null && k.compareTo(x.key) != 0){
            if(k.compareTo(x.key) <0){
                x = x.left;
            }else{
                x = x.right;
            }
        }
        
        return x;
    }
    
    //Minimum iterativo
    public TreeNode tree_minimum(TreeNode<E> x){
        while (x.left != null){
            x = x.left;
            
        }
        return x;
    }
    //recursiva forma minimum
    public TreeNode recursive_tree_minimum(TreeNode<E> x){
       if(x == null){
           return null;
        }else if(x.left != null){
           return recursive_tree_minimum(x.left);
        }else{
            return x;
        } 
    }
    
    
    
    //maximum iterativo
    public TreeNode tree_maximum(TreeNode<E> x){
        while (x.right != null){
            x = x.right;
        }
        return x;
    }
    //recursiva forma maximum
    public TreeNode recursive_tree_maximum(TreeNode<E> x){
       if(x == null){
           return null;
        }else if(x.right != null){
           return recursive_tree_minimum(x.right);
        }else{
            return x;
        } 
    }
    
    
    //sucesor
    public TreeNode tree_succesor(TreeNode<E> x){
        if(x.right != null){
            return tree_minimum(x.right);
        }
        TreeNode y = x.p;
        
        while(y != null && x == y.right){
            x = y;
            y = y.p;
        }
        return y;        
    }
    
    //Forma tipo iterativa
    public void tree_insert(Tree<E> T,TreeNode<E> z){
        TreeNode<E> y = null;
        TreeNode<E> x = T.root;
        
        while (x != null){
            y = x;
            if(z.key.compareTo(x.key) < 0){
                x = x.left;
            }else{
                x = x.right;
            }
        }
        
        z.p = y;
        
        if(y == null){
            T.root = z; //arbol T esta vacio
        }else if(z.key.compareTo(y.key) < 0){
            y.left = z;
        }else{
            y.right = z;
        }
        
    }
    //Forma tipo recursiva
    public void recursive_tree_insert(TreeNode<E> T,TreeNode<E> z){
        TreeNode<E> y = null;
        TreeNode<E> x = T;
        
        if(x == null){
            x = z; //arbol T esta vacio
        }else if(z.key.compareTo(y.key) < 0){
            recursive_tree_insert(x.left,z);
        }else{
            recursive_tree_insert(x.right,z);
        }
        
        z.p = y;
        
        if(y == null){
            x = z; //arbol T esta vacio
        }else if(z.key.compareTo(y.key) < 0){
            
            y.left = z;
        }else{
            y.right = z;
        }
        
    }
    
    
    public void transplant(Tree<E> T,TreeNode<E> u,TreeNode<E> v){
        if(u.p == null){
            T.root = v;
        }else if(u == u.p.left){
            u.p.left = v;
        }else{
            u.p.right = v;
        }
        if(v != null){
            v.p = u.p;
        }
    }
    
    public void tree_delete(Tree<E> T,TreeNode<E> z){
        TreeNode<E> y;
        if (z.left == null){
            transplant(T, z, z.right);
        }else if(z.right == null){
            transplant(T, z, z.left);
        }else{
            y = tree_minimum(z.right);
            if(y.p != z){
                transplant(T, y, y.right);
                y.right = z.right;
                y.right.p = y;
            }
            transplant(T, z, y);
            y.left = z.left;
            y.left.p = y;
        }                            
    }    
}
