/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.provadv2026.unidad1._peajeautopista;

/**
 *
 * @author zunig
 */
public class Vehiculo {
    private String placa;
    private String modelo;
    
    public Vehiculo(){
        
    }
    public Vehiculo(String placa, String modelo){
        this.modelo=modelo;
        this.placa=placa;
        
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    @Override
    public String toString() {
        return "Vehiculo{" + "placa=" + placa + ", modelo=" + modelo + '}';
    }
    
    
}
