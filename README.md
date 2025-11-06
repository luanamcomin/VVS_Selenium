# Selenium POM - Demo Web Shop

Projeto Maven em Java para automação de testes no site https://demowebshop.tricentis.com, utilizando Selenium WebDriver, JUnit 5, WebDriverManager e o padrão Page Object Model (POM).

## Pré-requisitos
- Java 11+
- Maven 3.8+
- Chrome instalado

## Como executar
```bash
mvn clean test
```

## Estrutura
- `src/main/java/pages`: Page Objects (`HomePage`, `LoginPage`, `RegisterPage`, `ProductPage`, `CartPage`)
- `src/test/java/tests`: Testes JUnit (`RegisterTest`, `LoginTest`, `SearchTest`, `AddToCartTest`, `LogoutTest`)
- `BaseTest` (em `src/test/java/tests`), com setup/teardown do WebDriver via WebDriverManager

## Notas
- Os testes usam WebDriverManager para gerenciar o ChromeDriver automaticamente.
- A URL base é `https://demowebshop.tricentis.com/`.
