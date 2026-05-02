package com.example;

import java.util.ArrayList;

public class Carrito {

    private ArrayList<Producto> productos;
    private String estadoCarrito;
    private Cliente clienteAsociado;

    public Carrito(Cliente c) {
        this.productos = new ArrayList<>();
        this.estadoCarrito = "abierto";
        this.clienteAsociado = c;
    }

    // Getters y Setters
    public ArrayList<Producto> getProductos() {
        return productos;
    }

    public String getEstadoCarrito() {
        return estadoCarrito;
    }

    public Cliente getClienteAsociado() {
        return clienteAsociado;
    }

    public void añadirProducto(Producto p) {
        if (estadoCarrito.equals("abierto")) {
            if (p.getCantidad() > 0) {
                productos.add(p);
                System.out.println("Añadido: " + p.getNombre());
            } else {
                System.out.println("Sin stock: " + p.getNombre());
            }
        }
    }

    public double calcularTotal() {
        int numProductos = productos.size();

        double total             = calcularSubtotal();
        double descuento         = calcularDescuentoVolumen(numProductos, total);
        double totalConDescuento = total - descuento;
        double totalFinal        = calcularIva(totalConDescuento);

        System.out.println("Subtotal: "  + total);
        System.out.println("Descuento: " + descuento);
        System.out.println("TOTAL: "     + totalFinal);

        return totalFinal;
    }

    private double calcularSubtotal() {
        double total = 0;
        for (int i = 0; i < productos.size(); i++) {
            total = total + productos.get(i).getPrecio();
        }
        return total;
    }

    private double calcularDescuentoVolumen(int numProductos, double total) {
        if (numProductos >= 5 && numProductos < 10) {
            return total * 0.05;
        } else if (numProductos >= 10) {
            return total * 0.10;
        }
        return 0;
    }

    private double calcularIva(double totalConDescuento) {
        double iva = totalConDescuento * 0.21;
        return totalConDescuento + iva;
    }

    public void vaciarCarrito() {
        productos.clear();
        estadoCarrito = "vaciado";
    }

    public void cerrarCarrito() {
        estadoCarrito = "cerrado";
    }
}
