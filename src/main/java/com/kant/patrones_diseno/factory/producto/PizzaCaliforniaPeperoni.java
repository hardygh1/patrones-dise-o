package com.kant.patrones_diseno.factory.producto;

import com.kant.patrones_diseno.factory.PizzaProducto;

public class PizzaCaliforniaPeperoni extends PizzaProducto{

    public PizzaCaliforniaPeperoni() {
        super();
        nombre = "Pizza Peperoni California";
        masa = "Masa gruesa";
        salsa = "Salsa de tomate dulce";
        ingredientes.add("Queso mozzarella");
        ingredientes.add("Rodajas de peperoni");
        ingredientes.add("Aceitunas negras");
        ingredientes.add("Pimiento morron");
    }

    
    @Override
    public void cocinar() {
        System.out.println("Cocinando por 30 min. a 80°C");
    }

    @Override
    public void cortar() {
        System.out.println("Cortando la pizza en cuadros");
    }

}
