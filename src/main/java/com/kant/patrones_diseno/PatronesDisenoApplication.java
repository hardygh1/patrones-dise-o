package com.kant.patrones_diseno;

import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.kant.patrones_diseno.singleton.ConexionBDSingleton;

@SpringBootApplication
public class PatronesDisenoApplication {

	public static void main(String[] args) {

		ConexionBDSingleton conexion = null;
		// Simulamos múltiples intentos de obtener la instancia del singleton
		for (int i = 0; i < 10; i++) {
			conexion = ConexionBDSingleton.getInstancia();
			System.out.println("Instancia obtenida: " + conexion);
		}

		ConexionBDSingleton conexion1 = ConexionBDSingleton.getInstancia();
		ConexionBDSingleton conexion2 = ConexionBDSingleton.getInstancia();
		boolean sonIguales = (conexion == conexion1);
		System.out.println("¿Las dos instancias son iguales? " + sonIguales);

		//SpringApplication.run(PatronesDisenoApplication.class, args);
	}

}
