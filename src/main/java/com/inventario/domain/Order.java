package com.inventario.domain;

/**
 * Clase de dominio que representa una orden en el sistema.
 * 
 * Esta clase encapsula toda la información relacionada con una orden,
 * eliminando el antipatrón Primitive Obsession y proporcionando un
 * modelo de dominio rico.
 * 
 * @author [Tu Nombre]
 * @version 2.0 (Refactorizado)
 */
public class Order {
    
    private final OrderId orderId;
    private final ProductId productId;
    private final int quantity;
    private OrderStatus status;
    private final Email customerEmail;
    private double total;
    
    /**
     * Constructor que crea una nueva orden.
     * 
     * @param orderId Identificador único de la orden
     * @param productId Identificador del producto
     * @param quantity Cantidad de productos
     * @param customerEmail Email del cliente
     */
    public Order(OrderId orderId, ProductId productId, int quantity, Email customerEmail) {
        if (orderId == null) {
            throw new IllegalArgumentException("OrderId no puede ser nulo");
        }
        if (productId == null) {
            throw new IllegalArgumentException("ProductId no puede ser nulo");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
        }
        if (customerEmail == null) {
            throw new IllegalArgumentException("Email del cliente no puede ser nulo");
        }
        
        this.orderId = orderId;
        this.productId = productId;
        this.quantity = quantity;
        this.customerEmail = customerEmail;
        this.status = OrderStatus.PENDING;
        this.total = 0.0;
    }
    
    /**
     * Calcula y establece el total de la orden basado en el precio unitario.
     * 
     * @param unitPrice Precio unitario del producto
     */
    public void calculateTotal(double unitPrice) {
        if (unitPrice < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.total = unitPrice * quantity;
    }
    
    // Getters
    public OrderId getOrderId() {
        return orderId;
    }
    
    public ProductId getProductId() {
        return productId;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public OrderStatus getStatus() {
        return status;
    }
    
    public Email getCustomerEmail() {
        return customerEmail;
    }
    
    public double getTotal() {
        return total;
    }
    
    /**
     * Establece el estado de la orden.
     * 
     * @param status Nuevo estado de la orden
     */
    public void setStatus(OrderStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("El estado no puede ser nulo");
        }
        this.status = status;
    }
    
    /**
     * Verifica si la orden está en un estado que permite cancelación.
     * 
     * @return true si la orden puede ser cancelada
     */
    public boolean canBeCancelled() {
        return status == OrderStatus.PENDING || status == OrderStatus.PROCESSING;
    }
    
    /**
     * Verifica si la orden está en un estado que permite reembolso.
     * 
     * @return true si la orden puede ser reembolsada
     */
    public boolean canBeRefunded() {
        return status == OrderStatus.COMPLETED;
    }
}

