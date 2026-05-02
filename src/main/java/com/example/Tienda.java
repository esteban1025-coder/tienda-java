package com.example;

import java.util.ArrayList;

public class Tienda {

    // ✅ Atributos privados
    private String nombre;
    private ArrayList<Producto> inventario;
    private ArrayList<Cliente> clientes;
    private double dineroRecaudado;

    public Tienda(String nombre) {
        this.nombre          = nombre;
        this.inventario      = new ArrayList<>();
        this.clientes        = new ArrayList<>();
        this.dineroRecaudado = 0;
    }

    // ✅ Getters y Setters
    public String getNombre()                    { return nombre;          }
    public ArrayList<Producto> getInventario()   { return inventario;      }
    public ArrayList<Cliente> getClientes()      { return clientes;        }
    public double getDineroRecaudado()           { return dineroRecaudado; }

    public void setNombre(String nombre)         { this.nombre = nombre;   }

    public void agregarProducto(Producto p) {
        inventario.add(p);
    }

    public void registrarCliente(Cliente c) {
        clientes.add(c);
    }

    public Producto buscarProducto(String nombre) {
        Producto encontrado = null;
        for (int i = 0; i < inventario.size(); i++) {
            if (inventario.get(i).getNombre().equals(nombre)) {
                encontrado = inventario.get(i);
            }
        }
        return encontrado;
    }

    public Cliente buscarCliente(String nombre) {
        Cliente encontrado = null;
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getNombre().equals(nombre)) {
                encontrado = clientes.get(i);
            }
        }
        return encontrado;
    }

    // ✅ Criterio 3 — Extract Method: cálculo del valor separado de la presentación
    private double calcularValorInventario() {
        double valorTotal = 0;
        for (Producto p : inventario) {
            valorTotal += p.getPrecio() * p.getCantidad();
        }
        return valorTotal;
    }

    // ✅ mostrarInventario ahora solo muestra, no calcula
    public void mostrarInventario() {
        System.out.println("======= INVENTARIO DE " + nombre + " =======");
        for (Producto p : inventario) {
            System.out.println(p.getNombre()    + 
                " | Precio: "    + p.getPrecio()    +
                " | Stock: "     + p.getCantidad()  +
                " | Categoria: " + p.getCategoria());
        }
        System.out.println("Valor total inventario: " + calcularValorInventario());
        System.out.println("=========================================");
    }

   
    public String realizarVenta(String nombreProducto, String nombreCliente, int cantidad) {
        Producto p = buscarProducto(nombreProducto);
        Cliente c  = buscarCliente(nombreCliente);

        
        if (p == null || c == null) {
            return "Error: producto o cliente no encontrado";
        }
        if (p.getCantidad() < cantidad) {
            return "Error: stock insuficiente";
        }

        double totalVenta = p.getPrecio() * cantidad;

        if (c.getSaldo() < totalVenta) {
            return "Error: saldo insuficiente";
        }
        p.setCantidad(p.getCantidad() - cantidad);
        c.setSaldo(c.getSaldo() - totalVenta);
        dineroRecaudado += totalVenta;

        return "Venta realizada: " + cantidad + "x" + p.getNombre() + " por " + totalVenta + "€";
    }
}
