# Código Refactorizado - Sistema de Gestión de Inventarios

## Estructura del Proyecto

Este proyecto sigue una arquitectura en capas con separación clara de responsabilidades:

```
src/main/java/com/inventario/
├── domain/          # Entidades de dominio y Value Objects
│   ├── ProductId.java
│   ├── Email.java
│   ├── OrderId.java
│   ├── OrderStatus.java
│   └── Order.java
├── repository/      # Interfaces de repositorio (contratos)
│   ├── IInventoryRepository.java
│   └── IOrderRepository.java
├── service/         # Lógica de negocio y servicios
│   ├── INotificationService.java
│   ├── InventoryService.java
│   ├── OrderService.java
│   ├── EmailNotificationService.java
│   └── EmailSender.java
└── dto/             # Objetos de transferencia de datos
    ├── EmailMessage.java
    └── EmailMessageBuilder.java
```

## Descripción de Paquetes

### 📦 domain/
**Entidades de dominio y Value Objects**

Contiene las clases que representan conceptos del dominio del negocio:
- `ProductId`, `OrderId`, `Email`: Value Objects que encapsulan validación
- `OrderStatus`: Enum para estados de orden
- `Order`: Entidad de dominio que representa una orden

### 📦 repository/
**Interfaces de repositorio (contratos)**

Define los contratos para acceso a datos:
- `IInventoryRepository`: Operaciones de inventario
- `IOrderRepository`: Operaciones de órdenes

Estas interfaces permiten la inversión de dependencias y facilitan el testing con mocks.

### 📦 service/
**Lógica de negocio y servicios**

Contiene la lógica de negocio del sistema:
- `INotificationService`: Interfaz para servicios de notificación
- `InventoryService`: Servicio de gestión de inventario
- `OrderService`: Servicio de gestión de órdenes
- `EmailNotificationService`: Implementación de notificaciones por email
- `EmailSender`: Clase que maneja el envío físico de emails

### 📦 dto/
**Objetos de transferencia de datos**

Contiene objetos para transferir datos entre capas:
- `EmailMessage`: DTO que representa un mensaje de email
- `EmailMessageBuilder`: Builder para construir mensajes de email

## Antipatrones Eliminados

✅ **The God Object / The Blob**: Separación de responsabilidades en servicios específicos
✅ **Spaghetti Code**: Métodos pequeños y estructurados
✅ **Cut & Paste Programming**: Código centralizado en builders y servicios
✅ **Sequential Coupling**: Uso de interfaces y inyección de dependencias
✅ **Input Kludge**: Validación en Value Objects y constructores
✅ **Hard Code**: Uso de constantes y enums en lugar de strings mágicos
✅ **Poltergeists**: Eliminación de métodos que solo pasan datos
✅ **Fantasmas**: Código muerto eliminado
✅ **Boat Anchor**: Código innecesario removido
✅ **Exception Handling**: Validación y manejo de excepciones apropiado

## Principios Aplicados

- **Single Responsibility Principle (SRP)**: Cada clase tiene una sola responsabilidad
- **Dependency Inversion Principle (DIP)**: Dependencias de abstracciones, no concreciones
- **Open/Closed Principle (OCP)**: Abierto para extensión, cerrado para modificación
- **Interface Segregation Principle (ISP)**: Interfaces específicas y pequeñas
- **DRY (Don't Repeat Yourself)**: Código centralizado y reutilizable

## Cómo Compilar y Ejecutar

Este código está organizado siguiendo la estructura estándar de Maven/Gradle:

```
src/
  main/
    java/
      com/
        inventario/
          [paquetes]
```

Para compilar, usa tu IDE favorito o desde la línea de comandos:

```bash
javac -d bin -sourcepath src/main/java src/main/java/com/inventario/**/*.java
```

## Notas

- Las implementaciones concretas de los repositorios deben crearse según las necesidades de persistencia
- El código está listo para usar frameworks de inyección de dependencias como Spring
- Todos los métodos tienen validación de parámetros nulos
- El código sigue buenas prácticas de Java y principios SOLID

