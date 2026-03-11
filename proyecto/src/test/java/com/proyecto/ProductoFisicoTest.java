package com.proyecto;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class ProductoFisicoTest {
    
    @Test
    void CP03_costeEnvioProductoFisico(){
        ProductoFisico productoFisico1 = new ProductoFisico("Memoria RAM", 100, 5);

        double precioTotal1 = productoFisico1.calcularPrecioFinal();

        assertEquals(126,precioTotal1);

    }

    @Test
    void CP07_envioNegativo(){
        ProductoFisico productoFisico1 = new ProductoFisico("Ratón", 50, -5);


        assertEquals(0, productoFisico1.getCosteEnvio());
    }
}
