# Models

This module store the different data class that are shared by other modules.
Mapping to database are done on a per-module basis.

The per module design ends up excluding any database framework that is
annotation driven.
This is because annotation cannot be applied to an already existing class
(excluding advanced bytecode manipulation shenanigans).

## Testing

### Coverage

![Coverage](./assets/Coverage.png)

### Report

![Report](./assets/Report.png)
