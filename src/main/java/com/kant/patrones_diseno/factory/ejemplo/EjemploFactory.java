package com.kant.patrones_diseno.factory.ejemplo;

import com.kant.patrones_diseno.factory.PizzaProducto;
import com.kant.patrones_diseno.factory.PizzeriaCaliforniaFactory;
import com.kant.patrones_diseno.factory.PizzeriaNewYorkFactory;
import com.kant.patrones_diseno.factory.PizzeriaZonaAbstractFactory;

public class EjemploFactory {
    public static void main(String[] args) {
        PizzeriaZonaAbstractFactory ny = new PizzeriaNewYorkFactory();
        PizzeriaZonaAbstractFactory ca = new PizzeriaCaliforniaFactory();

        PizzaProducto pizza = ca.ordenarPizza("queso");
        System.out.println("bruce ordena la pizza " + pizza.getNombre());

        pizza = ny.ordenarPizza("peperonni");
        System.out.println("tony ordena la pizza " + pizza.getNombre());

        pizza = ca.ordenarPizza("vegetariana");
        System.out.println("diana ordena la pizza " + pizza.getNombre());

        pizza = ny.ordenarPizza("vegetariana");
        System.out.println("clark ordena la pizza " + pizza.getNombre());

        pizza = ca.ordenarPizza("peperonni");
        System.out.println("barry ordena la pizza " + pizza.getNombre());

        System.out.println("Pizza " + pizza);
    }

}
