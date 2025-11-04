package com.inventario.repository;

import com.inventario.domain.ProductId;

/**
 * Interfaz que define el contrato para el repositorio de inventario.
 * 
 * Esta interfaz separa la lógica de negocio de la persistencia de datos,
 * eliminando el antipatrón Tight Coupling y permitiendo el uso de mocks
 * en las pruebas.
 * 
 * Principio aplicado: Dependency Inversion Principle (DIP)
 * 
 * @author [Tu Nombre]
 * @version 2.0 (Refactorizado)
 */
public interface IInventoryRepository {
    
    /**
     * Actualiza el stock de un producto.
     * 
     * @param productId Identificador del producto
     * @param quantity Nueva cantidad de stock (puede ser negativa para reducir)
     */
    void updateStock(ProductId productId, int quantity);
    
    /**
     * Obtiene el stock actual de un producto.
     * 
     * @param productId Identificador del producto
     * @return Cantidad disponible en stock, o 0 si el producto no existe
     */
    int getStock(ProductId productId);
    
    /**
     * Obtiene el precio de un producto.
     * 
     * @param productId Identificador del producto
     * @return Precio del producto, o 0.0 si el producto no existe
     */
    double getPrice(ProductId productId);
    
    /**
     * Verifica si un producto existe en el inventario.
     * 
     * @param productId Identificador del producto
     * @return true si el producto existe, false en caso contrario
     */
    boolean productExists(ProductId productId);
    
    /**
     * Agrega un nuevo producto al inventario o actualiza su cantidad si ya existe.
     * 
     * @param productId Identificador del producto
     * @param quantity Cantidad a agregar
     * @param price Precio unitario del producto
     */
    void addProduct(ProductId productId, int quantity, double price);
}

