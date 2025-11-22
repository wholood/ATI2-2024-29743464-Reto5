# Laboratorio #3: TDD y Pruebas Unitarias con Spring Boot (Reto 5)

Este repositorio contiene el resultado práctico del Laboratorio #3 y el **Reto 5** de la materia *Aplicaciones con Tecnología de Internet II*. La práctica consiste en la implementación de una API REST para la gestión de Categorías, construida bajo la metodología **TDD (Test Driven Development)** y asegurando la calidad del código mediante pruebas unitarias con **JUnit 5** y **Mockito**.

## 📑 Resumen Técnico

* **Framework:** Spring Boot 3.x 
* **Lenguaje:** Java 17/21 
* **Gestor de Construcción:** Gradle 8.11 
* **Testing:** JUnit 5 (Jupiter), Mockito y JaCoCo para cobertura. 
* **Arquitectura:** MVC (Modelo - Vista - Controlador) separando capas de Servicio y Controlador. 

## 🚀 Objetivos Alcanzados

1.  **Metodología TDD:** Se aplicó el ciclo *Red-Green-Refactor*, escribiendo primero las pruebas fallidas y luego implementando la lógica necesaria para aprobarlas, garantizando que el código cumpla estrictamente con los requerimientos. 
2.  **Aislamiento de Componentes (Mocking):** Se implementaron "Dobles de prueba" (Mocks) utilizando `Mockito` para aislar el controlador del servicio, permitiendo probar la lógica de la capa web sin depender de la implementación real del negocio. 
3.  **Cobertura de Código:** Se verificó la efectividad de las pruebas mediante reportes de cobertura (Jacoco/IntelliJ Coverage), asegurando que tanto los caminos exitosos como las validaciones de datos (ID, Nombre, Descripción) estén cubiertos.

## 💡 Lecciones Aprendidas y Tips

Durante el desarrollo del reto se presentaron desafíos técnicos específicos. A continuación, comparto las soluciones a los problemas más críticos para referencia futura:

### 1. Configuración de Mockito y JUnit 5
* **Problema:** Error `NotAMockException` o `NullInsteadOfMockException` al ejecutar los tests.
* **Causa:** Intentar instanciar manualmente los servicios con `new CategoryService()` mientras se usaba la anotación `@Mock`.
* **Solución:**
    * **No usar `new`:** Dejar que Mockito gestione la creación de objetos.
    * **Anotación Clave:** Es obligatorio decorar la clase de test con `@ExtendWith(MockitoExtension.class)` para que las anotaciones `@Mock` e `@InjectMocks` funcionen.
    * **Inyección:** Usar `@InjectMocks` en el controlador (`sut`) para que Mockito inyecte automáticamente el servicio mockeado.

### 2. Entorno de Red y Gradle
* **Problema:** Fallo en la descarga de dependencias o del Toolchain de Java durante el build.
* **Solución:** Debido a restricciones de red locales, fue necesario **activar una VPN** para permitir que Gradle descargara la distribución correcta (8.11-rc-1) y las librerías de Maven Central.

### 3. Verificación de Resultados
* **Tip:** No confiar solo en la consola. Es vital revisar el reporte HTML generado en `build/reports/tests/test/index.html` para tener una visión gráfica de qué pruebas pasaron y el porcentaje de éxito. 

## ✅ TODO (Mejoras Futuras)

Siguiendo la línea de mejora continua del laboratorio, se proponen las siguientes actividades:

* [ ] **Manejo de Excepciones:** Implementar un `@ControllerAdvice` para manejar errores HTTP de forma global y testearlos unitariamente.
* [ ] **CI/CD:** Configurar un pipeline básico (ej. GitHub Actions) que ejecute `./gradlew test` en cada push.

---
### Mis contactos:

**Email:** eri.reisf@gmail.com

**GitHub:** https://github.com/wholood