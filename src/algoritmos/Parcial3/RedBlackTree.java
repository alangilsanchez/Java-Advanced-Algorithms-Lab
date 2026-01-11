/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package algoritmos.Parcial3;

import java.util.Random;

/**
 *
 * @author 177263
 */
public class RedBlackTree<E extends Comparable <E>>{
    public TreeNodeRedBlack<E> nil;
    public TreeNodeRedBlack<E> root;
    public static int cont_comparaciones = 0;
    
    public RedBlackTree(){   
        nil = new TreeNodeRedBlack<E>(null);     
        
        nil.color="BLACK";
        nil.p=nil;
        nil.left=nil;
        nil.right=nil;
        
        root=nil;
    }
    
    boolean comparacion1(TreeNodeRedBlack<E> z,TreeNodeRedBlack<E> x) {
        cont_comparaciones++;
        return(z.key.compareTo(x.key)<0);
    }
    
    boolean comparacion2(TreeNodeRedBlack<E> z,TreeNodeRedBlack<E> y) {
        cont_comparaciones++;
        return(z.key.compareTo(y.key)<0);
    }
    
    public void leftrotate(TreeNodeRedBlack<E> x){
        TreeNodeRedBlack<E> y;
        y = x.right;
        x.right = y.left;
        if (y.left != nil){
            y.left.p = x;
        }
        y.p = x.p;
        if(x.p==nil){
            root=y;
        }
        else if(x==x.p.left){
                x.p.left=y;
            }else{
                x.p.right=y;
            }
        y.left=x;
        x.p=y;
    }
    
    public void rightrotate(TreeNodeRedBlack<E> x){
        TreeNodeRedBlack<E> y;
        y=x.left;
        x.left=y.right;
        if(y.right!=nil){
            y.right.p=x;
        }
        y.p=x.p;
        if(x.p==nil){
            root=y;
        }
        else if(x==x.p.right){
                x.p.right=y;
             }else{
                x.p.left=y;
             }
        y.right=x;
        x.p=y;
    }
    
    public void redblackinsert(TreeNodeRedBlack<E> z){
        TreeNodeRedBlack<E> y;
        TreeNodeRedBlack<E> x;
        y = nil;
        x = root;
        while(x!=nil){
            y = x;
            if(comparacion1(z,x)){
                x = x.left;
            }
            else{
                x = x.right;
            }
        }
        z.p = y;
        if(y == nil){
            root = z;
        }
        else if(comparacion2(z,y)){
                y.left=z;
             }else{
                y.right=z;
             }
        z.left = nil;
        z.right = nil;
        z.color = "RED";
        redblackinsertfixup(z);
    }
    
    public void redblackinsertfixup(TreeNodeRedBlack<E> z){
        TreeNodeRedBlack<E> y;
        while(z.p.color.equals("RED")){
            if(z.p == z.p.p.left){
                y = z.p.p.right;
                if(y.color.equals("RED")){
                    z.p.color = "BLACK";
                    y.color = "BLACK";
                    z.p.p.color = "RED";
                    z = z.p.p;
                }
                else{
                    if(z == z.p.right){
                        z = z.p;
                        leftrotate(z);
                    }
                    z.p.color = "BLACK";
                    z.p.p.color = "RED";
                    rightrotate(z.p.p);
                }
            }
            else{
                y = z.p.p.left;
                if(y.color.equals("RED")){
                    z.p.color = "BLACK";
                    y.color = "BLACK";
                    z.p.p.color = "RED";
                    z = z.p.p;
                }
                else{
                    if(z == z.p.left){
                        z = z.p;
                        rightrotate(z);
                    }
                    z.p.color = "BLACK";
                    z.p.p.color = "RED";
                    leftrotate(z.p.p);
                }
            }
        }
        root.color = "BLACK";
    }
    
    public TreeNodeRedBlack<E> redblackdelete(TreeNodeRedBlack<E>z){
        TreeNodeRedBlack<E> y;
        TreeNodeRedBlack<E> x;
        if(z.left == nil || z.right == nil){
            y = z;
        }
        else{
            y = tree_successor(z);
        }
        if(y.left != nil){
            x = y.left;
        }
        else{
            x = y.right;
        }
        x.p = y.p;
        if(y.p == nil){
            root = x;
        }
        else 
            if(y == y.p.left){
               y.p.left = x;
            }
            else{
               y.p.right = x;
            }
        if(y != z){
            z.key = y.key;
        }
        if(y.color.equals("BLACK")){
            redblackdeletefixup(x);
        }
        return y;
    }    
    
    public void redblackdeletefixup(TreeNodeRedBlack<E> x){
        TreeNodeRedBlack<E> w;
        while(x != root && x.color.equals("BLACK")){
            if(x == x.p.left){
                w = x.p.right;
                if(w.color.equals("RED")){
                    w.color = "BLACK";
                    x.p.color = "RED";
                    leftrotate(x.p);
                    w = x.p.right;
                }
                if(w.left.color.equals("BLACK") && w.right.color.equals("BLACK")){
                    w.color = "RED";
                    x = x.p;
                }else 
                    if(w.right.color.equals("BLACK")){
                        w.left.color = "BLACK";
                        w.color = "RED";
                        rightrotate(w);
                        w = x.p.right;
                }
                w.color = x.p.color;
                x.p.color = "BLACK";
                w.right.color = "BLACK";
                leftrotate(x.p);
                x = root;
            }
            else{
                w = x.p.left;
                if(w.color.equals("RED")){
                    w.color = "BLACK";
                    x.p.color = "RED";
                    rightrotate(x.p);
                    w = x.p.left;
                }
                if(w.right.color.equals("BLACK") && w.left.color.equals("BLACK")){
                    w.color = "RED";
                    x = x.p;
                }else 
                    if(w.left.color.equals("BLACK")){
                        w.right.color = "BLACK";
                        w.color = "RED";
                        leftrotate(w);
                        w = x.p.left;
                }
                w.color = x.p.color;
                x.p.color = "BLACK";
                w.left.color = "BLACK";
                rightrotate(x.p);
                x = root;
            }
        }
    }
    
    public TreeNodeRedBlack<E> tree_minimum(TreeNodeRedBlack<E> x){
        while(x.right != null){
            x = x.right;
        }
        return x;  
    }
    
    public TreeNodeRedBlack<E> tree_successor(TreeNodeRedBlack<E> x){
        TreeNodeRedBlack<E> y;
        if(x.right != nil){
            return tree_minimum(x.right);
        }
        y = x.p;
        while(y != nil && x == y.right){
            x = y;
            y = y.p;
        }
        return y;    
    }  
    
    public static int promediarRedBlackTree(Random random,int n,int m) {
        long comparaciones = 0; 
        RedBlackTree<Integer> redblacktree = new RedBlackTree(); 
        for(int i=0;i<m;i++) {
            int A[] = construir(random,n);
            for(int j=0;j<A.length;j++) {
                redblacktree.redblackinsert(new TreeNodeRedBlack<Integer>(A[j]));  
            }       
            comparaciones += redblacktree.cont_comparaciones;   
        }
        return(int)(comparaciones/m);     
    }
    
    public static int[] construir(Random random, int n) {
        int A[] = new int[n];
        for(int i=0;i<A.length;i++)
            A[i] = random.nextInt(100000);
        return A;
    }
}
