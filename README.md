# 🧠 Design Patterns in Java

> Implementaciones prácticas de patrones de diseño en Java, organizadas por nivel de complejidad y categoría.

**Autor:** Daniel Jaramillo · Java Backend Developer  
**Repositorio:** `Design-Patterns`

---

## 📋 Tabla de Contenido

- [¿Qué son los patrones de diseño?](#-qué-son-los-patrones-de-diseño)
- [Estructura del repositorio](#-estructura-del-repositorio)
- [Patrones Básicos](#-patrones-básicos)
- [Patrones Intermedios](#-patrones-intermedios-próximamente)
- [Patrones Avanzados](#-patrones-avanzados-próximamente)
- [Cómo ejecutar los ejemplos](#-cómo-ejecutar-los-ejemplos)
- [Tecnologías](#-tecnologías)

---

## 💡 ¿Qué son los patrones de diseño?

Los patrones de diseño son **soluciones reutilizables a problemas comunes** en el desarrollo de software. No son código copiable directamente, sino plantillas que describen cómo resolver un problema de manera flexible y escalable.

Se dividen en tres categorías:

| Categoría | Descripción |
|---|---|
| 🟣 **Creacionales** | Controlan cómo se crean los objetos |
| 🔵 **Estructurales** | Definen cómo se componen las clases y objetos |
| 🟡 **Comportamentales** | Gestionan la comunicación entre objetos |

---

## 📁 Estructura del repositorio

```
Design-Patterns/
│
├── src/
│   ├── singleton/
│   ├── factoryMethod/
│   ├── builder/
│   ├── strategy/
│   ├── observer/
│   └── decorator/
│
└── README.md
```

---

## ✅ Patrones Básicos

### 🟣 1. Singleton — Creacional
> Garantiza que una clase tenga **una única instancia** y proporciona un punto de acceso global.

**Problema que resuelve:** Evita múltiples instancias de objetos que deben ser únicos como configuraciones, loggers o conexiones a base de datos.

**Ejercicio implementado:** Gestor de configuración de aplicación con soporte para `resetConfig()`.

**Conceptos clave:**
- Constructor privado
- Variable estática de instancia
- Método `getInstance()`

📂 [`src/singleton/`](./src/singleton/)

---

### 🟣 2. Factory Method — Creacional
> Define una interfaz para crear objetos, permitiendo a las subclases **decidir qué clase instanciar**.

**Problema que resuelve:** Elimina los `new` dispersos por el código y centraliza la creación de objetos, facilitando la extensión sin modificar código existente.

**Ejercicio implementado:** Sistema de pagos con métodos Tarjeta, PayPal y Nequi, usando `enum` para tipado seguro.

**Conceptos clave:**
- Interfaz del producto
- Clases concretas
- Clase Factory con método estático
- `enum` para tipos seguros

📂 [`src/factoryMethod/`](./src/factoryMethod/)

---

### 🟣 3. Builder — Creacional
> Separa la **construcción de objetos complejos** de su representación final.

**Problema que resuelve:** Evita constructores con demasiados parámetros y permite crear objetos paso a paso con valores opcionales y validaciones.

**Ejercicio implementado:** Configurador de computadoras a medida con validación de campos obligatorios (procesador y RAM).

**Conceptos clave:**
- Clase interna estática `Builder`
- Encadenamiento de métodos (`method chaining`)
- Constructor privado en la clase principal
- Método `build()` con validaciones

📂 [`src/builder/`](./src/builder/)

---

### 🟡 4. Strategy — Comportamental
> Define una familia de algoritmos y los hace **intercambiables en tiempo de ejecución**.

**Problema que resuelve:** Elimina condicionales gigantes (`if/else`, `switch`) para seleccionar comportamientos, haciendo el código abierto a extensión y cerrado a modificación.

**Ejercicio implementado:** Sistema de ordenamiento con BubbleSort, SelectionSort y el sort nativo de Java, midiendo el tiempo de ejecución de cada estrategia.

**Conceptos clave:**
- Interfaz de estrategia
- Clases de estrategia concretas
- Clase `Context` que delega en la estrategia
- Intercambio en tiempo de ejecución

📂 [`src/strategy/`](./src/strategy/)

---

### 🟡 5. Observer — Comportamental
> Notifica automáticamente a múltiples objetos cuando **otro objeto cambia de estado**.

**Problema que resuelve:** Desacopla al emisor de eventos de sus receptores, permitiendo que cada receptor decida cómo reaccionar sin que el emisor lo sepa.

**Ejercicio implementado:** Sistema de seguimiento de pedidos donde Cocina, Repartidor y Cliente reciben solo las notificaciones relevantes a su rol. Incluye un `EstadisticasObserver` que mide tiempos entre estados.

**Conceptos clave:**
- Interfaces `Observer` y `Subject`
- Lista de observers en el Subject
- Filtrado por estado en cada Observer
- `enum` para los estados

📂 [`src/observer/`](./src/observer/)

---

### 🔵 6. Decorator — Estructural
> Añade funcionalidades a objetos **dinámicamente** sin modificar su clase original.

**Problema que resuelve:** Evita la explosión de subclases cuando se necesitan múltiples combinaciones de comportamientos. Las funcionalidades se apilan como capas.

**Ejercicio implementado:** Sistema de transformaciones de texto encadenadas: recortar espacios, convertir a mayúsculas, cifrar con ROT13, agregar bordes y contar palabras.

**Conceptos clave:**
- Interfaz del componente
- Clase decoradora abstracta
- Decoradores concretos encadenables
- Delegación al componente envuelto

📂 [`src/decorator/`](./src/decorator/)

---

## 🔜 Patrones Intermedios *(Próximamente)*

| # | Patrón | Categoría | Estado |
|---|---|---|---|
| 7 | Adapter | 🔵 Estructural | 🔲 Pendiente |
| 8 | Facade | 🔵 Estructural | 🔲 Pendiente |
| 9 | Command | 🟡 Comportamental | 🔲 Pendiente |
| 10 | Template Method | 🟡 Comportamental | 🔲 Pendiente |
| 11 | Prototype | 🟣 Creacional | 🔲 Pendiente |

---

## 🔜 Patrones Avanzados *(Próximamente)*

| # | Patrón | Categoría | Estado |
|---|---|---|---|
| 12 | Abstract Factory | 🟣 Creacional | 🔲 Pendiente |
| 13 | State | 🟡 Comportamental | 🔲 Pendiente |
| 14 | Chain of Responsibility | 🟡 Comportamental | 🔲 Pendiente |
| 15 | Mediator | 🟡 Comportamental | 🔲 Pendiente |
| 16 | Composite | 🔵 Estructural | 🔲 Pendiente |
| 17 | Visitor | 🟡 Comportamental | 🔲 Pendiente |

---

## ▶️ Cómo ejecutar los ejemplos

**Requisitos:**
- Java 11 o superior
- IDE recomendado: IntelliJ IDEA

**Pasos:**
1. Clona el repositorio
```bash
git clone https://github.com/danniiel/Design-Patterns.git
```
2. Abre el proyecto en tu IDE
3. Navega al patrón que quieres ejecutar
4. Ejecuta la clase `Main.java` de cada paquete

---

## 🛠️ Tecnologías

![Java](https://img.shields.io/badge/Java-11+-orange?style=flat&logo=java)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJ_IDEA-000000?style=flat&logo=intellij-idea)

---

## 📈 Progreso

```
Básicos      ██████████████████████████ 6/6  ✅
Intermedios  ░░░░░░░░░░░░░░░░░░░░░░░░░░ 0/5  🔲
Avanzados    ░░░░░░░░░░░░░░░░░░░░░░░░░░ 0/6  🔲
```

---

> *"Los patrones de diseño no son recetas mágicas, son vocabulario compartido entre desarrolladores."*

**Daniel Jaramillo** · Java Backend Developer
