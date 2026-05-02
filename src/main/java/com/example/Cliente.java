package com.example;

public class Cliente {

    // ✅ Constantes para evitar Magic Strings
    private static final String TIPO_NORMAL   = "normal";
    private static final String TIPO_VIP      = "vip";
    private static final String TIPO_EMPLEADO = "empleado";

    // ✅ Constantes para evitar Magic Numbers
    private static final double DESCUENTO_NORMAL_BAJO   = 0.05;
    private static final double DESCUENTO_NORMAL_MEDIO  = 0.08;
    private static final double DESCUENTO_NORMAL_ALTO   = 0.10;
    private static final double DESCUENTO_VIP_BAJO      = 0.10;
    private static final double DESCUENTO_VIP_MEDIO     = 0.15;
    private static final double DESCUENTO_VIP_ALTO      = 0.20;
    private static final double DESCUENTO_EMPLEADO      = 0.30;
    private static final double PRECIO_TRAMO_BAJO       = 50.0;
    private static final double PRECIO_TRAMO_MEDIO      = 100.0;
    private static final double PRECIO_TRAMO_ALTO       = 200.0;

    // ✅ Atributos privados
    private String nombre;
    private String email;
    private String tipo;
    private double saldo;

    public Cliente(String nombre, String email, String tipo, double saldo) {
        this.nombre = nombre;
        this.email  = email;
        this.tipo   = tipo;
        this.saldo  = saldo;
    }

    // ✅ Getters y Setters
    public String getNombre() { return nombre; }
    public String getEmail()  { return email;  }
    public String getTipo()   { return tipo;   }
    public double getSaldo()  { return saldo;  }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setEmail(String email)   { this.email  = email;  }
    public void setTipo(String tipo)     { this.tipo   = tipo;   }
    public void setSaldo(double saldo)   { this.saldo  = saldo;  }

    // ✅ Criterio 3 — Extract Method: lógica de tramos extraída a un método privado
    // Ambos métodos de descuento la reutilizan en lugar de duplicar el código
    private double calcularDescuentoPorTramos(double precio,
                                               double pctBajo,
                                               double pctMedio,
                                               double pctAlto) {
        if (precio > PRECIO_TRAMO_BAJO && precio <= PRECIO_TRAMO_MEDIO) {
            return precio * pctBajo;
        } else if (precio > PRECIO_TRAMO_MEDIO && precio <= PRECIO_TRAMO_ALTO) {
            return precio * pctMedio;
        } else if (precio > PRECIO_TRAMO_ALTO) {
            return precio * pctAlto;
        }
        return 0;
    }

    // ✅ Ya no hay código duplicado — ambos usan calcularDescuentoPorTramos
    public double calcularDescuentoNormal(double precio) {
        return calcularDescuentoPorTramos(precio,
                DESCUENTO_NORMAL_BAJO,
                DESCUENTO_NORMAL_MEDIO,
                DESCUENTO_NORMAL_ALTO);
    }

    public double calcularDescuentoVip(double precio) {
        return calcularDescuentoPorTramos(precio,
                DESCUENTO_VIP_BAJO,
                DESCUENTO_VIP_MEDIO,
                DESCUENTO_VIP_ALTO);
    }

    // ✅ Criterio 3 — Extract Method: cálculo del descuento según tipo extraído
    private double calcularDescuentoSegunTipo(double totalCarrito) {
        switch (tipo) {
            case TIPO_NORMAL:
                return calcularDescuentoNormal(totalCarrito);
            case TIPO_VIP:
                return calcularDescuentoVip(totalCarrito);
            case TIPO_EMPLEADO:
                return totalCarrito * DESCUENTO_EMPLEADO;
            default:
                return 0;
        }
    }

    // ✅ procesarCompra ahora es corto y fácil de leer
    public String procesarCompra(double totalCarrito) {
        double descuentoAplicado = calcularDescuentoSegunTipo(totalCarrito);
        double totalFinal        = totalCarrito - descuentoAplicado;

        if (saldo >= totalFinal) {
            saldo = saldo - totalFinal;
            return "Compra OK. Total: " + totalFinal + ". Saldo restante: " + saldo;
        } else {
            return "Saldo insuficiente. Necesitas: " + totalFinal + " Tienes: " + saldo;
        }
    }

    // ✅ Criterio 3 — Move Method: estos métodos se mantienen aquí de momento
    // pero en una refactorización mayor se moverían a clases Email y Reporte
    public void enviarEmailConfirmacion(String detallesCompra) {
        System.out.println("Enviando email a: " + email);
        System.out.println("Asunto: Confirmacion de compra");
        System.out.println("Cuerpo: Estimado " + nombre + ", su compra: " + detallesCompra);
    }

    public void imprimirResumenCliente() {
        System.out.println("=== RESUMEN CLIENTE ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Email: "  + email);
        System.out.println("Tipo: "   + tipo);
        System.out.println("Saldo: "  + saldo);
        System.out.println("=======================");
    }
}