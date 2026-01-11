/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package algoritmos.Parcial3;

import java.util.*;
import java.awt.Color;
import algoritmos.Parcial2.Lista;
import algoritmos.Parcial2.ListaEnlazada;
import algoritmos.Parcial2.TablaDispersion;

/**
 *
 * @author alang
 */
public class Grafos<E> {
    public HashMap<Vertice<E>, List<Vertice<E>>>Adj = new HashMap<Vertice<E>, List<Vertice<E>>>();
    //public TablaDispersion<Vertice<E>, Lista<Vertice<E>>>Adj = new TablaDispersion<Vertice<E>, Lista<Vertice<E>>>();
    
    List<Par> arcos = new LinkedList<Par>();
    //Lista<Par> arcos = new ListaEnlazada<Par>();
    public int time;
    
    public void Agregar(Vertice<E> v, List<Vertice<E>> adj){
        Adj.put(v, adj);
    }
    
    //PESO
    public HashMap<String, Integer> w = new HashMap<>();
    //public TablaDispersion<String, Integer> w = new TablaDispersion<>();
    
    public void agregarArco(Vertice<E> u, Vertice<E> v, Integer i){
        arcos.add(new Par(u,v));
        w.put(u.Nombre+ v.Nombre, i);
    }
    
    public int w(Vertice<E> u, Vertice<E> v){
        return w.get(u.Nombre + v.Nombre);
    }
    
    public void BFS(Vertice<E> s){
        for(Vertice<E> v : Adj.keySet()){
            v.color = Color.WHITE;
            v.pi = null;
            v.d = Integer.MAX_VALUE;
        }
        s.color = Color.GRAY;
        s.d = 0;
        s.pi = null;
        
        Queue<Vertice<E>> Q = new LinkedList<Vertice<E>>();
        //Queue<Vertice<E>> Q = new ListaEnlazada<Vertice<E>>();
        
        Q.add(s);
        while (!Q.isEmpty()){
            Vertice<E> u = Q.remove();
            for(Vertice v : Adj.get(u)){
                if (v.color == Color.WHITE){
                    v.color = Color.GRAY;
                    v.d = u.d +1;
                    v.pi = u;
                    Q.add(v);
                }
                u.color = Color.BLACK;
            }
        }
    }
    
     public String printPath(Vertice<E> s, Vertice<E> v){
        if(v == s){
            return s.Nombre;
        }else{
            if(v.pi == null){
                return "No existe ruta";
            }else{
                return printPath(s,v.pi) + "-" + v.Nombre;
            }
        }
    }
    
    public void dfs_visit(Vertice<E> u){
        time = time +1;
        u.d = time;
        u.color = Color.GRAY;
        for(Vertice<E> v : Adj.get(u)){
            if (v.color == Color.WHITE){
                v.pi = u;
                dfs_visit(v);
            }
        }
        u.color = Color.BLACK;
        time = time +1;
        u.f = time;
        
    }
    public void DFS(){
        for(Vertice<E> v : Adj.keySet()){
            v.color = Color.WHITE;
            v.pi = null;
        }
        time = 0;
        
        for(Vertice<E> u : Adj.keySet()){
            if(u.color == Color.WHITE){
                dfs_visit(u);
            }
           
        }
    }
    
    /*
    public List<Vertice<E>> topological_sort(){
        DFS();
        
        List<Vertice<E>> resultado = new ArrayList<>(Adj.keySet());
        resultado.sort((v1,v2) -> v2.f - v1.f); //Ordenamos los vertices segun el tiempo de finalizacion
        return resultado;
    }*/
    
    public LinkedList<Vertice<E>> TopologicalSort() {
        DFS(); // Llama a DFS para calcular los tiempos de finalización f
        System.out.println("");
        LinkedList<Vertice<E>> sortedVertices = new LinkedList<>();

        // Convierte el conjunto de vértices a una lista y ordena por tiempo de finalización en orden descendente
        List<Vertice<E>> vertices = new ArrayList<>(Adj.keySet());
        vertices.sort(Comparator.comparingInt(v -> -v.f));

        sortedVertices.addAll(vertices);
        return sortedVertices;
    }
    
    /*
    public Lista<Vertice<E>> topological_sort(){
        DFS();
        
        Lista<Vertice<E>> resultado = new ArrayList<>(Adj.keySet());
        resultado.sort((v1,v2) -> v2.f - v1.f); //Ordenamos los vertices segun el tiempo de finalizacion
        return resultado;
    }*/
    

    public LinkedList<LinkedList<Vertice<E>>> StronglyConnectedComponents() {
        LinkedList<LinkedList<Vertice<E>>> result = new LinkedList<>();

        // Calcula los tiempos de finalización f para cada vértice en el grafo original
        DFS();
        System.out.println("");
        // Calcula el grafo traspuesto G^T
        Grafos<E> transposedGraph = getTransposedGraph();

        // Aplica DFS en G^T considerando los vértices en orden decreciente de f
        transposedGraph.DFS();
        System.out.println("");
        // Agrupa los vértices en componentes fuertemente conectados
        result = getConnectedComponents(transposedGraph);

        return result;
    }
    
