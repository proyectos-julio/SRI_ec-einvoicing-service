# SRI e-Invoicing Service Documentation

Esta carpeta contiene la documentación técnica del microservicio gRPC de facturación electrónica del SRI (Ecuador).

## Cómo ejecutar el servicio

Este proyecto está construido con **Java**, **Quarkus** y **Gradle**. Para levantar el servicio en modo de desarrollo (con hot-reload activado), ejecuta el siguiente comando desde la raíz del proyecto (la carpeta principal `SRI_ec-einvoicing-service`):

```bash
./gradlew quarkusDev
```

Si estás en Windows (usando CMD o PowerShell), el comando sería:
```cmd
gradlew.bat quarkusDev
```

### Otros comandos útiles

- **Compilar y construir el proyecto:**
  ```bash
  ./gradlew build
  ```

- **Limpiar el proyecto:**
  ```bash
  ./gradlew clean
  ```

## Estructura de la Documentación

- [`SRI_Service_Endpoints.md`](./SRI_Service_Endpoints.md): Contiene el detalle exhaustivo de todos los endpoints gRPC disponibles en el servicio (`EcInvoicingService`), así como los parámetros necesarios para cada tipo de documento electrónico (Factura, Nota de Crédito, Nota de Débito, Liquidación de Compra, Retención).
