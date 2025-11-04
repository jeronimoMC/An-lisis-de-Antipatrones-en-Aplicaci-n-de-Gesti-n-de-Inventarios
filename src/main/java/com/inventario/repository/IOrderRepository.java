package com.inventario.repository;

import com.inventario.domain.Order;
import com.inventario.domain.OrderId;
import com.inventario.domain.OrderStatus;

/**
 * Interfaz que define el contrato para el repositorio de órdenes.
 * 
 * Esta interfaz separa la lógica de negocio de la persistencia de datos,
 * eliminando el antipatrón Tight Coupling.
 * 
 * Principio aplicado: Dependency Inversion Principle (DIP)
 * 
 * @author [Tu Nombre]
 * @version 2.0 (Refactorizado)
 */
public interface IOrderRepository {
    
    /**
     * Guarda una orden en el repositorio.
     * 
     * @param order La orden a guardar
     */
    void save(Order order);
    
    /**
     * Busca una orden por su identificador.
     * 
     * @param orderId Identificador de la orden
     * @return La orden encontrada, o null si no existe
     */
    Order findById(OrderId orderId);
    
    /**
     * Actualiza el estado de una orden.
     * 
     * @param orderId Identificador de la orden
     * @param status Nuevo estado de la orden
     */
    void updateStatus(OrderId orderId, OrderStatus status);
}

