package com.proyecto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

public class ProductoTest {
    
    @Test
    void CP01_CalculoCorrectoIVA(){
        Producto producto1 = new Producto("Silla gamer", 100);

        double precioTotal = producto1.calcularPrecioFinal();

        assertEquals(121, precioTotal);
    }

    @Test
    void CP06_precioNegativo(){

        Producto producto1 = new Producto("Silla gamer", -100);

        double precioTotal = producto1.calcularPrecioFinal();

        assertEquals(0, precioTotal);
    }

    @Test 
    
    void CP10_verificacionIVA(){

        Producto producto1 = new Producto("Silla gamer", 100);

        assertNotEquals(100, producto1.calcularPrecioFinal());

    }
}
