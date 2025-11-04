package com.inventario.domain;

/**
 * Enum que representa los posibles estados de una orden.
 * 
 * Esta clase elimina el uso de strings mágicos como "PENDIENTE", "FALLIDA", etc.
 * y proporciona type safety.
 * 
 * @author [Tu Nombre]
 * @version 2.0 (Refactorizado)
 */
public enum OrderStatus {
    PENDING("Pendiente"),
    PROCESSING("Procesando"),
    COMPLETED("Completada"),
    FAILED("Fallida"),
    CANCELLED("Cancelada"),
    REFUNDED("Reembolsada"),
    NOT_FOUND("No Encontrada");
    
    private final String description;
    
    OrderStatus(String description) {
        this.description = description;
    }
    
    public String getDescription() {
        return description;
    }
}

