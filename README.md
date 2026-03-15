# Sistema Almacén y Control de Stock

Sistema integral de control de inventario para pequeños y medianos negocios.

## Tecnologías

- Java 17
- Spring Boot 3.2
- Spring Data JPA
- H2

## Ejecutar

```bash
mvn spring-boot:run
```

API en `http://localhost:8082`

- **GET/POST** `/api/productos` – Productos
- **GET** `/api/productos/bajo-stock` – Productos con stock bajo
- **GET/POST** `/api/movimientos` – Movimientos de stock (ENTRADA, SALIDA, AJUSTE)

## Autor

Gabriela Tecuapacho Juárez – [GitHub](https://github.com/GabrielaJuarezDev)
