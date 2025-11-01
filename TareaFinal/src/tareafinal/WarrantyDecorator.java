/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tareafinal;

/**
 *
 * @author BICHO
 */
class WarrantyDecorator extends ProductDecorator {
    private static final double PORCENTAJE = 0.10;
   
    
    public WarrantyDecorator(Product base) {
        super(base);
    }
    
    @Override
    public String getDescripcion() {
        return base.getDescripcion() + " + Garantía extendida 10%";
    }
    
    @Override
    public double getCosto() {
        return base.getCosto() * (1.0 + PORCENTAJE);
    }
}
