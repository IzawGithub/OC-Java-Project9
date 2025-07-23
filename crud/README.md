# Crud

This module store the interface needed to create generics [CRUD] controllers.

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

[CRUD]: https://en.wikipedia.org/wiki/Create,_read,_update_and_delete
[Code Repository]: ./src/main/kotlin/com/medilabosolutions/repositories/Repository.kt
