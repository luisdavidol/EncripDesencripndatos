# Integración Configuración de Pasarelas — `int-config`

## 1. Información General

| Campo | Valor |
|-------|-------|
| **Nombre del Servicio** | `rest-claro-ente-mpagos-int-config` |
| **Alias** | `int-config` |
| **Tipo** | Integración (INT) |
| **Framework** | Spring Boot 2.0.5.RELEASE (WAR sobre WebLogic) |
| **Java** | 1.8 |
| **Patrón** | Configuration Provider / Database Adapter |
| **Endpoints** | 2 (POST) |
| **Archivos Java** | ~36 |

## 2. Descripción Funcional

Servicio de consulta de **configuración y credenciales** de pasarelas de pago desde Oracle Database. Proporciona las credenciales de comercio (IziPay/Niubiz) necesarias para autenticar las llamadas a los gateways externos.

**Operaciones:**
1. **Validar Pasarela** (`/validaPasarela`): Determina qué pasarela (IziPay o Niubiz) debe usarse para un canal/portal específico. La asignación se configura en BD.
2. **Consultar Configuración** (`/consultarConfiguracion`): Obtiene las credenciales de comercio (usuario, clave, merchant code, etc.) para una pasarela y canal dados. Las credenciales están almacenadas con **doble encriptación** (DESede) en BD.

**Seguridad de credenciales:**
- Las credenciales se almacenan encriptadas en Oracle DB
- Se desencriptan dos veces (doble capa DESede) al consultarlas
- La llave de desencriptación está en archivo de propiedades (riesgo identificado)

## 3. Endpoints

| Endpoint | Método | Operación | Request | Response |
|----------|--------|-----------|---------|----------|
| `/validaPasarela` | POST | Determina pasarela por canal/portal | `ValidaPasarelaRequest` | `ValidaPasarelaResponse` |
| `/consultarConfiguracion` | POST | Obtiene credenciales de pasarela (desencriptadas) | `ConsultarConfiguracionRequest` | `ConsultarConfiguracionResponse` |

## 4. Arquitectura Interna

```
pe.com.claro.entreprise.pasarela.pagos.config/
├── Application.java                    # Main Spring Boot
├── ServletInitializer.java             # Config WebLogic
├── canonical/
│   ├── header/HeaderRequest.java
│   ├── request/ValidaPasarelaRequest.java, ConsultarConfiguracionRequest.java
│   ├── response/ValidaPasarelaResponse.java, ConsultarConfiguracionResponse.java
│   └── type/
├── controller/
│   └── MotorConfigController.java      # Controlador REST
├── domain/service/
│   └── MotorConfigService.java         # Lógica de validación y consulta
├── integration/
│   └── impl/
│       └── MotorPagosDao.java          # DAO: stored procedures + desencriptación
├── common/
│   ├── property/PropertiesExternos.java  # Llave de desencriptación
│   ├── util/DesencriptadorUtil.java      # Utilidad DESede (doble desencriptación)
│   └── exception/BaseException.java
└── validation/
    └── ConfigRequestValidator.java
```

## 5. Dependencias

### Base de Datos

| Componente | Tecnología | Propósito |
|------------|-----------|-----------|
| **Oracle DB** | JDBC (ojdbc8 12.2.0.1) | Tabla de configuración de pasarelas y credenciales |

## 6. Configuración

- **Encriptación**: DESede (Triple DES) con doble capa
- **Llave**: En archivo de propiedades (`llave.desencriptacion.credenciales`)
- **Ambientes**: DES/QA/PROD (archivos YML + properties.config.j2)
- **Logging**: Logback + MDC

### Propiedades Clave

| Propiedad | Descripción |
|-----------|-------------|
| `llave.desencriptacion.credenciales` | Llave para desencriptar credenciales (⚠️ en properties) |

## 7. Flujo de Operación

```
POST /validaPasarela
  1. Recibe canal y portal
  2. Consulta en BD la pasarela asignada
  3. Retorna código de pasarela (IZIPAY/NIUBIZ)

POST /consultarConfiguracion
  1. Recibe código de pasarela y canal
  2. Consulta credenciales encriptadas de BD
  3. Desencripta primera capa (DESede)
  4. Desencripta segunda capa (DESede)
  5. Retorna credenciales en claro (solo para uso interno)
```

## 8. Mejores Pendientes (Fábrica de Desarrollo)

| ID | Criticidad | Mejora |
|----|-----------|--------|
| S06-01 | ALTA | Migrar llave de desencriptación de properties a Vault o variable de entorno |
| S06-02 | MEDIA | Algoritmo DESede considerado débil. Evaluar migración a AES-256 |
| S06-03 | MEDIA | Minimizar tiempo de vida de credenciales desencriptadas en memoria |
| S06-04 | BAJA | Response retorna credenciales en claro (aceptable para uso interno) |

## 9. Mapeo Técnico

| Aspecto | Detalle |
|---------|---------|
| **Build** | Maven (`pom.xml`, parent Spring Boot 2.0.5) |
| **Deploy** | WAR en Oracle WebLogic |
| **CI/CD** | Jenkins (Jenkinsfile en raíz del módulo) |
| **Testing** | JUnit 4 + Spring Boot Test |
| **Coverage** | JaCoCo 0.8.3 |
| **DB Driver** | ojdbc8 12.2.0.1 |
| **Encryption** | DESede (Triple DES) |
| **Logging** | Logback (via SLF4J) + MDC |
