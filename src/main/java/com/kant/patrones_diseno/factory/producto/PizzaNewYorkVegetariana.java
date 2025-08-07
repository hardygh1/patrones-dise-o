package com.kant.patrones_diseno.factory.producto;

import com.kant.patrones_diseno.factory.PizzaProducto;

public class PizzaNewYorkVegetariana extends PizzaProducto{

    public PizzaNewYorkVegetariana() {
        super();
        nombre = "Pizza Vegetariana New York";
        masa = "Masa integral vegana";
        salsa = "Salsa de tomate";
        ingredientes.add("Queso vegano");
        ingredientes.add("Tomate");
        ingredientes.add("Aceitunas");
        ingredientes.add("Espinaca");
        ingredientes.add("Berenjena");
    }

    
    @Override
    public void cocinar() {
        System.out.println("Cocinando por 25 min. a 150°C");
    }

    @Override
    public void cortar() {
        System.out.println("Cortando la pizza en rebanadas cuadradas");
    }

}
