# Agi QA Challenge

Este repositório foi estruturado para atender o teste técnico com dois blocos principais:

- **API tests** da Dog CEO API com **Java + Maven + JUnit 5 + Rest Assured + Jackson + JSON Schema**

## Estrutura

```text
agi-qa-challenge/
├── .github/workflows/api-tests.yml
├── api-tests/
│   ├── pom.xml
│   └── src/test/
│       ├── java/com/agi/api/
│       │   ├── client/
│       │   ├── config/
│       │   ├── model/
│       │   ├── tests/
│       │   └── utils/
│       └── resources/
│           ├── config.properties
│           └── schemas/
└── README.md
```

## 1) API tests - Dog CEO API

### Tecnologias

- Java 11
- Maven
- JUnit 5
- Rest Assured
- Jackson
- JSON Schema Validator
- AssertJ
- Allure Results
- Maven Surefire Report

### Cenários implementados

1. **Listar todas as raças com sucesso**
   - valida status code `200`
   - valida schema JSON
   - valida `status = success`
   - valida presença de raças conhecidas e sub-raças esperadas

2. **Buscar imagens de uma raça válida**
   - valida status code `200`
   - valida schema JSON
   - valida lista não vazia
   - valida formato das URLs retornadas

3. **Buscar imagens de uma raça inválida**
   - valida status code `404`
   - valida retorno de erro esperado

4. **Buscar imagem aleatória**
   - valida status code `200`
   - valida schema JSON
   - valida formato da URL da imagem

### Pré-requisitos

- Java 11+
- Maven 3.9+

### Como executar

Na pasta `api-tests`:

```bash
mvn clean test
```

Gerar relatório Surefire:

```bash
mvn surefire-report:report
```

Gerar resultados do Allure:

```bash
mvn clean test
```

Se o Allure CLI estiver instalado:

```bash
allure serve target/allure-results
```

### Configuração

Arquivo: `api-tests/src/test/resources/config.properties`

```properties
base.url=https://dog.ceo/api
valid.breed=hound
invalid.breed=breed-that-does-not-exist
```

Também é possível sobrescrever via system properties:

```bash
mvn clean test -Dbase.url=https://dog.ceo/api -Dvalid.breed=pug
```

### Relatórios gerados

- `api-tests/target/surefire-reports`
- `api-tests/target/site`
- `api-tests/target/allure-results`

### Pipeline

Foi incluído um workflow de GitHub Actions em `.github/workflows/api-tests.yml` para executar os testes automaticamente em push e pull request.

---



