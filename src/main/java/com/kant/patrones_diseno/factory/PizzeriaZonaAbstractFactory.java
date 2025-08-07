package com.kant.patrones_diseno.factory;

abstract public class PizzeriaZonaAbstractFactory {
    /*
     * El patrón Abstract Factory proporciona una interfaz para crear familias de objetos relacionados o dependientes
     * sin especificar sus clases concretas.
     * En este caso, la clase PizzeriaZonaAbstractFactory define un método para crear productos de pizza,
     * permitiendo que las subclases implementen la creación de diferentes tipos de pizzas.
     */

    public PizzaProducto ordenarPizza(String tipo){
        PizzaProducto pizza = crearPizza(tipo);
        System.out.println("\n ====================================================== \n");
        System.out.println("\n ============== Fabricando la pizza: " + pizza.getNombre() + "================= \n");
        System.out.println("\n ====================================================== \n");


        pizza.preparar();
        pizza.cocinar();
        pizza.cortar();
        pizza.empaquetar();
        return pizza;
    };

    abstract PizzaProducto crearPizza(String tipo);
}
