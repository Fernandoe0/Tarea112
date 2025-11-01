/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tareafinal;

/**
 *
 * @author BICHO
 */
public class AppConfig {
    
    //Campos de configuracion
    private final String apiBaseUrl;
    private final int timeoutMs;
    private final boolean enableLogs;

    //constructor Privado que nadie pueda instanciar fuera
    private AppConfig() {
        this.apiBaseUrl = "http://localhost:8080";
        this.timeoutMs = 10000;
        this.enableLogs = true;
    }
    
    //holder: crea la instancia una sola vez
    private static final class Holder {
        private static final AppConfig INSTANCE = new AppConfig();
    }
    
    //punto único de acceso
    public static AppConfig getInstance() {
        return Holder.INSTANCE;
    }
    
    // getters clase inmutable

    public String getApiBaseUrl() {
        return apiBaseUrl;
    }

    public int getTimeoutMs() {
        return timeoutMs;
    }

    public boolean isEnableLogs() {
        return enableLogs;
    }
    
}
