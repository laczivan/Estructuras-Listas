/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.provadv2026.unidad1._trenlogistico;

import java.util.LinkedList;

/**
 *
 * @author zunig
 */
public class GestionLogistica {
    public static void main(String[] args) {
        LinkedList<Vagon> tren = new LinkedList<>();
        
        //agregamos vagones
        tren.addFirst(new Vagon("vagon m", 50.5)); //vagon añadido al principio
        tren.addLast(new Vagon("vagon z", 67));//vagon añadido al final
        tren.addFirst(new Vagon("vagon p", 94.8));//vagon añadido al principio nuevamente
        System.out.println(tren);
        
        //insertamos un nuevo vagon en una posicion especifica 2
        tren.add(2, new Vagon("vagon j", 62.9));
        System.out.println("Se añadio un nuevo vagon:");
        System.out.println(tren);
        
        //eliminamos el vagon frontal y el de la posicion trasera
        System.out.println("Removemos el vagon frontal: " + tren.removeFirst());
        System.out.println("Se removio el vagon frontsl");
        System.out.println("Vagones de tren: " + tren);
        
        //removemos el vagon trasero
        System.out.println("Removemos el vagon trasero: " + tren.removeLast());
        System.out.println("Se removio el vagon trasero");
        System.out.println("Vagones de tren: " + tren);
    }
}
