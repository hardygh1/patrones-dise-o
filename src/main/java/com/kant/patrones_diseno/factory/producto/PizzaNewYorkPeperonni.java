package com.kant.patrones_diseno.factory.producto;

import com.kant.patrones_diseno.factory.PizzaProducto;

public class PizzaNewYorkPeperonni extends PizzaProducto{

    public PizzaNewYorkPeperonni() {
        super();
        nombre = "Pizza Peperonni New York";
        masa = "Masa delgada a la piedra";
        salsa = "Salsa de tomate picante";
        ingredientes.add("Queso mozzarella");
        ingredientes.add("Extra Peperonni");
        ingredientes.add("Aceitunas");
    }

    
    @Override
    public void cocinar() {
        System.out.println("Cocinando por 40 min. a 90°C");
    }

    @Override
    public void cortar() {
        System.out.println("Cortando la pizza en triangulos");
    }

}
