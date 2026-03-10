package com.proyecto;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class ProductoTest {
    
    @Test
    void CP01_CalculoCorrectoIVA(){
        Producto producto = new Producto("Silla gamer", 100);

        double precioTotal = producto.calcularPrecioFinal();

        assertEquals(121, precioTotal);
    }
}
