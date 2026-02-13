/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.provadv2026.unidad1._peajeautopista;

import java.util.LinkedList;
import java.util.Queue;

/**
 *
 * @author zunig
 */
public class ControlPeaje {
    public static void main(String[] args) {
        //creamos cola de vehiculos
        Queue<Vehiculo> filapeaje = new LinkedList<>();
        
        //add u offer agrega al final de la fila
        filapeaje.add(new Vehiculo("AF5-8JU", "Ford"));
        filapeaje.add(new Vehiculo("JU7-0PT", "Toyota"));
        filapeaje.add(new Vehiculo("GU8-90R", "Ferrari"));
        filapeaje.add(new Vehiculo("DU4-67D", "Honda"));
        filapeaje.add(new Vehiculo("JOR-56A", "Kia"));
        
        //mostrar el vehiculo que esta justo frente a la cabina con peek
        if(!filapeaje.isEmpty()){
            //peek mira quien mas tiempo lleva en la fila
            System.out.println("Vehiculo que esta al frente: " + filapeaje.peek());
            
            
        }
        //cobramos y damos salida uno a uno con poll
        while(!filapeaje.isEmpty()){
            //atiende y retira al primero de la fila
            Vehiculo vehiculosaliendo = filapeaje.poll();
            System.out.println("Cobro realizado a : " + vehiculosaliendo.getPlaca());
        }
        
        
    }
    
}