/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package algoritmos;

import algoritmos.Parcial3.Grafos;
import algoritmos.Parcial3.Vertice;
import java.util.*;

/**
 *
 * @author alang
 */
public class Algoritmos<E> {
    //Contador para Merge
    public static int contadorMerge = 0;
    //Contador para Heap
    public static int contadorHeap = 0;
    //Contador para Quick
    public static int contadorQuick = 0;
    
    public static void main(String a[]) {
        Grafos<Integer> g = new Grafos<Integer>();
        
        //Creacion de Vertices
        Vertice<Integer> v1 = new Vertice<>("u");
        Vertice<Integer> v2 = new Vertice<>("v");
        Vertice<Integer> v3 = new Vertice<>("w");
        Vertice<Integer> v4 = new Vertice<>("x");
        Vertice<Integer> v5 = new Vertice<>("y");
        Vertice<Integer> v6 = new Vertice<>("z");
        
        //Creacion de Arcos
        List<Vertice<Integer>> av1 = new LinkedList<>();
        av1.add(v2);av1.add(v4);
        
        List<Vertice<Integer>> av2 = new LinkedList<>();
        av2.add(v5);
        
        List<Vertice<Integer>> av3 = new LinkedList<>();
        av3.add(v5);av3.add(v6);
        
        List<Vertice<Integer>> av4 = new LinkedList<>();
        av4.add(v2);
        
        List<Vertice<Integer>> av5 = new LinkedList<>();
        av5.add(v4);
        
        List<Vertice<Integer>> av6 = new LinkedList<>();
        av6.add(v6);
        
        g.Agregar(v1, av1);
        g.Agregar(v2, av2);
        g.Agregar(v3, av3);
        g.Agregar(v4, av4);
        g.Agregar(v5, av5);
        g.Agregar(v6, av6);
        
        //Añadimos el peso a los arcos   
        g.agregarArco(v1, v2, 4);
        g.agregarArco(v1, v4, 8);
        g.agregarArco(v2, v5, 5);
        g.agregarArco(v3, v5, 1);
        g.agregarArco(v3, v6, 7);
        g.agregarArco(v4, v2, 3);
        g.agregarArco(v5, v4, 2);
        g.agregarArco(v6, v6, 6);
        
        g.BFS(v3);
        
        System.out.println(g.printPath(v3, v2));
        
        g.DFS();
        System.out.println("tiempo que finaliza el vertice 1: "+v1.f);
        System.out.println("tiempo que finaliza el vertice 2: "+v2.f);
        System.out.println("tiempo que finaliza el vertice 3: "+v3.f);
        System.out.println("tiempo que finaliza el vertice 4: "+v4.f);
        System.out.println("tiempo que finaliza el vertice 5: "+v5.f);
        System.out.println("tiempo que finaliza el vertice 6: "+v6.f);
        System.out.println("\n");
        System.out.println("tiempo que inicia el vertice 1: "+v1.d);
        System.out.println("tiempo que inicia el vertice 2: "+v2.d);
        System.out.println("tiempo que inicia el vertice 3: "+v3.d);
        System.out.println("tiempo que inicia el vertice 4: "+v4.d);
        System.out.println("tiempo que inicia el vertice 5: "+v5.d);
        System.out.println("tiempo que inicia el vertice 6: "+v6.d);
        System.out.println("\n");
        
        
        System.out.println("Ordenamineto topologico");
        LinkedList<Vertice<Integer>> topologicalOrder = g.TopologicalSort();
        
        for(Vertice u : topologicalOrder){
            System.out.println("Vertice: "+u.Nombre+", Tiempo de finalizacion: "+u.f);
        }
        
        System.out.println("\n");
        System.out.println("MST_PRIM");
        g.mst_prim(v1, v1);
        g.mostrarArbolExpansionMinima(v1);
        
        
        
        System.out.println("\nBellman-Ford");
        boolean tieneCicloNegativo = g.bellman_Ford(v1, v2); // Ejecuta Bellman-Ford

        if (tieneCicloNegativo) {
            System.out.println("No hay ciclo de peso negativo.");
            g.imprimirCaminosMasCortos(v1);
        } else {
            System.out.println("El grafo contiene un ciclo de peso negativo.");
        }
        
        System.out.println("\n");
        System.out.print("Componentes Fuertemente Conectados");
        LinkedList<LinkedList<Vertice<Integer>>> result = g.StronglyConnectedComponents(); // Obtiene los componentes fuertemente conectados

        for (LinkedList<Vertice<Integer>> componente : result) {
            System.out.println("Componente:");
            for (Vertice<Integer> vertice : componente) {
                System.out.print("Vertice: " + vertice.Nombre+", ");
            }
            System.out.println("\n");
        }
        //System.out.println("Componentes Fuertemente Conectados: " + g.StronglyConnectedComponents());
    }
    
}
