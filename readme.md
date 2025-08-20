# ForumHub

ForumHub é uma API REST para gerenciamento de tópicos de discussão em um fórum, desenvolvida em Java com Spring Boot e MySQL. A aplicação inclui autenticação de usuários utilizando JWT, permitindo criar, consultar, atualizar e excluir tópicos de forma segura.

---

## Tecnologias utilizadas

| Tecnologia        | Uso no projeto | Vantagens | Desvantagens |
|------------------|----------------|-----------|--------------|
| **Java 17**       | Linguagem principal | Portável, robusta, ampla comunidade | Verbosidade em comparação a linguagens mais modernas |
| **Spring Boot 3** | Desenvolvimento da API REST | Simplifica configuração, integração com Spring Security e JPA | Pode gerar aplicações maiores se não otimizado |
| **Spring Security** | Autenticação e segurança | Controle de acesso, integração fácil com JWT | Curva de aprendizado para iniciantes |
| **JWT (JSON Web Token)** | Autenticação baseada em token | Permite autenticação stateless, segura e escalável | Tokens não podem ser invalidados facilmente sem estratégia adicional |
| **MySQL** | Banco de dados relacional | Estável, amplamente usado, fácil de escalar | Requer manutenção e backups regulares |
| **Hibernate / JPA** | ORM para manipulação do banco | Reduz código SQL, facilita relacionamentos entre entidades | Pode gerar queries complexas se mal utilizado |
| **IntelliJ IDEA** | IDE de desenvolvimento | Excelente suporte a Spring Boot, depuração eficiente | Requer licença para versão Ultimate |
| **Postman / Insomnia** | Testes de API | Interface amigável, facilita testes de endpoints | Não é automatizado sem scripts adicionais |

---

## Funcionalidades

- Cadastro, listagem, atualização e exclusão de tópicos.
- Validação de dados via `@Valid` e `@NotBlank`.
- Autenticação de usuários via login e senha.
- Geração e validação de token JWT.
- Controle de acesso para endpoints protegidos.
- Testes de API usando Postman ou Insomnia.

---

## Como testar a aplicação

1. **Clone o projeto:**
```bash
git clone <url-do-projeto>
cd forumhub
```
## Configure o banco de dados MySQL:

Crie um banco chamado forumhub.

Configure application.properties com suas credenciais:
```
spring.datasource.url=jdbc:mysql://localhost:3306/forumhub
spring.datasource.username=root
spring.datasource.password=1234
spring.jpa.hibernate.ddl-auto=update

jwt.secret=sua_chave_secreta
jwt.expiration=86400000
```

## Compile e rode a aplicação:

````
mvn clean install
mvn spring-boot:run
````
## Teste a API:

- faça login enviando um POST para:

````
http://localhost:8080/login
````

````
{
  "login": "usuario",
  "senha": "1234"
}
````

-Copie o token JWT retornado e use no header Authorization: Bearer <TOKEN> para acessar endpoints protegidos como:

````
GET /topicos
POST /topicos
PUT /topicos/{id}
DELETE /topicos/{id}
````

Observações

Recomenda-se usar Postman ou Insomnia para testar as requisições com JWT.

A senha dos usuários é armazenada de forma segura utilizando hash.

Para qualquer alteração no banco, pare a aplicação antes de executar migrations.