/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tareafinal;

/**
 *
 * @author BICHO
 */
public class RemoteRepository implements Repository{

    @Override
    public void getData() {
        System.out.println("Obteniendo datos del servidor remoto");
    }
    
}
