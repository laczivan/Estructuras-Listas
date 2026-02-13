/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.provadv2026.unidad1._almacenpinturas;

import java.util.Stack;

/**
 *
 * @author zunig
 */
public class GestionAlmacen {
    public static void main(String[] args) {
        //creamos nuestro arreglo (estante) usando una pila (stacj)
    Stack<BotePinturas> estante = new Stack<>();
    
    //agregamos colores al estante con push
    //push coloca el bote encima de la pila
    estante.push(new BotePinturas("Rojo", "Comex"));
    estante.push(new BotePinturas("Amarillo", "Comex"));
    estante.push(new BotePinturas("Azul","Comex"));
    estante.push(new BotePinturas("Morado","Comex"));
        
    //con peek veremos cual es el color que se usara a continuacion
    //peek solo mira el bote superior, que fue el ultimo en entrar, sin quitarlo
    if(!estante.isEmpty()){
        System.out.println("Se va a usar: " +estante.peek());
    }
    while(!estante.isEmpty()){
        //pop retira el bote superior, el ultimo en entrar
        BotePinturas boteactual = estante.pop();
        System.out.println("Pintando con el color:" + boteactual.getColor());
    }
        System.out.println("Se ha usado toda la pintura, el estante esta vacio:(");
        
    }
}