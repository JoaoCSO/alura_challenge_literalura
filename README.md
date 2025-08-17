# 📚 LiterAlura

Sistema de catálogo de livros desenvolvido em Java com Spring Boot que consome a API Gutendx para buscar informações sobre livros e armazena os dados em banco PostgreSQL.

## 🚀 Funcionalidades

- ✅ **Buscar livros por título** - Consulta API externa e salva no banco
- ✅ **Listar livros registrados** - Exibe todos os livros salvos
- ✅ **Listar autores registrados** - Mostra autores cadastrados
- ✅ **Consultar autores vivos por ano** - Filtra autores que estavam vivos em determinado período
- ✅ **Filtrar livros por idioma** - Busca por inglês, português, espanhol ou francês

## 🛠️ Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3.2.3**
- **Spring Data JPA**
- **PostgreSQL**
- **Jackson** (para conversão JSON)
- **Maven** (gerenciamento de dependências)
- **API Gutendx** (fonte de dados dos livros)

## 📋 Pré-requisitos

Antes de executar o projeto, certifique-se de ter instalado:

- ☕ **Java JDK 17** ou superior
- 🐘 **PostgreSQL 16** ou superior
- 🔧 **Maven** (ou use o Maven Wrapper incluído)
- 💻 **IDE** (IntelliJ IDEA, Eclipse, VS Code, etc.)

## ⚙️ Configuração do Ambiente

### 1. Configurar PostgreSQL

1. Instale o PostgreSQL
2. Acesse o terminal do PostgreSQL ou pgAdmin
3. Crie o banco de dados:
```sql
CREATE DATABASE literalura;
```

### 2. Configurar application.properties

1. Copie o arquivo `application.properties.example` para `application.properties`
2. Edite o arquivo `application.properties` com suas configurações:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/literalura
spring.datasource.username=postgres
spring.datasource.password=SUA_SENHA_AQUI
spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.format-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```

**⚠️ Importante:** Substitua `SUA_SENHA_AQUI` pela senha do seu PostgreSQL.

## 🚀 Como Executar

### Via IDE (IntelliJ, Eclipse)
1. Clone o repositório
2. Importe o projeto na sua IDE
3. Configure o `application.properties` conforme explicado acima
4. Execute a classe `LiteraluraApplication.java`

### Via Terminal
```bash
# Clone o repositório
git clone https://github.com/JoaoCSO/alura_challenge_literalura.git

# Entre na pasta do projeto
cd alura_challenge_literalura

# Execute o projeto
./mvnw spring-boot:run
```

## 📖 Como Usar

Após executar o projeto, você verá o menu principal:

```
===== LITERALURA =====
1 - Buscar livro pelo título
2 - Listar livros registrados
3 - Listar autores registrados
4 - Listar autores vivos em determinado ano
5 - Listar livros em um determinado idioma
0 - Sair
======================
```

### Exemplos de Uso

**🔍 Buscar livro:**
- Digite `1` → Digite "Pride and Prejudice" → O sistema buscará na API e salvará no banco

**📋 Listar livros:**
- Digite `2` → Exibirá todos os livros salvos no banco

**👤 Consultar autores vivos:**
- Digite `4` → Digite um ano (ex: 1800) → Mostrará autores vivos naquele ano

**🌍 Filtrar por idioma:**
- Digite `5` → Escolha o idioma → Exibirá livros no idioma selecionado

## 🏗️ Estrutura do Projeto

```
src/
├── main/
│   ├── java/com/literalura/
│   │   ├── LiteraluraApplication.java     # Classe principal
│   │   ├── model/                         # Entidades e DTOs
│   │   │   ├── Autor.java
│   │   │   ├── Livro.java
│   │   │   ├── DadosAutor.java
│   │   │   ├── DadosLivro.java
│   │   │   └── DadosResposta.java
│   │   ├── repository/                    # Repositórios JPA
│   │   │   ├── AutorRepository.java
│   │   │   └── LivroRepository.java
│   │   ├── service/                       # Serviços
│   │   │   ├── ConsumoApi.java
│   │   │   └── ConverteDados.java
│   │   └── principal/                     # Interface do usuário
│   │       └── Principal.java
│   └── resources/
│       ├── application.properties.example
│       └── application.properties
└── pom.xml
```

## 🔄 API Utilizada

Este projeto consome a [**Gutendx API**], que fornece acesso gratuito a mais de 60.000 livros do Projeto Gutenberg.

## 🗃️ Banco de Dados

O sistema cria automaticamente as seguintes tabelas:

- **autores**: Armazena informações dos autores
- **livros**: Armazena informações dos livros com referência ao autor

### Relacionamentos
- Um autor pode ter vários livros (OneToMany)
- Um livro pertence a um autor (ManyToOne)

## 🐛 Solução de Problemas Comuns

### Erro de conexão com banco
```
Connection refused ou password authentication failed
```
**Solução:** Verifique se o PostgreSQL está rodando e se a senha no `application.properties` está correta.

### Dependências não encontradas
```
Cannot resolve symbol 'springframework'
```
**Solução:** Execute `./mvnw clean install` ou atualize as dependências Maven na sua IDE.

### API não responde
```
Livro não encontrado
```
**Solução:** Verifique sua conexão com a internet e tente com termos de busca mais específicos.

## 🤝 Contribuição

1. Faça um fork do projeto
2. Crie uma branch para sua feature (`git checkout -b feature/nova-funcionalidade`)
3. Commit suas mudanças (`git commit -am 'Adiciona nova funcionalidade'`)
4. Push para a branch (`git push origin feature/nova-funcionalidade`)
5. Abra um Pull Request

## 👨‍💻 Autor

Desenvolvido como parte do desafio LiterAlura.

---

⭐ **Se este projeto foi útil para você, considere dar uma estrela no repositório!**