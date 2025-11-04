package com.inventario.domain;

import java.util.Objects;

/**
 * Value Object que representa el identificador único de un producto.
 * 
 * Esta clase encapsula la validación y el comportamiento relacionado con
 * los IDs de productos, eliminando el antipatrón Primitive Obsession.
 * 
 * Características:
 * - Inmutable: Una vez creado, no puede modificarse
 * - Validación: Valida que el ID no sea nulo o vacío
 * - Type Safety: Previene pasar strings incorrectos donde se espera un ProductId
 * 
 * @author [Tu Nombre]
 * @version 2.0 (Refactorizado)
 */
public class ProductId {
    
    private final String value;
    
    /**
     * Constructor que crea un ProductId validando que el valor no sea nulo o vacío.
     * 
     * @param value El identificador del producto
     * @throws IllegalArgumentException Si el valor es nulo o vacío
     */
    public ProductId(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("ProductId no puede estar vacío");
        }
        this.value = value.trim();
    }
    
    /**
     * Obtiene el valor del identificador del producto.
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
        ProductId productId = (ProductId) o;
        return Objects.equals(value, productId.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
    
    @Override
    public String toString() {
        return "ProductId{" + "value='" + value + '\'' + '}';
    }
}

