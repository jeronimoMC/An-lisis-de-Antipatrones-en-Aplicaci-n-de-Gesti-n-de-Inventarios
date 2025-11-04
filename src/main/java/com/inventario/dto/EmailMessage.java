package com.inventario.dto;

/**
 * Clase que representa un mensaje de correo electrónico (DTO).
 * 
 * Esta clase elimina el antipatrón Primitive Obsession encapsulando
 * el asunto y el cuerpo del mensaje en un objeto de transferencia de datos.
 * 
 * @author [Tu Nombre]
 * @version 2.0 (Refactorizado)
 */
public class EmailMessage {
    
    private final String subject;
    private final String body;
    
    /**
     * Constructor que crea un mensaje de email.
     * 
     * @param subject Asunto del correo
     * @param body Contenido del correo
     */
    public EmailMessage(String subject, String body) {
        if (subject == null || subject.trim().isEmpty()) {
            throw new IllegalArgumentException("El asunto no puede estar vacío");
        }
        if (body == null || body.trim().isEmpty()) {
            throw new IllegalArgumentException("El cuerpo del mensaje no puede estar vacío");
        }
        
        this.subject = subject.trim();
        this.body = body.trim();
    }
    
    public String getSubject() {
        return subject;
    }
    
    public String getBody() {
        return body;
    }
}

