/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.provadv2026.unidad1._trenlogistico;

/**
 *
 * @author zunig
 */
public class Vagon {
    private String carga;
    private double peso;
    
    public Vagon(){
        
    }
    public Vagon(String carga, double peso){
        this.carga=carga;
        this.peso=peso;
    }

    public String getCarga() {
        return carga;
    }

    public void setCarga(String carga) {
        this.carga = carga;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    @Override
    public String toString() {
        return "Vagon{" + "carga=" + carga + ", peso=" + peso + '}';
    }
    
    
}
