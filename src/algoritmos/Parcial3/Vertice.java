/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package algoritmos.Parcial3;

import java.awt.Color;
/**
 *
 * @author alang
 */
public class Vertice<E> {
    public Color color;
    public int d;
    public int f;
    public Vertice pi;
    public String Nombre;
    
    public Vertice(String nombre){
        this.Nombre = nombre;
    }
}