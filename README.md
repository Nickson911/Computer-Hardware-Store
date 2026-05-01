# Computer Hardware Store (REST API)

## Требования

- Java 17
- Maven 3.9+

### Запуск из консоли

```bash
./mvnw spring-boot:run
```

Приложение стартует на `http://localhost:8080`.

## Конфигурирование

Основные настройки лежат в `src/main/resources/application.properties`:

- H2 in-memory: `spring.datasource.url=jdbc:h2:mem:hardware-store...`
- H2 Console: `http://localhost:8080/h2-console`

### H2 Console

- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:hardware-store`
- User Name: `sa`
- Password: (пусто)

## Развертывание

Docker не требуется: используется H2 in-memory (БД запускается внутри приложения).

## REST API

Базовый URL: `http://localhost:8080/api/products`

### 1) Добавление товара

`POST /api/products`

Пример (настольный компьютер):

```json
{
  "type": "DESKTOP_COMPUTER",
  "serialNumber": "SN-001",
  "manufacturer": "Dell",
  "price": 1000.00,
  "stock": 10,
  "desktopFormFactor": "DESKTOP"
}
```

При успешном добавлении вы получите (HTTP 201):

```json
{
  "id": 1,
  "type": "DESKTOP_COMPUTER",
  "serialNumber": "SN-001",
  "manufacturer": "Dell",
  "price": 1000.00,
  "stock": 10,
  "desktopFormFactor": "DESKTOP",
  "laptopSizeInches": null,
  "monitorDiagonalInches": null,
  "hardDriveCapacityGb": null
}
```

Пример (ноутбук):

```json
{
  "type": "LAPTOP",
  "serialNumber": "SN-002",
  "manufacturer": "Lenovo",
  "price": 1200.00,
  "stock": 5,
  "laptopSizeInches": 15
}
```

При успешном добавлении вы получите (HTTP 201):

```json
{
  "id": 2,
  "type": "LAPTOP",
  "serialNumber": "SN-002",
  "manufacturer": "Lenovo",
  "price": 1200.00,
  "stock": 5,
  "desktopFormFactor": null,
  "laptopSizeInches": 15,
  "monitorDiagonalInches": null,
  "hardDriveCapacityGb": null
}
```

Пример (монитор):

```json
{
  "type": "MONITOR",
  "serialNumber": "SN-003",
  "manufacturer": "Samsung",
  "price": 300.00,
  "stock": 20,
  "monitorDiagonalInches": 27.0
}
```

При успешном добавлении вы получите (HTTP 201):

```json
{
  "id": 3,
  "type": "MONITOR",
  "serialNumber": "SN-003",
  "manufacturer": "Samsung",
  "price": 300.00,
  "stock": 20,
  "desktopFormFactor": null,
  "laptopSizeInches": null,
  "monitorDiagonalInches": 27.0,
  "hardDriveCapacityGb": null
}
```

Пример (жесткий диск):

```json
{
  "type": "HARD_DRIVE",
  "serialNumber": "SN-004",
  "manufacturer": "Seagate",
  "price": 150.00,
  "stock": 50,
  "hardDriveCapacityGb": 2000
}
```

При успешном добавлении вы получите (HTTP 201):

```json
{
  "id": 4,
  "type": "HARD_DRIVE",
  "serialNumber": "SN-004",
  "manufacturer": "Seagate",
  "price": 150.00,
  "stock": 50,
  "desktopFormFactor": null,
  "laptopSizeInches": null,
  "monitorDiagonalInches": null,
  "hardDriveCapacityGb": 2000
}
```

### 2) Редактирование товара

`PUT /api/products/{id}`

Тело запроса такое же, как при создании.

Важно: в Postman нужно отправлять тело как JSON.

- Вкладка Body -> raw -> JSON
- Заголовок `Content-Type: application/json`

Пример запроса:

```json
{
  "type": "MONITOR",
  "serialNumber": "SN-003",
  "manufacturer": "Samsung",
  "price": 279.99,
  "stock": 18,
  "monitorDiagonalInches": 27.0
}
```

При успешном обновлении вы получите (HTTP 200):

```json
{
  "id": 3,
  "type": "MONITOR",
  "serialNumber": "SN-003",
  "manufacturer": "Samsung",
  "price": 279.99,
  "stock": 18,
  "desktopFormFactor": null,
  "laptopSizeInches": null,
  "monitorDiagonalInches": 27.0,
  "hardDriveCapacityGb": null
}
```

### 3) Просмотр всех существующих товаров по типу

`GET /api/products?type=DESKTOP_COMPUTER`

Возможные значения `type`:

- `DESKTOP_COMPUTER`
- `LAPTOP`
- `MONITOR`
- `HARD_DRIVE`

Пример ответа (HTTP 200):

```json
[
  {
    "id": 1,
    "type": "DESKTOP_COMPUTER",
    "serialNumber": "SN-001",
    "manufacturer": "Dell",
    "price": 1000.00,
    "stock": 10,
    "desktopFormFactor": "DESKTOP",
    "laptopSizeInches": null,
    "monitorDiagonalInches": null,
    "hardDriveCapacityGb": null
  }
]
```

### 4) Просмотр товара по идентификатору

`GET /api/products/{id}`

Пример ответа (HTTP 200):

```json
{
  "id": 1,
  "type": "DESKTOP_COMPUTER",
  "serialNumber": "SN-001",
  "manufacturer": "Dell",
  "price": 1000.00,
  "stock": 10,
  "desktopFormFactor": "DESKTOP",
  "laptopSizeInches": null,
  "monitorDiagonalInches": null,
  "hardDriveCapacityGb": null
}
```
