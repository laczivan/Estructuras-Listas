/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.provadv2026.unidad1._almacenpinturas;

/**
 *
 * @author zunig
 */
public class BotePinturas {
    
    private String color;
    private String marca;
    
    public BotePinturas(){
        
    }
    public BotePinturas(String color, String marca){
        this.color=color;
        this.marca=marca;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    @Override
    public String toString() {
        return "color=" + color + ", marca=" + marca;
    }
    
    
}
