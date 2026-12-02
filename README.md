# QA Ecommerce Automation

Automatización del flujo de ventas de [automationexercise.com](https://automationexercise.com) con **Java + Selenium WebDriver**, desarrollada como proyecto final del curso **Calidad de Software – IDAT**.

## Stack

| Herramienta | Uso |
|---|---|
| Java 11+ | Lenguaje |
| Selenium WebDriver 4 | Automatización del navegador |
| TestNG | Framework de pruebas, asserts y DataProvider |
| Maven | Dependencias y ejecución |
| WebDriverManager | Descarga automática de chromedriver / edgedriver |
| ExtentReports | Reporte HTML |
| Log4j2 | Logs de ejecución |
| Commons IO | Guardado de capturas |
| Java Faker | Datos de prueba aleatorios |

## Estructura

```
src/test/java/com/qa/ecommerce
├── base     DriverManager, BaseTest
├── config   ConfigReader
├── pages    BasePage, HomePage, LoginPage, SignupPage, AccountCreatedPage,
│            ProductPage, CartPage, CheckoutPage
├── utils    WaitUtils, ScreenshotUtils, ExtentManager, TestListener,
│            TestDataGenerator, TestUser
└── tests    UserRegistrationTest, LoginTest, NegativeLoginTest,
             CartTest, CheckoutTest, FullFlowTest
src/test/resources
├── config.properties
└── log4j2.xml
testng.xml
```

## Requisitos

- JDK 11 o superior (`java -version`)
- Maven 3.8 o superior (`mvn -version`)
- Google Chrome y/o Microsoft Edge actualizados
- Conexión a internet

## Ejecución

```bash
mvn clean test
mvn clean test -Dbrowser=chrome
mvn clean test -Dbrowser=edge
mvn clean test -Dbrowser=edge -Dheadless=true
mvn clean test -Dtest=NegativeLoginTest
```

Cualquier valor de `config.properties` se puede sobrescribir con `-Dclave=valor`.

## Configuración (`src/test/resources/config.properties`)

| Clave | Valor por defecto | Descripción |
|---|---|---|
| `base.url` | `https://automationexercise.com` | Sitio bajo prueba |
| `browser` | `chrome` | `chrome` o `edge` |
| `headless` | `false` | Ejecutar sin ventana |
| `implicit.wait` | `10` | Espera implícita (segundos) |
| `explicit.wait` | `20` | Espera explícita (segundos) |
| `page.load.timeout` | `60` | Tiempo máximo de carga de página |
| `cookie.wait` | `2` | Espera del banner de cookies |
| `block.ads` | `true` | Bloquea anuncios que tapan botones |
| `user.agent` | vacío | User-Agent personalizado opcional |

## Tests

| Clase | Tests | Qué valida |
|---|---|---|
| `UserRegistrationTest` | 1 | Registro de usuario nuevo |
| `LoginTest` | 1 | Login con credenciales válidas |
| `NegativeLoginTest` | 6 | Login fallido (DataProvider) |
| `CartTest` | 1 | Agregar productos al carrito |
| `CheckoutTest` | 1 | Checkout y pago |
| `FullFlowTest` | 1 | Flujo end-to-end completo |

Escenarios negativos:

1. Email inexistente → mensaje *Your email or password is incorrect!*
2. Email sin arroba → validación HTML5 del navegador
3. Campos vacíos → validación HTML5 del navegador
4. Solo password → validación HTML5 del navegador
5. Solo email → validación HTML5 del navegador
6. Password incorrecta → mensaje *Your email or password is incorrect!*

## Resultados

| Artefacto | Ubicación |
|---|---|
| Reporte HTML | `test-output/reports/ExtentReport.html` |
| Log | `logs/test-execution.log` |
| Capturas de fallos | `screenshots/` |

## Solución de problemas

- **SessionNotCreatedException**: actualiza el navegador o borra `~/.cache/selenium`.
- **TimeoutException**: sube `explicit.wait` en `config.properties`.
- **ElementClickInterceptedException**: verifica que `block.ads=true`.
- **Cloudflare muestra "Un momento..."**: vuelve a ejecutar o configura `user.agent` con el User-Agent real de tu navegador.

## Equipo

Erick Sumari · Alfredo Condori · Janet Toledo
