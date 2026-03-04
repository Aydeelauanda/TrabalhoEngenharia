# Projeto - Testes Unitários com JUnit

## 📌 Descrição

Este projeto implementa uma classe `ContaBancaria` com operações básicas:

- Depósito
- Saque
- Consulta de saldo

Foram desenvolvidos testes unitários utilizando JUnit 5, seguindo o padrão AAA (Arrange, Act, Assert).

---

## 🚀 Como Executar os Testes

Via terminal:

```bash
./gradlew test
```

No Windows:

```bash
.\gradlew test
```

Ou diretamente pelo IntelliJ:
Clique com botão direito na classe `ContaBancariaTest` → Run.

---

## 🧪 Conceitos Aplicados

- Testes unitários
- JUnit 5 (Jupiter)
- Gradle
- Tratamento de exceções
- Boas práticas de validação
- Padrão AAA (Arrange, Act, Assert)

---

## 🧠 O que é o padrão AAA?

AAA significa:

- **Arrange** → Preparação do cenário de teste
- **Act** → Execução da ação a ser testada
- **Assert** → Verificação do resultado esperado

Exemplo aplicado:

```java
// Arrange
ContaBancaria conta = new ContaBancaria();

// Act
conta.depositar(100);

// Assert
assertEquals(100, conta.consultarSaldo());
```

---

## 📈 Importância dos Testes Automatizados

Testes automatizados aumentam a confiabilidade do sistema, permitem detectar erros rapidamente e garantem que alterações futuras não quebrem funcionalidades já implementadas. Eles também servem como documentação do comportamento esperado da aplicação.