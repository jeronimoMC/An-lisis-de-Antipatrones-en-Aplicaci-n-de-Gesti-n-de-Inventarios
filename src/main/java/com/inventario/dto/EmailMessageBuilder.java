package com.inventario.dto;

import com.inventario.domain.Order;
import com.inventario.domain.ProductId;

/**
 * Builder que construye mensajes de correo electrónico (DTO).
 * 
 * Esta clase elimina el antipatrón Duplicate Code centralizando
 * la construcción de mensajes de email.
 * 
 * Patrón aplicado: Builder Pattern
 * 
 * @author [Tu Nombre]
 * @version 2.0 (Refactorizado)
 */
public class EmailMessageBuilder {
    
    private String subject;
    private String body;
    
    /**
     * Constructor privado para forzar el uso de métodos estáticos de fábrica.
     */
    private EmailMessageBuilder() {
    }
    
    /**
     * Crea un builder para mensaje de confirmación de orden.
     * 
     * @param order La orden confirmada
     * @return Builder configurado con el mensaje de confirmación
     */
    public static EmailMessageBuilder createOrderConfirmation(Order order) {
        EmailMessageBuilder builder = new EmailMessageBuilder();
        builder.subject = "Confirmación de Orden";
        builder.body = String.format(
            "Su orden #%s ha sido confirmada.\n\n" +
            "Detalles de la orden:\n" +
            "Producto: %s\n" +
            "Cantidad: %d\n" +
            "Total: $%.2f\n\n" +
            "Gracias por su compra.",
            order.getOrderId().getValue(),
            order.getProductId().getValue(),
            order.getQuantity(),
            order.getTotal()
        );
        return builder;
    }
    
    /**
     * Crea un builder para mensaje de cancelación de orden.
     * 
     * @param order La orden cancelada
     * @param reason Razón de la cancelación
     * @return Builder configurado con el mensaje de cancelación
     */
    public static EmailMessageBuilder createOrderCancellation(Order order, String reason) {
        EmailMessageBuilder builder = new EmailMessageBuilder();
        builder.subject = "Cancelación de Orden";
        builder.body = String.format(
            "Su orden #%s ha sido cancelada.\n\n" +
            "Razón: %s\n\n" +
            "Si tiene alguna pregunta, por favor contacte con nuestro servicio al cliente.",
            order.getOrderId().getValue(),
            reason
        );
        return builder;
    }
    
    /**
     * Crea un builder para mensaje de alerta de stock bajo.
     * 
     * @param productId Identificador del producto
     * @param stock Cantidad actual de stock
     * @return Builder configurado con el mensaje de alerta
     */
    public static EmailMessageBuilder createLowStockAlert(ProductId productId, int stock) {
        EmailMessageBuilder builder = new EmailMessageBuilder();
        builder.subject = "Alerta de Stock Bajo";
        builder.body = String.format(
            "El producto %s tiene solo %d unidades restantes.\n\n" +
            "Por favor, considere realizar un nuevo pedido.",
            productId.getValue(),
            stock
        );
        return builder;
    }
    
    /**
     * Crea un builder para mensaje de error.
     * 
     * @param message Mensaje de error
     * @return Builder configurado con el mensaje de error
     */
    public static EmailMessageBuilder createError(String message) {
        EmailMessageBuilder builder = new EmailMessageBuilder();
        builder.subject = "Error en su Orden";
        builder.body = String.format(
            "Lo sentimos, ha ocurrido un error:\n\n%s\n\n" +
            "Por favor, intente nuevamente o contacte con nuestro servicio al cliente.",
            message
        );
        return builder;
    }
    
    /**
     * Construye el objeto EmailMessage final.
     * 
     * @return Mensaje de email construido
     */
    public EmailMessage build() {
        if (subject == null || body == null) {
            throw new IllegalStateException("El mensaje debe tener asunto y cuerpo");
        }
        return new EmailMessage(subject, body);
    }
}

