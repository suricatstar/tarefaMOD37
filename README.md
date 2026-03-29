# Meu Projeto Maven

Um projeto Maven simples com Java para aprender os conceitos básicos.

## 📋 Estrutura do Projeto

```
meu-projeto/
├── pom.xml
├── .gitignore
├── README.md
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/exemplo/
    │   │       └── App.java
    │   └── resources/
    └── test/
        ├── java/
        │   └── com/exemplo/
        │       └── AppTest.java
        └── resources/
```

## 🚀 Como Usar

### 1. Compilar o Projeto
```bash
mvn clean compile
```

### 2. Executar os Testes
```bash
mvn test
```

### 3. Executar a Aplicação
```bash
mvn exec:java
```

### 4. Criar um JAR
```bash
mvn clean package
```

## 📦 Dependências

- **JUnit 4.13.2** - Framework de testes unitários
- **Java 11+** - Versão mínima do Java

## 🔧 Configurações do pom.xml

- `groupId`: com.exemplo
- `artifactId`: meu-projeto
- `version`: 1.0-SNAPSHOT
- Fonte/Alvo: Java 11

## 📝 Comandos Maven Principais

| Comando | Descrição |
|---------|-----------|
| `mvn clean` | Limpa o diretório target |
| `mvn compile` | Compila o código-fonte |
| `mvn test` | Executa os testes |
| `mvn package` | Cria um JAR do projeto |
| `mvn install` | Instala o JAR no repositório local |
| `mvn exec:java` | Executa a aplicação |

## 💡 Próximos Passos

- Adicionar mais bibliotecas ao `pom.xml`
- Criar mais classes e testes
- Explorar plugins do Maven
- Configurar CI/CD (GitHub Actions, Jenkins, etc.)

---

Criado em 29/03/2026
"# tarefaMOD37" 