    private Grafos<E> getTransposedGraph() {
        Grafos<E> transposedGraph = new Grafos<>();

        for (Vertice<E> u : Adj.keySet()) {
            transposedGraph.Agregar(u, new LinkedList<>());
        }

        for (Vertice<E> u : Adj.keySet()) {
            for (Vertice<E> v : Adj.get(u)) {
                transposedGraph.Agregar(v, Arrays.asList(u));
            }
        }

        return transposedGraph;
    }
    
    private LinkedList<LinkedList<Vertice<E>>> getConnectedComponents(Grafos<E> transposedGraph) {
        LinkedList<LinkedList<Vertice<E>>> components = new LinkedList<>();
        HashSet<Vertice<E>> visited = new HashSet<>();

        for (Vertice<E> u : transposedGraph.TopologicalSort()) {
            if (!visited.contains(u)) {
                LinkedList<Vertice<E>> component = new LinkedList<>();
                transposedGraph.DFSVisitConnectedComponents(u, visited, component);
                components.add(component);
            }
        }

        return components;
    }
    
    private void DFSVisitConnectedComponents(Vertice<E> u, HashSet<Vertice<E>> visited, LinkedList<Vertice<E>> component) {
        visited.add(u);
        component.add(u);

        for (Vertice<E> v : Adj.get(u)) {
            if (!visited.contains(v)) {
                DFSVisitConnectedComponents(v, visited, component);
            }
        }
    }
    
    
    //No es necesario programarlo
    public void mst_kruskal(Vertice<E> w){
        
    }
    
    public void mst_prim(Vertice<E> w, Vertice<E> r){
        Vertice <E> u = null;
        
        for(Vertice<E> v : Adj.keySet()){
            v.pi = null;
            v.d = Integer.MAX_VALUE;
        }
        r.d = 0;
        
        Queue<Vertice<E>> Q = new LinkedList<Vertice<E>>();
        //Queue<Vertice<E>> Q = new ListaEnlazada<Vertice<E>>();
        
        //Añadimos a la cola los vertices
        for(Vertice<E> v : Adj.keySet()){
            Q.add(v);
        }
        
        Vertice<E> minElement = null;
        while(!Q.isEmpty()){
            //Extraemos el minimo
            
            Iterator<Vertice<E>> iterator = Q.iterator();
            minElement = iterator.next(); // Tomamos el primer elemento como mínimo inicial
            
            // Recorremos la cola para encontrar el elemento mínimo
            while (iterator.hasNext()) {
                Vertice<E> current = iterator.next();

                if (current.d < minElement.d) {
                    minElement = current;
                }
            }
            u = minElement;
                
            // Eliminar el elemento mínimo encontrado de la cola
            Q.remove(minElement);
            
            for(Vertice<E> v : Adj.get(u)){    
                if(Q.contains(v) && (w(u,v) < v.d) ){
                   v.pi = u;
                   v.d = w(u,v);
                }
            }
            
        }
    }
    
    public void mostrarArbolExpansionMinima(Vertice<E> inicio) {
        System.out.println("Arbol de expansion minima:");

        for (Vertice<E> v : Adj.keySet()) {
            if (v.pi != null) {
                System.out.println("De " + v.pi.Nombre + " a " + v.Nombre + " con peso " + w(v.pi, v));
            }
        }
    }
    
    public void initialize_Single_Source(Vertice<E> s){
        for(Vertice<E> v : Adj.keySet()){
            v.pi = null;
            v.d = Integer.MAX_VALUE;
        }
        s.d = 0;
    }
    
    public void relax (Vertice<E> u,Vertice<E> v, Vertice<E> w){
        if(v.d > u.d + w(u,v)){
            v.d = u.d + w(u,v);
            v.pi = u;
            System.out.println("v = "+u.d+" + "+ w(u,v) + " = " +v.d);
        }
    }
    
    
    public boolean bellman_Ford(Vertice<E> x, Vertice<E> s){ //Cambie w por X, para poder usar la variable HashMap w
        initialize_Single_Source(s);
        
        for(int i=1; i<= Adj.size() -1; i++){
            
            for(Par p: arcos){
               relax(p.u,p.v,x); 
            }
        }
        
        for(Par p: arcos){ //Recorrer Arcos
            if(p.v.d > p.u.d + w(p.u,p.v)){
                return false;
            }
        }
        return true;
    }
    
    public void imprimirCaminosMasCortos(Vertice<E> origen) {
    System.out.println("Caminos mas cortos desde " + origen.Nombre + ":");

    for (Vertice<E> v : Adj.keySet()) {
        System.out.print("Hacia " + v.Nombre + ": Distancia = " + v.d + ", Camino = ");

        // Recorre hacia atrás desde v hasta el origen para imprimir el camino
        while (v != null) {
            System.out.print(v.Nombre + " <- ");
            v = v.pi;
        }
        System.out.println();
    }
}
}
