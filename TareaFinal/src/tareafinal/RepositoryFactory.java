/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tareafinal;

/**
 *
 * @author BICHO
 */
public class RepositoryFactory {
    public static Repository createRepository(String tipo) {
        if (tipo.equalsIgnoreCase("local"))
            return new LocalRepository();
        else
            return new RemoteRepository();
    }
}
