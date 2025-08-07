package com.kant.patrones_diseno.singleton;

public class ConexionBDSingleton {

    /* 
     * El patrón Singleton asegura que una clase tenga una única instancia y proporciona un punto de acceso global 
     * a ella.
     * En este caso, la clase ConexionBDSingleton representa una conexión a una base de datos que debe ser única
     * y compartida en toda la aplicación.
     * 
    */

    private static ConexionBDSingleton instancia;

    private ConexionBDSingleton() {
        // Constructor privado para evitar instanciación externa
        System.out.println("Conexión a la base de datos establecida.");
    }

    public static ConexionBDSingleton getInstancia() {
        if (instancia == null) {
            instancia = new ConexionBDSingleton();
        }
        return instancia;
    }

}
