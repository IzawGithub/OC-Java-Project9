# Auth

This module stores how to generate tokens that are then used by other microservices.

The design is that this module create a [TokenController][Code controller].
This controller expect a login/password combo from a [BasicAuth], and uses it
to connect to the user service, using [UserDetailService][Code UserDetailsService].
If the authentication match, it returns the appropriate token based on the URL
matcher.

This allows creating different kinds of tokens from a single, simple [BasicAuth].

Currently, only [JWTs](https://en.wikipedia.org/wiki/JSON_Web_Token) are
supported, but more can be added if necessary.

## Key

To generate a new key:

```sh
cd ../assets/keys && \
  openssl req -new -x509 -nodes -newkey rsa:4096 -config rsa4096.cnf -keyout rsa4096.key -out rsa4096.cert -days 365
```

## Testing

### Coverage

![Coverage](./assets/Coverage.png)

### Report

![Report](./assets/Report.png)

[BasicAuth]: https://en.wikipedia.org/wiki/Basic_access_authentication
[Code controller]: ./src/main/kotlin/com/medilabosolutions/controllers/TokenController.kt
[Code UserDetailsService]: ./src/main/kotlin/com/medilabosolutions/service/UserDetailsService.kt
