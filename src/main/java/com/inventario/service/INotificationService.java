package com.inventario.service;

import com.inventario.domain.Order;
import com.inventario.domain.ProductId;

/**
 * Interfaz que define el contrato para el servicio de notificaciones.
 * 
 * Esta interfaz permite la inversión de dependencias, eliminando el antipatrón
 * Tight Coupling. Cualquier implementación de notificaciones (Email, SMS, etc.)
 * puede implementar esta interfaz.
 * 
 * Principio aplicado: Dependency Inversion Principle (DIP)
 * 
 * @author [Tu Nombre]
 * @version 2.0 (Refactorizado)
 */
public interface INotificationService {
    
    /**
     * Envía una confirmación de orden al cliente.
     * 
     * @param order La orden que fue confirmada
     */
    void sendOrderConfirmation(Order order);
    
    /**
     * Envía una notificación de cancelación de orden al cliente.
     * 
     * @param order La orden que fue cancelada
     * @param reason Razón de la cancelación
     */
    void sendOrderCancellation(Order order, String reason);
    
    /**
     * Envía una alerta de stock bajo al administrador.
     * 
     * @param productId Identificador del producto con stock bajo
     * @param stock Cantidad actual de stock disponible
     */
    void sendLowStockAlert(ProductId productId, int stock);
    
    /**
     * Envía un mensaje de error al cliente.
     * 
     * @param email Email del cliente
     * @param message Mensaje de error
     */
    void sendError(com.inventario.domain.Email email, String message);
}

