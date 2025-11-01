/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tareafinal;

/**
 *
 * @author BICHO
 */
abstract class ProductDecorator implements Product {
    protected final Product base;
    
    protected ProductDecorator(Product base) {
        this.base = base;
    }
    
    @Override
    public String getDescripcion() {
        return base.getDescripcion();
    }
    
    @Override
    public double getCosto() {
        return base.getCosto();
    }
}
