package com.proyecto;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class PedidoTest {
    
    @Test
    void CP04_calculoTotalPedido(){

        Cliente cliente1 = new Cliente(1, "Pedro", "Calle larga, 9", "77777777R", "pedro@pedro.es");
        
        Pedido pedido1 = new Pedido(cliente1);
        
        Producto producto1 = new Producto("Ratón", 50);
        Producto producto2 = new Producto("Teclado", 50);

        pedido1.agregarProducto(producto1);
        pedido1.agregarProducto(producto2);

        double totalPedido1 = pedido1.calcularTotal();
        assertEquals(121,totalPedido1);

    }

    @Test
    void CP05_anadirProductoPedido(){
        
        Cliente cliente1 = new Cliente(1, "Pedro", "Calle larga, 9", "77777777R", "pedro@pedro.es");
        
        Pedido pedido1 = new Pedido(cliente1);
        
        Producto producto1 = new Producto("Ratón", 50);

        pedido1.agregarProducto(producto1);

        //Comprueba el tamaño del Array de productos
        assertEquals(1, pedido1.getProductos().size());
        //Comprueba que se ha añadido correctamente el producto elegido
        assertEquals(producto1, pedido1.getProductos().get(0));

    }

    @Test
    void CP_09_calculoPedidoSinProductos(){

        Pedido pedido = new Pedido(null);

        assertEquals(0, pedido.calcularTotal());
    }


}
