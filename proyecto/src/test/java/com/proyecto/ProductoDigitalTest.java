package com.proyecto;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class ProductoDigitalTest {
    
    @Test
    void CP02_descuentoEnProductoDigital(){

        ProductoDigital productoDigital1 = new ProductoDigital("Edición coleccionista GTAVI", 100, 20.5);
        double precioTotal1 = productoDigital1.calcularPrecioFinal();

        assertEquals(114.95,precioTotal1);

    }

    @Test
    void CP08_tamanioDescargaNegativo(){

        ProductoDigital productoDigital1 = new ProductoDigital("Edición coleccionista GTAVI", 100, -10);

        assertEquals(0, productoDigital1.getTamanioDescarga());

    }
}
