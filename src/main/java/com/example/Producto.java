package com.example;

/**
 * Representa un producto disponible en la tienda.
 * Contiene información sobre nombre, precio, stock y categoría.
 *
 * @author TuNombre
 * @version 1.0
 */
public class Producto {

    /** Porcentaje de IVA aplicado en España */
    private static final double IVA              = 0.21;

    /** Precio a partir del cual un producto se considera premium */
    private static final double PRECIO_PREMIUM   = 100.0;

    /** Nombre del producto */
    private String nombre;

    /** Precio base del producto sin IVA */
    private double precio;

    /** Unidades disponibles en stock */
    private int cantidad;

    /** Categoría a la que pertenece el producto */
    private String categoria;

    /**
     * Constructor que crea un nuevo producto con todos sus datos.
     *
     * @param nombre    nombre del producto
     * @param precio    precio base sin IVA
     * @param cantidad  unidades disponibles en stock
     * @param categoria categoría del producto
     */
    public Producto(String nombre, double precio, int cantidad, String categoria) {
        this.nombre    = nombre;
        this.precio    = precio;
        this.cantidad  = cantidad;
        this.categoria = categoria;
    }

    /**
     * Obtiene el nombre del producto.
     * @return nombre del producto
     */
    public String getNombre()   { return nombre;    }

    /**
     * Obtiene el precio base del producto sin IVA.
     * @return precio sin IVA
     */
    public double getPrecio()   { return precio;    }

    /**
     * Obtiene las unidades disponibles en stock.
     * @return cantidad en stock
     */
    public int getCantidad()    { return cantidad;  }

    /**
     * Obtiene la categoría del producto.
     * @return categoría del producto
     */
    public String getCategoria(){ return categoria; }

    /**
     * Establece el nombre del producto.
     * @param nombre nuevo nombre del producto
     */
    public void setNombre(String nombre)      { this.nombre    = nombre;    }

    /**
     * Establece el precio base del producto.
     * @param precio nuevo precio sin IVA
     */
    public void setPrecio(double precio)      { this.precio    = precio;    }

    /**
     * Establece las unidades disponibles en stock.
     * @param cantidad nueva cantidad en stock
     */
    public void setCantidad(int cantidad)     { this.cantidad  = cantidad;  }

    /**
     * Establece la categoría del producto.
     * @param categoria nueva categoría
     */
    public void setCategoria(String categoria){ this.categoria = categoria; }

    /**
     * Calcula el precio del producto con el IVA incluido.
     * Aplica el IVA estándar del 21%.
     *
     * @return precio final con IVA aplicado
     */
    public double getPrecioConIva() {
        return precio * (1 + IVA);
    }

    /**
     * Indica si el producto tiene unidades disponibles en stock.
     *
     * @return true si hay stock disponible, false si está agotado
     */
    public boolean estaDisponible() {
        return cantidad > 0;
    }

    /**
     * Aplica un descuento porcentual al precio base del producto.
     *
     * @param descuento porcentaje de descuento a aplicar entre 0 y 100
     * @throws IllegalArgumentException si el descuento está fuera del rango válido
     */
    public void aplicarDescuento(double descuento) {
        if (descuento < 0 || descuento >= 100) {
            throw new IllegalArgumentException("Descuento invalido: " + descuento);
        }
        precio = precio - (precio * descuento / 100);
    }

    /**
     * Genera una etiqueta formateada con la información del producto.
     * Incluye nombre, precio, categoría y estado del stock.
     *
     * @return cadena de texto con la etiqueta del producto
     */
    public String generarEtiqueta() {
        String separador = "===================";
        String tipoCategoria = precio > PRECIO_PREMIUM ? "PREMIUM" : "ESTANDAR";
        String stock         = cantidad > 0
                ? "STOCK: Disponible (" + cantidad + " uds)"
                : "STOCK: Agotado";

        return separador + "\n" +
               "PRODUCTO: "  + nombre        + "\n" +
               "PRECIO: "    + precio        + " EUR\n" +
               "CATEGORIA: " + tipoCategoria + "\n" +
               stock + "\n" +
               separador;
    }
}