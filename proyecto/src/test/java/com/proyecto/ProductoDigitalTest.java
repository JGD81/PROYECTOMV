package com.proyecto;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class ProductoDigitalTest {
    
    @Test
    void CP02_descuentoEnProductoDigital(){

        ProductoDigital productoDigital = new ProductoDigital("Edición coleccionista GTAVI", 100, 20.5);
        double precioTotal = productoDigital.calcularPrecioFinal();

        assertEquals(114.95,precioTotal);

    }
}
