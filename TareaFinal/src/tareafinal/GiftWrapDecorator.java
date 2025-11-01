/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tareafinal;

/**
 *
 * @author BICHO
 */
public class GiftWrapDecorator extends ProductDecorator {
    private static final double COSTO_ENVOLTURA = 5.00;
    
    public GiftWrapDecorator(Product base) {
        super(base);
    }
    
    @Override
    public String getDescripcion() {
        return base.getDescripcion() + " + Envoltura regalo";
    }
    
    @Override
    public double getCosto() {
        return base.getCosto() + COSTO_ENVOLTURA;
    }
}
