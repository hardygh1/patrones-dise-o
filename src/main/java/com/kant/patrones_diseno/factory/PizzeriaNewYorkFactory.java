package com.kant.patrones_diseno.factory;

import com.kant.patrones_diseno.factory.producto.PizzaNewYorkItaliana;
import com.kant.patrones_diseno.factory.producto.PizzaNewYorkPeperonni;
import com.kant.patrones_diseno.factory.producto.PizzaNewYorkVegetariana;

public class PizzeriaNewYorkFactory extends PizzeriaZonaAbstractFactory{

    @Override
    PizzaProducto crearPizza(String tipo) {

        PizzaProducto producto = null;

        switch (tipo) {
            case "vegetariana":
                producto = new PizzaNewYorkVegetariana();
            break;
            case "peperonni":
                producto = new PizzaNewYorkPeperonni();
            break;
            case "italiana":
                producto = new PizzaNewYorkItaliana();
            break;
        }
        return producto;
    }
}
