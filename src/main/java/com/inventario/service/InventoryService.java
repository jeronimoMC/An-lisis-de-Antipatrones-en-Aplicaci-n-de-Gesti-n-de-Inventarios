package com.inventario.service;

import com.inventario.domain.Order;
import com.inventario.domain.ProductId;
import com.inventario.repository.IInventoryRepository;

/**
 * Servicio que gestiona la lógica de negocio relacionada con el inventario.
 * 
 * Esta clase refactorizada elimina los antipatrones:
 * - God Class: Solo se encarga de la lógica de inventario
 * - Tight Coupling: Usa interfaces en lugar de implementaciones concretas
 * - Long Method: Métodos pequeños y enfocados en una sola responsabilidad
 * 
 * Principios aplicados:
 * - Single Responsibility Principle (SRP): Solo gestiona inventario
 * - Dependency Inversion Principle (DIP): Depende de abstracciones
 * 
 * @author [Tu Nombre]
 * @version 2.0 (Refactorizado)
 */
public class InventoryService {
    
    private final IInventoryRepository repository;
    private final INotificationService notificationService;
    
    /**
     * Constructor que recibe las dependencias mediante inyección.
     * 
     * Esto permite usar mocks en las pruebas y facilita el testing.
     * 
     * @param repository Repositorio de inventario
     * @param notificationService Servicio de notificaciones
     */
    public InventoryService(IInventoryRepository repository, 
                           INotificationService notificationService) {
        if (repository == null) {
            throw new IllegalArgumentException("Repository no puede ser nulo");
        }
        if (notificationService == null) {
            throw new IllegalArgumentException("NotificationService no puede ser nulo");
        }
        
        this.repository = repository;
        this.notificationService = notificationService;
    }
    
    /**
     * Procesa una orden verificando disponibilidad y actualizando el inventario.
     * 
     * Este método refactorizado es más corto y claro que el original:
     * 1. Valida que el producto exista
     * 2. Valida que haya stock suficiente
     * 3. Actualiza el stock
     * 4. Calcula el total
     * 5. Verifica stock bajo
     * 
     * @param order La orden a procesar
     * @return true si la orden fue procesada exitosamente, false en caso contrario
     */
    public boolean processOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order no puede ser nula");
        }
        
        // Validar que el producto exista
        if (!repository.productExists(order.getProductId())) {
            notificationService.sendError(order.getCustomerEmail(), 
                "Producto no encontrado");
            return false;
        }
        
        // Validar que haya stock suficiente
        if (!hasEnoughStock(order.getProductId(), order.getQuantity())) {
            notificationService.sendError(order.getCustomerEmail(), 
                "Stock insuficiente");
            return false;
        }
        
        // Actualizar el inventario
        updateStock(order);
        
        // Calcular el total de la orden
        double unitPrice = repository.getPrice(order.getProductId());
        order.calculateTotal(unitPrice);
        
        // Verificar si el stock quedó bajo
        checkLowStock(order.getProductId());
        
        return true;
    }
    
    /**
     * Verifica si hay stock suficiente para una cantidad solicitada.
     * 
     * Método privado que extrae la lógica de validación de stock,
     * haciendo el código más legible y testeable.
     * 
     * @param productId Identificador del producto
     * @param quantity Cantidad solicitada
     * @return true si hay stock suficiente, false en caso contrario
     */
    private boolean hasEnoughStock(ProductId productId, int quantity) {
        int currentStock = repository.getStock(productId);
        return currentStock >= quantity;
    }
    
    /**
     * Actualiza el stock del inventario después de procesar una orden.
     * 
     * Método privado que encapsula la lógica de actualización de stock.
     * 
     * @param order La orden procesada
     */
    private void updateStock(Order order) {
        int currentStock = repository.getStock(order.getProductId());
        int newStock = currentStock - order.getQuantity();
        repository.updateStock(order.getProductId(), newStock);
    }
    
    /**
     * Verifica si el stock de un producto está bajo y envía alerta si es necesario.
     * 
     * Método privado que encapsula la lógica de verificación de stock bajo.
     * El umbral de stock bajo está configurado en 10 unidades.
     * 
     * @param productId Identificador del producto a verificar
     */
    private void checkLowStock(ProductId productId) {
        int stock = repository.getStock(productId);
        final int LOW_STOCK_THRESHOLD = 10;
        
        if (stock < LOW_STOCK_THRESHOLD) {
            notificationService.sendLowStockAlert(productId, stock);
        }
    }
    
    /**
     * Obtiene el stock actual de un producto.
     * 
     * @param productId Identificador del producto
     * @return Cantidad disponible en stock
     */
    public int getStock(ProductId productId) {
        return repository.getStock(productId);
    }
    
    /**
     * Obtiene el precio de un producto.
     * 
     * @param productId Identificador del producto
     * @return Precio del producto
     */
    public double getPrice(ProductId productId) {
        return repository.getPrice(productId);
    }
    
    /**
     * Agrega stock a un producto existente (útil para reembolsos).
     * 
     * @param productId Identificador del producto
     * @param quantity Cantidad a agregar
     * @param price Precio unitario del producto
     */
    public void addStock(ProductId productId, int quantity, double price) {
        if (productId == null) {
            throw new IllegalArgumentException("ProductId no puede ser nulo");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
        }
        if (price < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        
        repository.addProduct(productId, quantity, price);
    }
}

