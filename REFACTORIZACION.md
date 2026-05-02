# Registro de Refactorizaciones

## Producto.java
- Línea 6: RENAME — variable 'n' → 'nombre'
- Línea 7: RENAME — variable 'p' → 'precio'
- Línea 8: RENAME — variable 'c' → 'cantidad'
- Líneas 6-9: ENCAPSULATE FIELD — hacer privados con getters/setters
- Línea 15: REPLACE MAGIC NUMBER — 1.21 → constante IVA

## Cliente.java
- Líneas 20-38: EXTRACT METHOD — unificar calcularDescuento
- Líneas 65-68: MOVE METHOD — enviarEmailConfirmacion a clase Email
- Líneas 71-77: MOVE METHOD — imprimirResumenCliente a clase Reporte

## Carrito.java
- Líneas 30-52: EXTRACT METHOD — separar calcularSubtotal, calcularDescuentoVolumen, calcularIva
- Líneas 8-10: ENCAPSULATE FIELD — hacer privados con getters/setters

## Tienda.java
- Línea 42: BUG — cambiar == por .equals() en buscarProducto
- Línea 53: BUG — cambiar == por .equals() en buscarCliente
- Líneas 40-55: EXTRACT METHOD — unificar buscarProducto y buscarCliente

## Criterio 2 completado — reglas SonarLint configuradas
## Criterio 3 completado — reglas SonarLint configuradas
## Criterio 4 completado — reglas SonarLint configuradas
## Criterio 5 completado — reglas SonarLint configuradas
## Criterio 6 completado — reglas SonarLint configuradas
## Criterio 7 completado — reglas SonarLint configuradas