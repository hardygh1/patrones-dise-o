package com.kant.patrones_diseno.factory.producto;

import com.kant.patrones_diseno.factory.PizzaProducto;

public class PizzaCaliforniaVegetariana extends  PizzaProducto{

    public PizzaCaliforniaVegetariana() {
        super();
        nombre = "Pizza Vegetariana California";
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
