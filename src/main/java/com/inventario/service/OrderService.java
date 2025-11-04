package com.inventario.service;

import com.inventario.domain.Order;
import com.inventario.domain.OrderId;
import com.inventario.domain.OrderStatus;
import com.inventario.repository.IOrderRepository;

/**
 * Servicio que gestiona la lógica de negocio relacionada con las órdenes.
 * 
 * Esta clase refactorizada elimina los antipatrones:
 * - God Class: Solo se encarga de la gestión de órdenes
 * - Tight Coupling: Usa interfaces en lugar de implementaciones concretas
 * - Long Method: Métodos pequeños y enfocados
 * - Duplicate Code: Lógica de construcción de emails centralizada
 * - Feature Envy: No accede directamente a datos internos de otras clases
 * 
 * Principios aplicados:
 * - Single Responsibility Principle (SRP): Solo gestiona órdenes
 * - Dependency Inversion Principle (DIP): Depende de abstracciones
 * 
 * @author [Tu Nombre]
 * @version 2.0 (Refactorizado)
 */
public class OrderService {
    
    private final IOrderRepository orderRepository;
    private final InventoryService inventoryService;
    private final INotificationService notificationService;
    
    /**
     * Constructor que recibe las dependencias mediante inyección.
     * 
     * Esto permite usar mocks en las pruebas y facilita el testing.
     * 
     * @param orderRepository Repositorio de órdenes
     * @param inventoryService Servicio de inventario
     * @param notificationService Servicio de notificaciones
     */
    public OrderService(IOrderRepository orderRepository,
                       InventoryService inventoryService,
                       INotificationService notificationService) {
        if (orderRepository == null) {
            throw new IllegalArgumentException("OrderRepository no puede ser nulo");
        }
        if (inventoryService == null) {
            throw new IllegalArgumentException("InventoryService no puede ser nulo");
        }
        if (notificationService == null) {
            throw new IllegalArgumentException("NotificationService no puede ser nulo");
        }
        
        this.orderRepository = orderRepository;
        this.inventoryService = inventoryService;
        this.notificationService = notificationService;
    }
    
    /**
     * Crea una nueva orden en el sistema.
     * 
     * Este método refactorizado es más claro y enfocado:
     * 1. Procesa la orden a través del InventoryService
     * 2. Actualiza el estado según el resultado
     * 3. Guarda la orden
     * 4. Envía notificación si fue exitosa
     * 
     * @param order La orden a crear
     */
    public void createOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order no puede ser nula");
        }
        
        // Procesar la orden a través del servicio de inventario
        boolean success = inventoryService.processOrder(order);
        
        if (success) {
            // Si fue exitosa, establecer estado y guardar
            order.setStatus(OrderStatus.PROCESSING);
            orderRepository.save(order);
            
            // Enviar confirmación al cliente
            notificationService.sendOrderConfirmation(order);
        } else {
            // Si falló, marcar como fallida y guardar
            order.setStatus(OrderStatus.FAILED);
            orderRepository.save(order);
        }
    }
    
    /**
     * Cancela una orden existente.
     * 
     * Este método verifica que la orden exista y pueda ser cancelada
     * antes de proceder.
     * 
     * @param orderId Identificador de la orden a cancelar
     * @param reason Razón de la cancelación
     */
    public void cancelOrder(OrderId orderId, String reason) {
        if (orderId == null) {
            throw new IllegalArgumentException("OrderId no puede ser nulo");
        }
        if (reason == null || reason.trim().isEmpty()) {
            throw new IllegalArgumentException("La razón de cancelación no puede estar vacía");
        }
        
        Order order = orderRepository.findById(orderId);
        
        if (order == null) {
            throw new IllegalArgumentException("Orden no encontrada: " + orderId.getValue());
        }
        
        if (!order.canBeCancelled()) {
            throw new IllegalStateException(
                "La orden no puede ser cancelada en su estado actual: " + order.getStatus());
        }
        
        // Actualizar estado y guardar
        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.updateStatus(orderId, OrderStatus.CANCELLED);
        
        // Enviar notificación de cancelación
        notificationService.sendOrderCancellation(order, reason);
    }
    
    /**
     * Procesa un reembolso para una orden completada.
     * 
     * Este método refactorizado delega apropiadamente al InventoryService
     * en lugar de acceder directamente a métodos internos.
     * 
     * @param orderId Identificador de la orden a reembolsar
     */
    public void processRefund(OrderId orderId) {
        if (orderId == null) {
            throw new IllegalArgumentException("OrderId no puede ser nulo");
        }
        
        Order order = orderRepository.findById(orderId);
        
        if (order == null) {
            throw new IllegalArgumentException("Orden no encontrada: " + orderId.getValue());
        }
        
        if (!order.canBeRefunded()) {
            throw new IllegalStateException(
                "La orden no puede ser reembolsada en su estado actual: " + order.getStatus());
        }
        
        // Restaurar stock al inventario
        double unitPrice = inventoryService.getPrice(order.getProductId());
        inventoryService.addStock(
            order.getProductId(), 
            order.getQuantity(), 
            unitPrice
        );
        
        // Actualizar estado de la orden
        order.setStatus(OrderStatus.REFUNDED);
        orderRepository.updateStatus(orderId, OrderStatus.REFUNDED);
    }
    
    /**
     * Obtiene el estado actual de una orden.
     * 
     * @param orderId Identificador de la orden
     * @return Estado de la orden, o NOT_FOUND si no existe
     */
    public OrderStatus getOrderStatus(OrderId orderId) {
        if (orderId == null) {
            throw new IllegalArgumentException("OrderId no puede ser nulo");
        }
        
        Order order = orderRepository.findById(orderId);
        return order != null ? order.getStatus() : OrderStatus.NOT_FOUND;
    }
}

