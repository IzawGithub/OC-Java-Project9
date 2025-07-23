╔═ Create error 'alreadyexist' ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'User(id=01234567-abcd-1abc-abcd-0123456789ab, surname=John, name=Doe, role=Patient, password=Argon2[[REDACTED]], birthday=1970-01-01, gender=Man, address=John Doe Address, phoneNumber=111-222-1337, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Item '01234567-abcd-1abc-abcd-0123456789ab' already exist.`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'User(id=01234567-abcd-1abc-abcd-0123456789ab, surname=John, name=Doe, role=Patient, password=Argon2[[REDACTED]], birthday=1970-01-01, gender=Man, address=John Doe Address, phoneNumber=111-222-1337, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
╔═ Create success ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'User(id=01234567-abcd-1abc-abcd-0123456789ab, surname=John, name=Doe, role=Patient, password=Argon2[[REDACTED]], birthday=1970-01-01, gender=Man, address=John Doe Address, phoneNumber=111-222-1337, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'User(id=01234567-abcd-1abc-abcd-0123456789ab, surname=John, name=Doe, role=Patient, password=Argon2[[REDACTED]], birthday=1970-01-01, gender=Man, address=John Doe Address, phoneNumber=111-222-1337, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
╔═ Delete error 'doesnotexist' ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Item '01234567-abcd-1abc-abcd-0123456789ab' does not exist.`
╔═ Delete success ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'User(id=01234567-abcd-1abc-abcd-0123456789ab, surname=John, name=Doe, role=Patient, password=Argon2[[REDACTED]], birthday=1970-01-01, gender=Man, address=John Doe Address, phoneNumber=111-222-1337, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'User(id=01234567-abcd-1abc-abcd-0123456789ab, surname=John, name=Doe, role=Patient, password=Argon2[[REDACTED]], birthday=1970-01-01, gender=Man, address=John Doe Address, phoneNumber=111-222-1337, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Item '01234567-abcd-1abc-abcd-0123456789ab' does not exist.`
╔═ Read tryread error 'doesnotexist' ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Item '01234567-abcd-1abc-abcd-0123456789ab' does not exist.`
╔═ Read tryread success ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'User(id=01234567-abcd-1abc-abcd-0123456789ab, surname=John, name=Doe, role=Patient, password=Argon2[[REDACTED]], birthday=1970-01-01, gender=Man, address=John Doe Address, phoneNumber=111-222-1337, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Read item: 'User(id=01234567-abcd-1abc-abcd-0123456789ab, surname=John, name=Doe, role=Patient, password=Argon2[[REDACTED]], birthday=1970-01-01, gender=Man, address=John Doe Address, phoneNumber=111-222-1337, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'User(id=01234567-abcd-1abc-abcd-0123456789ab, surname=John, name=Doe, role=Patient, password=Argon2[[REDACTED]], birthday=1970-01-01, gender=Man, address=John Doe Address, phoneNumber=111-222-1337, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
╔═ Read tryreadall error 'authorisation' ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Resource is not available for this user.
    Expected role: '[Admin, Organizer]'
    Actual role: 'Patient'`
╔═ Read tryreadall success ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: 'b020dc4d-6f70-4dc1-9063-cff2995a01f2'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'User(id=b020dc4d-6f70-4dc1-9063-cff2995a01f2, surname=PETTIT, name=Lethia, role=Patient, password=Argon2[[REDACTED]], birthday=2025-08-18, gender=Man, address=null, phoneNumber=null, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: '3dda62cf-5036-4bb2-af8c-d4cedfdf667d'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'User(id=3dda62cf-5036-4bb2-af8c-d4cedfdf667d, surname=GUNDERSON, name=Mckenna, role=Admin, password=Argon2[[REDACTED]], birthday=1982-10-25, gender=Woman, address=null, phoneNumber=null, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: 'fae87d39-e61d-4286-ae11-6708154ac118'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'User(id=fae87d39-e61d-4286-ae11-6708154ac118, surname=DONATO, name=Zelia, role=Organizer, password=Argon2[[REDACTED]], birthday=1975-09-16, gender=Woman, address=69855, phoneNumber=null, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: '8436d989-33bd-4aac-91fb-96c48be45624'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'User(id=8436d989-33bd-4aac-91fb-96c48be45624, surname=EVANGELISTA, name=Erik, role=Patient, password=Argon2[[REDACTED]], birthday=1983-11-06, gender=Man, address=null, phoneNumber=null, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: '98d11515-18a7-40bd-b6c9-4bc64e925dbc'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'User(id=98d11515-18a7-40bd-b6c9-4bc64e925dbc, surname=HOWELL, name=Vernice, role=Organizer, password=Argon2[[REDACTED]], birthday=1984-09-11, gender=Man, address=null, phoneNumber=182-763-0948, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: '383bb2ef-fc5b-4572-b75d-088990cb5826'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'User(id=383bb2ef-fc5b-4572-b75d-088990cb5826, surname=GLYNN, name=Zaid, role=Admin, password=Argon2[[REDACTED]], birthday=1988-12-21, gender=Man, address=60073, phoneNumber=null, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: 'f96b4ab3-6d9d-42d4-8d83-6083c17bb736'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'User(id=f96b4ab3-6d9d-42d4-8d83-6083c17bb736, surname=DEES, name=Melina, role=Admin, password=Argon2[[REDACTED]], birthday=1973-09-11, gender=Woman, address=null, phoneNumber=641-172-2469, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: 'f2bb9b84-61cb-4ac6-ac92-52197678553a'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'User(id=f2bb9b84-61cb-4ac6-ac92-52197678553a, surname=NUGENT, name=Rutha, role=Practitioner, password=Argon2[[REDACTED]], birthday=1975-04-04, gender=Woman, address=81745, phoneNumber=285-460-3524, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: 'e7cc22e0-118b-42ae-0f39-ab37a380fcd7'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'User(id=e7cc22e0-118b-42ae-0f39-ab37a380fcd7, surname=POLLOCK, name=Anabelle, role=Patient, password=Argon2[[REDACTED]], birthday=2013-06-27, gender=Man, address=null, phoneNumber=171-720-0230, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: '8fd8cdab-de83-4d6d-9948-e6efe49c5cb9'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'User(id=8fd8cdab-de83-4d6d-9948-e6efe49c5cb9, surname=BANKSTON, name=Flo, role=Organizer, password=Argon2[[REDACTED]], birthday=2025-06-29, gender=Woman, address=62746, phoneNumber=383-174-7551, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Read all items: 'User(id=b020dc4d-6f70-4dc1-9063-cff2995a01f2, surname=PETTIT, name=Lethia, role=Patient, password=Argon2[[REDACTED]], birthday=2025-08-18, gender=Man, address=null, phoneNumber=null, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)
User(id=3dda62cf-5036-4bb2-af8c-d4cedfdf667d, surname=GUNDERSON, name=Mckenna, role=Admin, password=Argon2[[REDACTED]], birthday=1982-10-25, gender=Woman, address=null, phoneNumber=null, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)
User(id=fae87d39-e61d-4286-ae11-6708154ac118, surname=DONATO, name=Zelia, role=Organizer, password=Argon2[[REDACTED]], birthday=1975-09-16, gender=Woman, address=69855, phoneNumber=null, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)
User(id=8436d989-33bd-4aac-91fb-96c48be45624, surname=EVANGELISTA, name=Erik, role=Patient, password=Argon2[[REDACTED]], birthday=1983-11-06, gender=Man, address=null, phoneNumber=null, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)
User(id=98d11515-18a7-40bd-b6c9-4bc64e925dbc, surname=HOWELL, name=Vernice, role=Organizer, password=Argon2[[REDACTED]], birthday=1984-09-11, gender=Man, address=null, phoneNumber=182-763-0948, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)
User(id=383bb2ef-fc5b-4572-b75d-088990cb5826, surname=GLYNN, name=Zaid, role=Admin, password=Argon2[[REDACTED]], birthday=1988-12-21, gender=Man, address=60073, phoneNumber=null, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)
User(id=f96b4ab3-6d9d-42d4-8d83-6083c17bb736, surname=DEES, name=Melina, role=Admin, password=Argon2[[REDACTED]], birthday=1973-09-11, gender=Woman, address=null, phoneNumber=641-172-2469, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)
User(id=f2bb9b84-61cb-4ac6-ac92-52197678553a, surname=NUGENT, name=Rutha, role=Practitioner, password=Argon2[[REDACTED]], birthday=1975-04-04, gender=Woman, address=81745, phoneNumber=285-460-3524, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)
User(id=e7cc22e0-118b-42ae-0f39-ab37a380fcd7, surname=POLLOCK, name=Anabelle, role=Patient, password=Argon2[[REDACTED]], birthday=2013-06-27, gender=Man, address=null, phoneNumber=171-720-0230, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)
User(id=8fd8cdab-de83-4d6d-9948-e6efe49c5cb9, surname=BANKSTON, name=Flo, role=Organizer, password=Argon2[[REDACTED]], birthday=2025-06-29, gender=Woman, address=62746, phoneNumber=383-174-7551, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: 'b020dc4d-6f70-4dc1-9063-cff2995a01f2'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'User(id=b020dc4d-6f70-4dc1-9063-cff2995a01f2, surname=PETTIT, name=Lethia, role=Patient, password=Argon2[[REDACTED]], birthday=2025-08-18, gender=Man, address=null, phoneNumber=null, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: '3dda62cf-5036-4bb2-af8c-d4cedfdf667d'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'User(id=3dda62cf-5036-4bb2-af8c-d4cedfdf667d, surname=GUNDERSON, name=Mckenna, role=Admin, password=Argon2[[REDACTED]], birthday=1982-10-25, gender=Woman, address=null, phoneNumber=null, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: 'fae87d39-e61d-4286-ae11-6708154ac118'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'User(id=fae87d39-e61d-4286-ae11-6708154ac118, surname=DONATO, name=Zelia, role=Organizer, password=Argon2[[REDACTED]], birthday=1975-09-16, gender=Woman, address=69855, phoneNumber=null, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: '8436d989-33bd-4aac-91fb-96c48be45624'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'User(id=8436d989-33bd-4aac-91fb-96c48be45624, surname=EVANGELISTA, name=Erik, role=Patient, password=Argon2[[REDACTED]], birthday=1983-11-06, gender=Man, address=null, phoneNumber=null, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: '98d11515-18a7-40bd-b6c9-4bc64e925dbc'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'User(id=98d11515-18a7-40bd-b6c9-4bc64e925dbc, surname=HOWELL, name=Vernice, role=Organizer, password=Argon2[[REDACTED]], birthday=1984-09-11, gender=Man, address=null, phoneNumber=182-763-0948, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: '383bb2ef-fc5b-4572-b75d-088990cb5826'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'User(id=383bb2ef-fc5b-4572-b75d-088990cb5826, surname=GLYNN, name=Zaid, role=Admin, password=Argon2[[REDACTED]], birthday=1988-12-21, gender=Man, address=60073, phoneNumber=null, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: 'f96b4ab3-6d9d-42d4-8d83-6083c17bb736'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'User(id=f96b4ab3-6d9d-42d4-8d83-6083c17bb736, surname=DEES, name=Melina, role=Admin, password=Argon2[[REDACTED]], birthday=1973-09-11, gender=Woman, address=null, phoneNumber=641-172-2469, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: 'f2bb9b84-61cb-4ac6-ac92-52197678553a'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'User(id=f2bb9b84-61cb-4ac6-ac92-52197678553a, surname=NUGENT, name=Rutha, role=Practitioner, password=Argon2[[REDACTED]], birthday=1975-04-04, gender=Woman, address=81745, phoneNumber=285-460-3524, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: 'e7cc22e0-118b-42ae-0f39-ab37a380fcd7'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'User(id=e7cc22e0-118b-42ae-0f39-ab37a380fcd7, surname=POLLOCK, name=Anabelle, role=Patient, password=Argon2[[REDACTED]], birthday=2013-06-27, gender=Man, address=null, phoneNumber=171-720-0230, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: '8fd8cdab-de83-4d6d-9948-e6efe49c5cb9'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'User(id=8fd8cdab-de83-4d6d-9948-e6efe49c5cb9, surname=BANKSTON, name=Flo, role=Organizer, password=Argon2[[REDACTED]], birthday=2025-06-29, gender=Woman, address=62746, phoneNumber=383-174-7551, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
╔═ Sanitize low permission creating high permission ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Resource is not available for this user.
    Expected role: '[Admin, Organizer]'
    Actual role: 'Patient'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'User(id=01234567-abcd-1abc-abcd-0123456789ab, surname=John, name=Doe, role=Patient, password=Argon2[[REDACTED]], birthday=1970-01-01, gender=Man, address=John Doe Address, phoneNumber=111-222-1337, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'User(id=01234567-abcd-1abc-abcd-0123456789ab, surname=John, name=Doe, role=Patient, password=Argon2[[REDACTED]], birthday=1970-01-01, gender=Man, address=John Doe Address, phoneNumber=111-222-1337, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
╔═ Trydelete error 'authorisation' ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Resource is not available for this user.
    Expected role: '[Admin, Organizer]'
    Actual role: 'Patient'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Resource is not available for this user.
    Expected role: '[Admin, Organizer, Practitioner, Patient]'
    Actual role: 'Organizer'`
╔═ Trydelete success sanitize low permission but current user ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'User(id=01234567-abcd-1abc-abcd-0123456789ab, surname=John, name=Doe, role=Patient, password=Argon2[[REDACTED]], birthday=1970-01-01, gender=Man, address=John Doe Address, phoneNumber=111-222-1337, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Resource is not available for this user.
    Expected role: '[Admin, Organizer]'
    Actual role: 'Patient'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'User(id=01234567-abcd-1abc-abcd-0123456789ab, surname=John, name=Doe, role=Patient, password=Argon2[[REDACTED]], birthday=1970-01-01, gender=Man, address=John Doe Address, phoneNumber=111-222-1337, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
╔═ Tryreadcurrent error 'doesnotexist' ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Item '01234567-abcd-1abc-abcd-0123456789ab' does not exist.`
╔═ Tryreadcurrent success ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'User(id=01234567-abcd-1abc-abcd-0123456789ab, surname=John, name=Doe, role=Patient, password=Argon2[[REDACTED]], birthday=1970-01-01, gender=Man, address=John Doe Address, phoneNumber=111-222-1337, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Read item: 'User(id=01234567-abcd-1abc-abcd-0123456789ab, surname=John, name=Doe, role=Patient, password=Argon2[[REDACTED]], birthday=1970-01-01, gender=Man, address=John Doe Address, phoneNumber=111-222-1337, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'User(id=01234567-abcd-1abc-abcd-0123456789ab, surname=John, name=Doe, role=Patient, password=Argon2[[REDACTED]], birthday=1970-01-01, gender=Man, address=John Doe Address, phoneNumber=111-222-1337, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
╔═ Tryupdate success sanitize low permission updating high permission ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'User(id=01234567-abcd-1abc-abcd-0123456789ab, surname=John, name=Doe, role=Patient, password=Argon2[[REDACTED]], birthday=1970-01-01, gender=Man, address=John Doe Address, phoneNumber=111-222-1337, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Resource is not available for this user.
    Expected role: '[Admin, Organizer, Practitioner]'
    Actual role: 'Patient'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Updated old item: 'User(id=01234567-abcd-1abc-abcd-0123456789ab, surname=John, name=Doe, role=Patient, password=Argon2[[REDACTED]], birthday=1970-01-01, gender=Man, address=John Doe Address, phoneNumber=111-222-1337, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'
    New item: 'UserNullable(id=01234567-abcd-1abc-abcd-0123456789ab, surname=John, name=Updated, role=Patient, password=Argon2[[REDACTED]], birthday=1970-01-01, gender=Man, address=John Doe Address, phoneNumber=111-222-1337, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Updated data of item:
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Read item: 'User(id=01234567-abcd-1abc-abcd-0123456789ab, surname=John, name=Updated, role=Patient, password=Argon2[[REDACTED]], birthday=1970-01-01, gender=Man, address=John Doe Address, phoneNumber=111-222-1337, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'User(id=01234567-abcd-1abc-abcd-0123456789ab, surname=John, name=Updated, role=Patient, password=Argon2[[REDACTED]], birthday=1970-01-01, gender=Man, address=John Doe Address, phoneNumber=111-222-1337, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
╔═ Update error 'doesnotexist' ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Item '01234567-abcd-1abc-abcd-0123456789ab' does not exist.`
╔═ Update success ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: 'b020dc4d-6f70-4dc1-9063-cff2995a01f2'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'User(id=b020dc4d-6f70-4dc1-9063-cff2995a01f2, surname=PETTIT, name=Lethia, role=Patient, password=Argon2[[REDACTED]], birthday=2025-08-18, gender=Man, address=null, phoneNumber=null, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Updated old item: 'User(id=b020dc4d-6f70-4dc1-9063-cff2995a01f2, surname=PETTIT, name=Lethia, role=Patient, password=Argon2[[REDACTED]], birthday=2025-08-18, gender=Man, address=null, phoneNumber=null, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'
    New item: 'UserNullable(id=b020dc4d-6f70-4dc1-9063-cff2995a01f2, surname=GUNDERSON, name=Mckenna, role=Admin, password=Argon2[[REDACTED]], birthday=1982-10-25, gender=Woman, address=null, phoneNumber=null, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Updated data of item:
    ID: 'b020dc4d-6f70-4dc1-9063-cff2995a01f2'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: 'b020dc4d-6f70-4dc1-9063-cff2995a01f2'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'User(id=b020dc4d-6f70-4dc1-9063-cff2995a01f2, surname=GUNDERSON, name=Mckenna, role=Admin, password=Argon2[[REDACTED]], birthday=1982-10-25, gender=Woman, address=null, phoneNumber=null, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
╔═ [end of file] ═╗
