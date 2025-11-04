package com.inventario.service;

import com.inventario.domain.Email;
import com.inventario.dto.EmailMessage;

/**
 * Clase que maneja el envío físico de correos electrónicos.
 * 
 * Esta clase separa la responsabilidad de envío físico de la lógica de negocio.
 * 
 * @author [Tu Nombre]
 * @version 2.0 (Refactorizado)
 */
public class EmailSender {
    
    /**
     * Envía un mensaje de correo electrónico.
     * 
     * En un caso real, aquí se conectaría con un servidor SMTP para enviar
     * el email. Por ahora, solo simula el envío imprimiendo en consola.
     * 
     * @param to Dirección de correo del destinatario
     * @param message Mensaje a enviar
     */
    public void send(Email to, EmailMessage message) {
        if (to == null) {
            throw new IllegalArgumentException("Email destinatario no puede ser nulo");
        }
        if (message == null) {
            throw new IllegalArgumentException("Mensaje no puede ser nulo");
        }
        
        // Simulación del envío
        System.out.println("========================================");
        System.out.println("Email enviado a: " + to.getAddress());
        System.out.println("Asunto: " + message.getSubject());
        System.out.println("Contenido:\n" + message.getBody());
        System.out.println("========================================");
        
        // En un caso real, aquí iría:
        // smtpClient.send(to.getAddress(), message.getSubject(), message.getBody());
    }
}

