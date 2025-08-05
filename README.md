# Padrões de Projeto Spring

Este projeto demonstra a aplicação de padrões de projeto utilizando Spring Boot, com integração de módulos como Spring Data JPA, Spring Web, H2 Database e OpenFeign.

## Tecnologias Utilizadas
- **Spring Boot**
- **Spring Data JPA**
- **Spring Web**
- **H2 Database** (banco de dados em memória)
- **OpenFeign** (cliente HTTP declarativo)

## Estrutura do Projeto
- `controller/` - Camada de controle (REST Controllers)
- `model/` - Entidades e repositórios JPA
- `service/` - Serviços e integrações externas

## Como Executar
1. Certifique-se de ter o Java 11+ instalado.
2. Execute o comando abaixo na raiz do projeto:
   ```bash
   ./mvnw spring-boot:run
   ```
3. O aplicativo estará disponível em `http://localhost:8080`.

## Banco de Dados
O projeto utiliza o H2 Database, acessível via navegador em `http://localhost:8080/h2-console`.
- JDBC URL: `jdbc:h2:mem:testdb`
- Usuário: `sa`
- Senha: (em branco)

## API
A API permite operações CRUD para clientes e consulta de endereços via integração com o serviço ViaCEP.

## Documentação Swagger
A documentação interativa da API está disponível via Swagger em:

- [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

Utilize este recurso para explorar e testar os endpoints da API de forma prática.
