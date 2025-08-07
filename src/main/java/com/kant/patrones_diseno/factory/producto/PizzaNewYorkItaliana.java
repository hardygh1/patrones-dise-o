package com.kant.patrones_diseno.factory.producto;

import com.kant.patrones_diseno.factory.PizzaProducto;

public class PizzaNewYorkItaliana extends PizzaProducto{

    public PizzaNewYorkItaliana() {
        super();
        nombre = "Pizza Italiana New York";
        masa = "Masa gruesa";
        salsa = "Salsa de tomate italiano carne";
        ingredientes.add("Queso mozzarella");
        ingredientes.add("Jamon");
        ingredientes.add("Champiñones");
        ingredientes.add("Aceitunas");
        ingredientes.add("Choricillo");

    }

    
    @Override
    public void cocinar() {
        System.out.println("Cocinando por 30 min. a 100°C");
    }

    @Override
    public void cortar() {
        System.out.println("Cortando la pizza en triangulos");
    }

}
