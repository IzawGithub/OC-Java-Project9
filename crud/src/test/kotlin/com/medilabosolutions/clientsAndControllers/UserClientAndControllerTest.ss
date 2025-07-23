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
╔═ Create success sanitize low permission creating high permission ═╗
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
╔═ Delete error 'authorisation' ═╗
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
    Level: `WARN`
    Message: `Resource is not available for this user.
    Expected role: '[Admin, Organizer, Practitioner, Patient]'
    Actual role: 'Organizer'`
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
╔═ Delete error 'doesnotexist' jwt ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Item '01234567-abcd-1abc-abcd-0123456789ab' does not exist.`
╔═ Delete success sanitize low permission but current user ═╗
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
╔═ Read tryread error 'authorisation' ═╗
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
╔═ Read tryread error 'doesnotexist' id ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Item '01234567-abcd-1abc-abcd-0123456789ab' does not exist.`
╔═ Read tryread error 'doesnotexist' jwt ═╗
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
╔═ Read tryreadcurrentuser error 'doesnotexist' jwt ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Item '01234567-abcd-1abc-abcd-0123456789ab' does not exist.`
╔═ Read tryreadcurrentuser success ═╗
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
╔═ Update error 'doesnotexist' jwt ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Item '01234567-abcd-1abc-abcd-0123456789ab' does not exist.`
╔═ Update success sanitize low permission updating high permision ═╗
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
    New item: 'UserNullable(id=01234567-abcd-1abc-abcd-0123456789ab, surname=Updated, name=Doe, role=Patient, password=Argon2[[REDACTED]], birthday=1970-01-01, gender=Man, address=John Doe Address, phoneNumber=111-222-1337, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Updated data of item:
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'User(id=01234567-abcd-1abc-abcd-0123456789ab, surname=Updated, name=Doe, role=Patient, password=Argon2[[REDACTED]], birthday=1970-01-01, gender=Man, address=John Doe Address, phoneNumber=111-222-1337, timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
╔═ [end of file] ═╗
