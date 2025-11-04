package com.inventario.service;

import com.inventario.domain.Email;
import com.inventario.domain.Order;
import com.inventario.domain.ProductId;
import com.inventario.dto.EmailMessage;
import com.inventario.dto.EmailMessageBuilder;

/**
 * Implementación del servicio de notificaciones usando correo electrónico.
 * 
 * Esta clase refactorizada elimina los antipatrones:
 * - Long Method: Métodos pequeños y enfocados
 * - Primitive Obsession: Usa objetos de dominio (Email, Order)
 * - Duplicate Code: Usa EmailMessageBuilder para construir mensajes
 * 
 * Principios aplicados:
 * - Single Responsibility Principle (SRP): Solo gestiona notificaciones por email
 * - Dependency Inversion Principle (DIP): Implementa INotificationService
 * 
 * @author [Tu Nombre]
 * @version 2.0 (Refactorizado)
 */
public class EmailNotificationService implements INotificationService {
    
    private final EmailSender emailSender;
    private static final Email ADMIN_EMAIL = new Email("admin@inventario.com");
    
    /**
     * Constructor que recibe el servicio de envío de emails.
     * 
     * @param emailSender Servicio que realiza el envío físico de emails
     */
    public EmailNotificationService(EmailSender emailSender) {
        if (emailSender == null) {
            throw new IllegalArgumentException("EmailSender no puede ser nulo");
        }
        this.emailSender = emailSender;
    }
    
    /**
     * Envía una confirmación de orden al cliente.
     * 
     * @param order La orden que fue confirmada
     */
    @Override
    public void sendOrderConfirmation(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order no puede ser nula");
        }
        
        EmailMessage message = EmailMessageBuilder
            .createOrderConfirmation(order)
            .build();
        
        emailSender.send(order.getCustomerEmail(), message);
    }
    
    /**
     * Envía una notificación de cancelación de orden al cliente.
     * 
     * @param order La orden que fue cancelada
     * @param reason Razón de la cancelación
     */
    @Override
    public void sendOrderCancellation(Order order, String reason) {
        if (order == null) {
            throw new IllegalArgumentException("Order no puede ser nula");
        }
        if (reason == null || reason.trim().isEmpty()) {
            throw new IllegalArgumentException("La razón no puede estar vacía");
        }
        
        EmailMessage message = EmailMessageBuilder
            .createOrderCancellation(order, reason)
            .build();
        
        emailSender.send(order.getCustomerEmail(), message);
    }
    
    /**
     * Envía una alerta de stock bajo al administrador.
     * 
     * @param productId Identificador del producto con stock bajo
     * @param stock Cantidad actual de stock disponible
     */
    @Override
    public void sendLowStockAlert(ProductId productId, int stock) {
        if (productId == null) {
            throw new IllegalArgumentException("ProductId no puede ser nulo");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }
        
        EmailMessage message = EmailMessageBuilder
            .createLowStockAlert(productId, stock)
            .build();
        
        emailSender.send(ADMIN_EMAIL, message);
    }
    
    /**
     * Envía un mensaje de error al cliente.
     * 
     * @param email Email del cliente
     * @param message Mensaje de error
     */
    @Override
    public void sendError(Email email, String message) {
        if (email == null) {
            throw new IllegalArgumentException("Email no puede ser nulo");
        }
        if (message == null || message.trim().isEmpty()) {
            throw new IllegalArgumentException("El mensaje no puede estar vacío");
        }
        
        EmailMessage emailMessage = EmailMessageBuilder
            .createError(message)
            .build();
        
        emailSender.send(email, emailMessage);
    }
}

