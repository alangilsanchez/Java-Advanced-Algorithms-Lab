/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package algoritmos.Parcial3;

/**
 *
 * @author 177263
 */
import java.util.PriorityQueue;
import java.util.HashMap;

class NodoHuffman {
    char simbolo;
    int frecuencia;
    NodoHuffman izquierda;
    NodoHuffman derecha;

    public NodoHuffman(char simbolo, int frecuencia) {
        this.simbolo = simbolo;
        this.frecuencia = frecuencia;
        this.izquierda = null;
        this.derecha = null;
    }
}

public class Huffman {
    public static NodoHuffman construirArbolHuffman(HashMap<Character, Integer> conjuntoDinamico) {
        PriorityQueue<NodoHuffman> colaPrioritaria = new PriorityQueue<>((a, b) -> a.frecuencia - b.frecuencia);

        for (char simbolo : conjuntoDinamico.keySet()) {
            colaPrioritaria.add(new NodoHuffman(simbolo, conjuntoDinamico.get(simbolo)));
        }

        while (colaPrioritaria.size() > 1) {
            NodoHuffman x = colaPrioritaria.poll();
            NodoHuffman y = colaPrioritaria.poll();

            NodoHuffman z = new NodoHuffman('\0', x.frecuencia + y.frecuencia);
            z.izquierda = x;
            z.derecha = y;

            colaPrioritaria.add(z);
        }

        return colaPrioritaria.poll();
    }

    public static HashMap<Character, String> generarCodigosHuffman(NodoHuffman raiz) {
        HashMap<Character, String> codigos = new HashMap<>();
        generarCodigosHuffmanRec(raiz, "", codigos);
        return codigos;
    }

    private static void generarCodigosHuffmanRec(NodoHuffman nodo, String codigoActual, HashMap<Character, String> codigos) {
        if (nodo != null) {
            if (nodo.simbolo != '\0') {
                codigos.put(nodo.simbolo, codigoActual);
            }

            generarCodigosHuffmanRec(nodo.izquierda, codigoActual + "0", codigos);
            generarCodigosHuffmanRec(nodo.derecha, codigoActual + "1", codigos);
        }
    }
    
    /*
    public static void main(String[] args) {
        HashMap<Character, Integer> conjuntoDinamico = new HashMap<>();
        conjuntoDinamico.put('a', 5);
        conjuntoDinamico.put('b', 9);
        conjuntoDinamico.put('c', 12);
        conjuntoDinamico.put('d', 13);
        conjuntoDinamico.put('e', 16);
        conjuntoDinamico.put('f', 45);

        NodoHuffman raiz = construirArbolHuffman(conjuntoDinamico);
        HashMap<Character, String> codigosHuffman = generarCodigosHuffman(raiz);

        System.out.println("Codificacion de Huffman: " + codigosHuffman);
    }*/
}
