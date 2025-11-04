package com.inventario.domain;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Value Object que representa una dirección de correo electrónico.
 * 
 * Esta clase encapsula la validación y el comportamiento relacionado con
 * emails, eliminando el antipatrón Primitive Obsession.
 * 
 * Características:
 * - Inmutable: Una vez creado, no puede modificarse
 * - Validación: Valida el formato del email usando expresión regular
 * - Type Safety: Previene pasar strings incorrectos donde se espera un Email
 * 
 * @author [Tu Nombre]
 * @version 2.0 (Refactorizado)
 */
public class Email {
    
    // Patrón básico para validar formato de email
    private static final Pattern EMAIL_PATTERN = 
        Pattern.compile("^[A-Za-z0-9+_.-]+@([A-Za-z0-9.-]+\\.[A-Za-z]{2,})$");
    
    private final String address;
    
    /**
     * Constructor que crea un Email validando su formato.
     * 
     * @param address La dirección de correo electrónico
     * @throws IllegalArgumentException Si el email es inválido
     */
    public Email(String address) {
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Email no puede estar vacío");
        }
        
        String trimmedAddress = address.trim().toLowerCase();
        
        if (!isValid(trimmedAddress)) {
            throw new IllegalArgumentException("Email inválido: " + address);
        }
        
        this.address = trimmedAddress;
    }
    
    /**
     * Valida el formato de una dirección de correo electrónico.
     * 
     * @param email La dirección a validar
     * @return true si el formato es válido, false en caso contrario
     */
    private boolean isValid(String email) {
        return EMAIL_PATTERN.matcher(email).matches();
    }
    
    /**
     * Obtiene la dirección de correo electrónico.
     * 
     * @return La dirección de email como String
     */
    public String getAddress() {
        return address;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Email email = (Email) o;
        return Objects.equals(address, email.address);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(address);
    }
    
    @Override
    public String toString() {
        return "Email{" + "address='" + address + '\'' + '}';
    }
}

