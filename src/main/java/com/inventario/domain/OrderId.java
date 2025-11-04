package com.inventario.domain;

import java.util.Objects;

/**
 * Value Object que representa el identificador único de una orden.
 * 
 * Esta clase encapsula la validación y el comportamiento relacionado con
 * los IDs de órdenes, eliminando el antipatrón Primitive Obsession.
 * 
 * @author [Tu Nombre]
 * @version 2.0 (Refactorizado)
 */
public class OrderId {
    
    private final String value;
    
    /**
     * Constructor que crea un OrderId validando que el valor no sea nulo o vacío.
     * 
     * @param value El identificador de la orden
     * @throws IllegalArgumentException Si el valor es nulo o vacío
     */
    public OrderId(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("OrderId no puede estar vacío");
        }
        this.value = value.trim();
    }
    
    /**
     * Obtiene el valor del identificador de la orden.
     * 
     * @return El identificador como String
     */
    public String getValue() {
        return value;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OrderId orderId = (OrderId) o;
        return Objects.equals(value, orderId.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
    
    @Override
    public String toString() {
        return "OrderId{" + "value='" + value + '\'' + '}';
    }
}

