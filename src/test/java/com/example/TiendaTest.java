package com.example;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

 class TiendaTest {

    private Tienda tienda;
    private Producto producto1;
    private Producto producto2;
    private Cliente clienteNormal;
    private Cliente clienteVip;

    @BeforeEach
    public void setUp() {
        tienda = new Tienda("MiTienda");
        producto1 = new Producto("Laptop", 800.0, 5, "electronica");
        producto2 = new Producto("Raton", 25.0, 0, "electronica");
        clienteNormal = new Cliente("Juan", "juan@email.com", "normal", 1000.0);
        clienteVip = new Cliente("Ana", "ana@email.com", "vip", 2000.0);
    }

    // CRITERIO 1 — ya estaba hecho
    @Test
    public void testPrecioConIva() {    
        assertEquals(968.0, producto1.getPrecioConIva(), 0.01);
    }

    // CRITERIO 4 — completa estos:
    @Test
     void testEstaDisponible() {
        assertTrue(producto1.estaDisponible());   // tiene stock 5
        assertFalse(producto2.estaDisponible());  // tiene stock 0
    }

    @Test
     void testCalcularDescuentoNormal() {
        // precio > 200 → descuento 10%
        assertEquals(30.0, clienteNormal.calcularDescuentoNormal(300.0), 0.01);
    }

    @Test
     void testCalcularDescuentoVip() {
        // precio > 200 → descuento 20%
        assertEquals(60.0, clienteVip.calcularDescuentoVip(300.0), 0.01);
    }

    @Test
     void testAñadirProductoSinStock() {
        Carrito carrito = new Carrito(clienteNormal);
        carrito.añadirProducto(producto2); // sin stock
        assertEquals(0, carrito.getProductos().size()); // no se añade
    }

    // Este test FALLARÁ con el código actual — es intencionado
    @Test
     void testRealizarVentaStockNegativo() {
        tienda.agregarProducto(producto1);
        tienda.registrarCliente(clienteNormal);
        tienda.realizarVenta("Laptop", "Juan", 999); // más del stock disponible
        assertTrue(producto1.getCantidad() >= 0); // el stock no puede ser negativo
    }

    // Este test FALLARÁ con el código actual — es intencionado
    @Test
     void testBuscarProductoInexistente() {
        tienda.agregarProducto(producto1);
        // No debe lanzar NullPointerException
        assertDoesNotThrow(() -> tienda.buscarProducto("ProductoQueNoExiste"));
    }
}