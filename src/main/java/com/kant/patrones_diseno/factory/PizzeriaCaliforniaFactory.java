package com.kant.patrones_diseno.factory;

import com.kant.patrones_diseno.factory.producto.PizzaCaliforniaPeperoni;
import com.kant.patrones_diseno.factory.producto.PizzaCaliforniaQueso;
import com.kant.patrones_diseno.factory.producto.PizzaCaliforniaVegetariana;

public class PizzeriaCaliforniaFactory extends PizzeriaZonaAbstractFactory{

    @Override
    PizzaProducto crearPizza(String tipo) {

    PizzaProducto producto = null;

        switch (tipo) {
            case "queso":
                producto = new PizzaCaliforniaQueso();
            break;
            case "vegetariana":
                producto = new PizzaCaliforniaVegetariana();
            break;
            case "peperonni":
                producto = new PizzaCaliforniaPeperoni();
            break;
        }
        return producto;    }

}
