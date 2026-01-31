<h1 align="center">
  Email micro service clean arch
</h1>

<p align="center">
 <img src="https://img.shields.io/static/v1?label=Social&message=@evandersondev&color=EA2027&labelColor=000000" alt="@evandersondev" />
 <img src="https://img.shields.io/static/v1?label=Tipo&message=Estudo&color=EA2027&labelColor=000000" alt="Estudo" />
</p>

Esse projeto faz parte do meu foco atual em aprofundar backend Java com Spring Boot, evoluindo cada vez mais como engenheiro de software, indo além de frameworks e olhando para arquitetura, design e qualidade de código.

## Tecnologias

- [Spring Boot](https://spring.io/projects/spring-boot)
- [Spring MVC](https://docs.spring.io/spring-framework/reference/web/webmvc.html)
- [Lombok](https://projectlombok.org/)
- [Mockito](https://site.mockito.org/)
- [Java Mail Sender](https://docs.spring.io/spring-framework/docs/current/javadoc-api/org/springframework/mail/javamail/JavaMailSender.html)
- [Bean Validation](https://docs.spring.io/spring-framework/reference/core/validation/beanvalidation.html)

## Práticas adotadas

- API REST
- Consultas com Spring Data JPA
- Injeção de Dependências
- Mocks
- Unit Tests
- Validation

## Como Executar

- Clonar repositório git
- Construir o projeto:

```
$ ./mvnw clean package
```

- Executar a aplicação:

```
$ java -jar target/email-service-uber-1.0.0.jar
```

A API poderá ser acessada em [localhost:8080](http://localhost:8080).

## API Endpoints

- Enviar email

```http
POST http://localhost:8080/api/email
Content-Type: application/json

{
    "to": "johndoe@mail.com",
    "subject": "Fazendo projeto com clean arch",
    "body": "Esse service de email foi desenvolvido usando praticas da clean arch"
}
```
