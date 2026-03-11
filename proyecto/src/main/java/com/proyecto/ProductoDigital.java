package com.proyecto;

public class ProductoDigital extends Producto {
    private double tamanioDescarga;

    //Constructor
    public ProductoDigital (String nombre, double precio, double tamanioDescarga){
        super(nombre, precio);
        setTamanioDescarga(tamanioDescarga); //Corregido por test CP-08
    }

    //Getters
    public double getTamanioDescarga() {
        return tamanioDescarga;
    }

    //Setters
    public void setTamanioDescarga(double tamanioDescarga) {
        if (tamanioDescarga < 0) {
            this.tamanioDescarga = 0;
        }else{
            this.tamanioDescarga = tamanioDescarga;
        }
    }

    //Método que sobreescribe al de Producto
    @Override
    public double calcularPrecioFinal(){
        //Suponemos un 5 % de descuento para productos digitales
        double precio = super.calcularPrecioFinal() * 0.95;
        return Math.round(precio * 100.0) / 100.0; //Corregido por Test
    }
}
