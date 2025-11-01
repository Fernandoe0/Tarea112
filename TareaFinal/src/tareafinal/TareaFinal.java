/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tareafinal;

/**
 *
 * @author BICHO
 */
public class TareaFinal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Product p = new BasicProduct("Mouse inalámbrico", 150.00);
        
        //Aplicacion de garantía y envoltura
        Product conGarantiaYEnvoltura = new GiftWrapDecorator(new WarrantyDecorator(p));
        imprimir(conGarantiaYEnvoltura);
        
        //Aplicacion unicamente envoltura
        Product soloEnvoltura = new GiftWrapDecorator(p);
        imprimir(soloEnvoltura);
        
        //Aplicacion unicamente garantia
        Product soloGarantia = new WarrantyDecorator(p);
        imprimir(soloGarantia);
        
            AppConfig config = AppConfig.getInstance();
            System.out.println(config.getApiBaseUrl());
            
            
            Repository repo = RepositoryFactory.createRepository("remote");
            repo.getData();
    }
    
    private static void imprimir(Product producto) {
        System.out.println(producto.getDescripcion());
        System.out.printf("Total: GTQ %.2f%n", producto.getCosto());
        System.out.println("--------------------------------");
        
        
       
    }
    
    

}
