# Crud

This module store the interface needed to create generics [CRUD] controllers.

To create a controller, one need:

- A [IModel][Code IModel], which is the object that is going to be stored,
- A [Repository][Code Repository], which are the operation that can be done on
  a model, using...
- A [IDatabase][Code IDatabase], which are a group of CRUD operation that are
  user defined on a generic `DB`, which can be any database like class.

Doing HTTPS operation on a controller can be done by creating a
[client][Code Client].

## Controllers

There are multiple controllers available defined.
They are not enabled by default, and need to be configured.

Only a single controller can be enabled per executable.
They can be enabled by adding, to the `application.properties` file:

```properties
com.medilabosolutions.controllers.NameController=enabled  # Or any value
```

The available controllers are:

- [ConsultationController][Code ConsultationController],
- [UserController][Code UserController],

## Clients

HTTPS clients can also be configured:

```properties
com.medilabosolutions.services.clients.name.hostname=host
com.medilabosolutions.services.clients.name.port=port
```

## Repositories

Repositories share a common, base class [Repository][Code Repository].
This enables implementations to add new, model specific operations, or overload
existing one.

Repositories are also loosely coupled to a database.
This enables easily switching between database and testing.

## Security

Repository are the one that control authentication and authorisation of methods.
Some might say that this break SOLID [single responsibility principle](https://en.wikipedia.org/wiki/Single-responsibility_principle),
but this was done on purpose after giving it careful though.

I believe that APIs should be [secure by design](https://en.wikipedia.org/wiki/Secure_by_design).
Security is not something that can be done as an afterthough, bolted on top of
existing function and class, but is an integral and constant part of the design
process.
This is why it is better to make [invalid state unrepresentable](https://geeklaunch.io/blog/make-invalid-states-unrepresentable/)
in the first place.
This means making it impossible to interact with the database in a way that
breaks authorisation, and removing auth checking from repository would mean
trusting the controllers and/or services.

[Spring also says that this is a valid setup](https://docs.spring.io/spring-data/rest/reference/5.0/security.html).

This is also the reason as to why there is no `ModelService` class.
There is no need to have a service layer if repositories are secured in the
first place.
Adding a service class would only add boilerplate code, and [the best code is no code at all](https://blog.codinghorror.com/the-best-code-is-no-code-at-all/).

## Testing

### Coverage

![Coverage](./assets/Coverage.png)

### Report

![Report](./assets/Report.png)

[CRUD]: https://en.wikipedia.org/wiki/Create,_read,_update_and_delete
[Code ConsultationController]: ./src/main/kotlin/com/medilabosolutions/controllers/ConsultationController.kt
[Code UserController]: ./src/main/kotlin/com/medilabosolutions/controllers/UserController.kt
[Code Client]: ./src/main/kotlin/com/medilabosolutions/services/clients/Client.kt
[Code IDatabase]: ./src/main/kotlin/com/medilabosolutions/databases/IDatabase.kt
[Code IModel]: ../models/src/main/kotlin/com/medilabosolutions/models/IModel.kt
[Code Repository]: ./src/main/kotlin/com/medilabosolutions/repositories/Repository.kt
