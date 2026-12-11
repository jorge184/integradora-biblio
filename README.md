# Sistema de biblioteca integrada

Repositorio: [jorge184/integradora-biblio](https://github.com/jorge184/integradora-biblio)

Proyecto con una API principal Spring Boot, un servicio auxiliar Spring Boot para calcular multas y un bot de Telegram. El servicio principal administra autores y libros en MySQL; el bot consume sus endpoints.

## Servicios públicos y bot

| Recurso | Dirección | Función |
| --- | --- | --- |
| API principal | [https://diligent-balance-production-dd3f0e0b.up.railway.app](https://diligent-balance-production-dd3f0e0b.up.railway.app) | Autores, libros y respuesta con tarifa de multa. |
| Servicio auxiliar | [https://integradora-biblio-production.up.railway.app](https://integradora-biblio-production.up.railway.app) | Cálculo de multas por sección y días de atraso. |
| Bot | [@Integradora_Copadobot](https://t.me/Integradora_Copadobot) | Consulta libros/autores y permite agregar libros. |

MySQL está alojado en Railway. El bot se ejecuta localmente y no está desplegado como servicio de Railway.

## Componentes

- **Principal:** Spring Boot con Java 21; administra autores y libros, usa MySQL y consulta la tarifa del servicio auxiliar al devolver libros.

- **Auxiliar:** Spring Boot con Java 21; calcula multas por sección y días de atraso.

- **Bot Telegram:** Java 21, TelegramBots y `org.json`; consulta la API principal.

## Tarifas diarias de multa

| Sección | Tarifa diaria |
| --- | --- |
| GENERAL | 0.50 |
| INFANTIL | 0.25 |
| REFERENCIA | 1.00 |

El auxiliar calcula `multaTotal = multaPorDia × diasAtraso`. Ejemplo: cuatro días en GENERAL devuelven `2.00`.

## API principal

| Método | Ruta | Autenticación |
| --- | --- | --- |
| `GET` | `/api/libros` | Pública |
| `GET` | `/api/libros/{id}` | Pública |
| `GET` | `/api/autores` | Pública |
| `GET` | `/api/autores/{id}/libros` | Pública |
| `POST` | `/api/autores` | Basic Auth requerida |
| `POST` | `/api/libros` | Basic Auth requerida |

La operación del auxiliar para calcular multas tiene esta forma:

```
GET https://integradora-biblio-production.up.railway.app/api/multas/calcular?seccion=GENERAL&diasAtraso=4
```

## Credenciales de prueba de Basic Auth

```
Usuario: bibliotecario
Contraseña: bibliotecario123@
```

## Configurar y ejecutar el bot

Requisitos: Java 21, Maven e IntelliJ IDEA u otro IDE compatible con Maven.

1. Clonar el repositorio y abrir `bot-telegram` como proyecto Maven.

1. Seleccionar JDK 21 y esperar la descarga de dependencias.

1. Copiar `token.txt.example` como `token.txt` y reemplazar el contenido por el token privado del bot.

1. Copiar `credenciales.txt.example` como `credenciales.txt` y escribir las credenciales de prueba indicadas arriba, en formato `usuario:contraseña`.

1. Ejecutar

## Comandos de Telegram

- `/start` o `/ayuda`: mostrar el menú.

- `/listar`: listar los libros.

- `/buscar ID`: consultar un libro por su identificador.

- `/autores`: listar autores e identificadores.

- `/agregar título | SECCION | autorId`: agregar un libro. Usa una sección válida (`GENERAL`, `INFANTIL` o `REFERENCIA`) y un ID que exista en `/autores`.
