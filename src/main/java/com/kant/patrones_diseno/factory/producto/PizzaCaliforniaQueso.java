package com.kant.patrones_diseno.factory.producto;

import com.kant.patrones_diseno.factory.PizzaProducto;

public class PizzaCaliforniaQueso extends PizzaProducto{

    public PizzaCaliforniaQueso() {
        super();
        nombre = "Pizza Queso California";
        masa = "Masa gruesa";
        salsa = "Salsa de tomate dulce";
        ingredientes.add("Queso mozzarella");
        ingredientes.add("Queso parmesano");
        ingredientes.add("Queso azul");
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
