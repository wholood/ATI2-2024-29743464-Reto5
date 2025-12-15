# Laboratorio #4: Reutilización, Refactorización y CI/CD con Azure (Reto 10) (Reto 5)

Este repositorio contiene el resultado práctico del Laboratorio #4 y el Reto 10 de la materia Aplicaciones con Tecnología de Internet II. La práctica se enfoca en la reutilización de código, la refactorización para separar responsabilidades (Patrón Controlador-Servicio) y la implementación de un flujo de Integración y Despliegue Continuo (CI/CD) utilizando GitHub Actions y Azure App Service.
##  Objetivos Alcanzados

1.  **Refactorización y Arquitectura Limpia::** Se separó la lógica de negocio de la capa de presentación. Ahora CategoryController delega la lógica compleja a CategoryService. Se estandarizaron las rutas REST incluyendo el prefijo /api para mejorar la organización y escalabilidad.
2.  **Automatización (CI/CD) con GitHub Actions::** Se configuró un pipeline de Integración Continua (CI) que compila el proyecto y ejecuta las pruebas unitarias automáticamente en cada push. 
3.  **Gestión de Dependencias y Build:** Actualización de build.gradle para incluir Lombok (reducción de código repetitivo) y configuración explícita del Toolchain de Java 17.

##  Lecciones Aprendidas y Tips

Durante la migración y configuración del entorno para el Reto 10, surgieron desafíos técnicos importantes. A continuación, las soluciones aplicadas:

### 1. Error de Toolchain en Gradle 8+
* **Problema:** Error `Toolchain download repositories have not been configured` al intentar compilar con Java 17, ya que Gradle no sabía de dónde descargarlo.
* **Solución:**
    * **Se agregó el plugin `foojay-resolver-convention` en el archivo `settings.gradle` (no en `build.gradle`) para permitir la descarga automática de JDKs.
    
    * `plugins {
    id 'org.gradle.toolchains.foojay-resolver-convention' version '0.8.0'
}`

## TODO (Mejoras Futuras)

Siguiendo la línea de mejora continua del laboratorio, se proponen las siguientes actividades:

* [ ] **Manejo Global de Excepciones**: Implementar @ControllerAdvice para capturar errores y devolver respuestas JSON estandarizadas (ej. 404 si no existe una categoría).
* [ ] **Pruebas de Integración:** Agregar tests que verifiquen el flujo completo desde el controlador hasta el servicio (usando @SpringBootTest).
* [ ] **Seguridad:** Implementar Spring Security para proteger los endpoints /api mediante autenticación básica o JWT.
---
En este repositorio encontrará los archivos fuente, la configuración del pipeline `(.github/workflows)` y el PDF con las evidencias del laboratorio.
### Mis contactos:

**Email:** eri.reisf@gmail.com

**GitHub:** https://github.com/wholood