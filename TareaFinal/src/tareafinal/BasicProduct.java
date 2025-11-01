/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tareafinal;

/**
 *
 * @author BICHO
 */
public class BasicProduct implements Product {
    private final String nombre;
    private final double precioBase;

    public BasicProduct(String nombre, double precioBase) {
        this.nombre = nombre;
        this.precioBase = precioBase;
    }
    
    
    
    @Override
    public String getDescripcion() {
        return nombre;
    }

    @Override
    public double getCosto() {
        return precioBase;
    }
    
}
