
# Desafío Técnico de Automatización – OpenCart

**Java · Selenium WebDriver · TestNG · Maven · IntelliJ IDEA**

---

## 1. Introducción

Este proyecto corresponde a un **desafío técnico de automatización de pruebas funcionales** sobre la plataforma **OpenCart**, desarrollado en **Java** utilizando **Selenium WebDriver**, **TestNG** y **Maven**, con ejecución desde **IntelliJ IDEA**.

El objetivo es entregar un **framework de automatización profesional**, claro y reproducible, alineado a **principios y prácticas ISTQB**, con énfasis en:

- Selección de pruebas basada en riesgo  
- Diseño mantenible (Page Object Model)  
- Uso de datos dinámicos  
- Sincronización robusta mediante esperas explícitas  
- Generación manual de selectores estables  

---

## 2. Sistema Bajo Prueba

La aplicación bajo prueba es la tienda de demostración **OpenCart**:

- **URL base:** [https://opencart.abstracta.us/](https://opencart.abstracta.us/)  
- **Dominio funcional:** e-commerce  

### Funcionalidades principales cubiertas

- Catálogo y categorías de productos  
- Buscador global  
- Registro y autenticación de usuarios  
- Carrito de compras  
- Proceso de checkout  
- Gestión de cuenta (perfil, historial de órdenes, recuperación de contraseña)  

---

## 3. Estrategia de Testing y Enfoque ISTQB

### 3.1 Principios ISTQB Aplicados

- **Pruebas basadas en riesgo:** se priorizan funcionalidades con mayor impacto en conversión, acceso y experiencia de usuario.  
- **No es posible probarlo todo:** se seleccionan flujos críticos y representativos del negocio.  
- **Pruebas tempranas:** la automatización se enfoca en flujos core para reducir el costo de defectos en etapas posteriores.  
- **El testing depende del contexto:** el alcance se ajusta al contexto de un e-commerce de referencia.  
- **Los defectos se agrupan:** se priorizan áreas históricamente sensibles: buscador, formularios y checkout.  

---

## 4. Selección y Justificación de Flujos Automatizados

### Tabla de Casos de Prueba

| # | Caso de Prueba                   | Clase/Test                 | Objetivo                                     | Precondición                              | Pasos de Prueba                                                                   | Datos de Prueba                                       | Resultado Esperado                                                                   | Prioridad | Riesgo | Estado  |
|---|----------------------------------|----------------------------|----------------------------------------------|-------------------------------------------|-----------------------------------------------------------------------------------|-------------------------------------------------------|--------------------------------------------------------------------------------------|-----------|--------|---------|
| 1 | Búsqueda de productos (invitado) | SearchFlowTest             | Validar relevancia del buscador y navegación | Sitio cargado                             | Abrir Home → Verificar carrito → Buscar “MacBook” → Seleccionar producto → Añadir | Producto: MacBook                                     | Resultado contiene “MacBook” → Carrito actualizado → Mensaje de confirmación visible | Alta      | Media  | Exitoso |
| 2 | Registro de usuario nuevo        | RegistrationFlowTest       | Validar creación de cuenta y confirmación    | Usuario no registrado                     | Abrir registro → Completar formulario → Aceptar política → Continuar → Verificar  | Nombre: Juan · Email único (UUID)                     | Mensaje “Your Account Has Been Created” → Usuario puede iniciar sesión               | Alta      | Alta   | Exitoso |
| 3 | Checkout como invitado           | CheckoutFlowTest           | Validar acceso a checkout sin registro       | Ninguno                                   | Abrir Home → Buscar “iPhone” → Añadir al carrito → Abrir carrito → Checkout       | Producto: iPhone                                      | Página de checkout cargada → Opción “Guest Checkout” seleccionada                    | Alta      | Alta   | Exitoso |
| 4 | Login de usuario existente       | LoginFlowTest              | Validar inicio de sesión correcto            | Usuario registrado                        | Abrir login → Ingresar credenciales → Pulsar Login                                | Email: qa.existing2@example.com · Password: Passw0rd! | Página de cuenta visible → Carrito accesible                                         | Alta      | Alta   | Exitoso |
| 5 | Checkout de usuario registrado   | RegisteredCheckoutFlowTest | Validar flujo completo de compra             | Usuario registrado con productos          | Loguearse → Buscar producto → Añadir al carrito → Abrir carrito → Checkout        | Producto: iPhone                                      | Pedido confirmado → Número de orden visible → Pedido reflejado en historial          | Alta      | Alta   | Exitoso |
| 6 | Recuperación de contraseña       | PasswordRecoveryTest       | Validar recuperación de acceso               | Usuario registrado                        | Abrir login → Click “Forgotten Password” → Ingresar email → Pulsar Continue       | Email: qa.existing2@example.com                       | Mensaje de confirmación visible → Correo de recuperación recibido                    | Alta      | Alta   | Exitoso |
| 7 | Actualización de perfil          | UpdateProfileTest          | Validar modificación de datos                | Usuario registrado                        | Loguearse → Ir a “Edit Account” → Modificar datos → Guardar                       | Nombre: Juan · Apellido: Actualizado · Tel: 912345679 | Mensaje de éxito visible → Cambios persistentes tras logout/login                    | Media     | Media  | Exitoso |
| 8 | Consulta de historial de pedidos | OrderHistoryTest           | Validar visualización de pedidos             | Usuario registrado con al menos un pedido | Loguearse → Ir a “Order History”                                                  | Usuario: qa.existing2@example.com                     | Tabla visible con número de orden, fecha y estado                                    | Media     | Media  | Exitoso |

**Justificación funcional:**  
- El **buscador** es la principal puerta de entrada al catálogo.  
- El **registro y login** son prerrequisitos de múltiples flujos.  
- El **checkout** representa el mayor impacto directo en ingresos.  

---

## 5. Arquitectura y Diseño del Proyecto

### 5.1 Estructura del Proyecto

```
challenge-opencart/
├─ pom.xml
├─ testng.xml
├─ README.md
├─ src/
│   ├─ main/java/
│   │   ├─ pages/
│   │   │   ├─ HomePage.java
│   │   │   ├─ SearchResultsPage.java
│   │   │   ├─ ProductPage.java
│   │   │   ├─ RegistrationPage.java
│   │   │   ├─ CartPage.java
│   │   │   ├─ CheckoutPage.java
│   │   │   ├─ LoginPage.java
│   │   │   ├─ AccountPage.java
│   │   │   ├─ PasswordRecoveryPage.java
│   │   │   └─ OrderHistoryPage.java
│   │   └─ utils/
│   │       ├─ DriverFactory.java
│   │       └─ Config.java
│   └─ test/java/
│       ├─ tests/
│       │   ├─ SearchFlowTest.java
│       │   ├─ RegistrationFlowTest.java
│       │   ├─ CheckoutFlowTest.java
│       │   ├─ LoginFlowTest.java
│       │   ├─ RegisteredCheckoutFlowTest.java
│       │   ├─ PasswordRecoveryTest.java
│       │   ├─ UpdateProfileTest.java
│       │   └─ OrderHistoryTest.java
│       └─ data/
└─ src/test/resources/
    └─ config.properties
```

### 5.2 Patrones y Buenas Prácticas

- **Page Object Model (POM):** separación clara entre lógica de UI y pruebas.  
- **Single Responsibility:** cada clase representa una página o responsabilidad.  
- **Selectores estables:** CSS basados en atributos y jerarquía semántica.  
- **Esperas explícitas:** evita flakiness y dependencias de tiempo fijo.  
- **Datos dinámicos:** evita colisiones (ej. emails únicos con UUID).  

---

## 6. Configuración Técnica

### 6.1 Prerrequisitos

- Java JDK 17  
- IntelliJ IDEA (Community o Ultimate)  
- Maven  
- Navegador Chrome (por defecto)  
- Acceso a internet  

### 6.2 Archivo de Configuración

`src/test/resources/config.properties`

```properties
baseUrl=https://opencart.abstracta.us/
browser=chrome
implicitWait=0
explicitWait=10
```
## 7. Ejecución de las Pruebas

### 7.1 Ejecución desde IntelliJ

1. Abrir el proyecto.  
2. Clic derecho sobre `testng.xml`.  
3. Seleccionar **Run 'testng.xml'**.  

---
## 8. Alcance y Limitaciones

**Alcance definido:**
- Cobertura de flujos funcionales críticos de UI: búsqueda, registro, login, carrito, *checkout* (invitado y registrado), recuperación de contraseña, perfil y historial de pedidos.
- Automatización orientada a pruebas de regresión y smoke en entorno demo.

**Limitaciones conocidas:**
- Sin pruebas de performance, seguridad, accesibilidad o internacionalización.
- Dependencia del estado del entorno público (posibles intermitencias externas).

**Principio ISTQB aplicado – No se puede probar todo:**
- La selección se realiza con criterio de valor y riesgo, priorizando conversión y acceso.
- Se evita redundancia y se maximiza la detección temprana de defectos en flujos de alto impacto.

---
## 9. Entregable

**Contenido del repositorio:**
- Código fuente completo y estructurado según POM.
- `README.md` con justificación técnica y funcional.
- `testng.xml` orquestando flujos invitados y registrados.
- `config.properties` centralizando parámetros de ejecución.

**Ejecución reproducible:**
- Local: IntelliJ.

**Alineación ISTQB:**
- Enfoque basado en riesgo, trazabilidad y diseño mantenible.
- Principios de pruebas tempranas y dependencia del contexto aplicados.