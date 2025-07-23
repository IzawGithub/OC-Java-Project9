╔═ Create error 'alreadyexist' ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'Consultation(id=01234567-abcd-1abc-abcd-0123456789ab, user=ConsultationUser(id=01234567-abcd-1abc-abcd-0123456789ab, gender=Man, birthday=1970-01-01, age=55), symptoms=[Smoker], notes=[John Doe notes], timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Item '01234567-abcd-1abc-abcd-0123456789ab' already exist.`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'Consultation(id=01234567-abcd-1abc-abcd-0123456789ab, user=ConsultationUser(id=01234567-abcd-1abc-abcd-0123456789ab, gender=Man, birthday=1970-01-01, age=55), symptoms=[Smoker], notes=[John Doe notes], timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
╔═ Create error 'authorisation' ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Resource is not available for this user.
    Expected role: '[Admin, Organizer, Practitioner]'
    Actual role: 'Patient'`
╔═ Create error 'doesnotexist' jwt ═╗

╔═ Create success ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'Consultation(id=01234567-abcd-1abc-abcd-0123456789ab, user=ConsultationUser(id=01234567-abcd-1abc-abcd-0123456789ab, gender=Man, birthday=1970-01-01, age=55), symptoms=[Smoker], notes=[John Doe notes], timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'Consultation(id=01234567-abcd-1abc-abcd-0123456789ab, user=ConsultationUser(id=01234567-abcd-1abc-abcd-0123456789ab, gender=Man, birthday=1970-01-01, age=55), symptoms=[Smoker], notes=[John Doe notes], timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
╔═ Delete error 'authorisation' ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Resource is not available for this user.
    Expected role: '[Admin, Organizer, Practitioner]'
    Actual role: 'Patient'`
╔═ Delete error 'doesnotexist' ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Item '01234567-abcd-1abc-abcd-0123456789ab' does not exist.`
╔═ Delete error 'doesnotexist' jwt ═╗

╔═ Delete success ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'Consultation(id=01234567-abcd-1abc-abcd-0123456789ab, user=ConsultationUser(id=01234567-abcd-1abc-abcd-0123456789ab, gender=Man, birthday=1970-01-01, age=55), symptoms=[Smoker], notes=[John Doe notes], timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'Consultation(id=01234567-abcd-1abc-abcd-0123456789ab, user=ConsultationUser(id=01234567-abcd-1abc-abcd-0123456789ab, gender=Man, birthday=1970-01-01, age=55), symptoms=[Smoker], notes=[John Doe notes], timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Item '01234567-abcd-1abc-abcd-0123456789ab' does not exist.`
╔═ Read tryread error 'authorisation' ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Resource is not available for this user.
    Expected role: '[Admin, Organizer, Practitioner]'
    Actual role: 'Patient'`
╔═ Read tryread error 'doesnotexist' ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Item '01234567-abcd-1abc-abcd-0123456789ab' does not exist.`
╔═ Read tryread error 'doesnotexist' jwt ═╗

╔═ Read tryread success ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'Consultation(id=01234567-abcd-1abc-abcd-0123456789ab, user=ConsultationUser(id=01234567-abcd-1abc-abcd-0123456789ab, gender=Man, birthday=1970-01-01, age=55), symptoms=[Smoker], notes=[John Doe notes], timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Read item: 'Consultation(id=01234567-abcd-1abc-abcd-0123456789ab, user=ConsultationUser(id=01234567-abcd-1abc-abcd-0123456789ab, gender=Man, birthday=1970-01-01, age=55), symptoms=[Smoker], notes=[John Doe notes], timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'Consultation(id=01234567-abcd-1abc-abcd-0123456789ab, user=ConsultationUser(id=01234567-abcd-1abc-abcd-0123456789ab, gender=Man, birthday=1970-01-01, age=55), symptoms=[Smoker], notes=[John Doe notes], timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
╔═ Read tryreadall error 'authorisation' ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Resource is not available for this user.
    Expected role: '[Admin, Organizer, Practitioner]'
    Actual role: 'Patient'`
╔═ Read tryreadall error 'doesnotexist' jwt ═╗

╔═ Read tryreadall success ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'Consultation(id=01234567-abcd-1abc-abcd-0123456789ab, user=ConsultationUser(id=01234567-abcd-1abc-abcd-0123456789ab, gender=Man, birthday=1970-01-01, age=55), symptoms=[Smoker], notes=[John Doe notes], timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Read all items: 'Consultation(id=01234567-abcd-1abc-abcd-0123456789ab, user=ConsultationUser(id=01234567-abcd-1abc-abcd-0123456789ab, gender=Man, birthday=1970-01-01, age=55), symptoms=[Smoker], notes=[John Doe notes], timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'Consultation(id=01234567-abcd-1abc-abcd-0123456789ab, user=ConsultationUser(id=01234567-abcd-1abc-abcd-0123456789ab, gender=Man, birthday=1970-01-01, age=55), symptoms=[Smoker], notes=[John Doe notes], timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
╔═ Read tryreadallfromcurrentuser error 'doesnotexist' jwt ═╗

╔═ Read tryreadallfromcurrentuser success ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'Consultation(id=01234567-abcd-1abc-abcd-0123456789ab, user=ConsultationUser(id=01234567-abcd-1abc-abcd-0123456789ab, gender=Man, birthday=1970-01-01, age=55), symptoms=[Smoker], notes=[John Doe notes], timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'Consultation(id=01234567-abcd-1abc-abcd-0123456789ab, user=ConsultationUser(id=01234567-abcd-1abc-abcd-0123456789ab, gender=Man, birthday=1970-01-01, age=55), symptoms=[Smoker], notes=[John Doe notes], timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
╔═ Read tryreadallfromuser error 'authorisation' ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Resource is not available for this user.
    Expected role: '[Admin, Organizer, Practitioner]'
    Actual role: 'Patient'`
╔═ Read tryreadallfromuser error 'doesnotexist' jwt ═╗

╔═ Read tryreadallfromuser success ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'Consultation(id=01234567-abcd-1abc-abcd-0123456789ab, user=ConsultationUser(id=01234567-abcd-1abc-abcd-0123456789ab, gender=Man, birthday=1970-01-01, age=55), symptoms=[Smoker], notes=[John Doe notes], timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Read all items: 'Consultation(id=01234567-abcd-1abc-abcd-0123456789ab, user=ConsultationUser(id=01234567-abcd-1abc-abcd-0123456789ab, gender=Man, birthday=1970-01-01, age=55), symptoms=[Smoker], notes=[John Doe notes], timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Deleted item:
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Deleted item: 'Consultation(id=01234567-abcd-1abc-abcd-0123456789ab, user=ConsultationUser(id=01234567-abcd-1abc-abcd-0123456789ab, gender=Man, birthday=1970-01-01, age=55), symptoms=[Smoker], notes=[John Doe notes], timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
╔═ Update error 'authorisation' ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Resource is not available for this user.
    Expected role: '[Admin, Organizer, Practitioner]'
    Actual role: 'Patient'`
╔═ Update error 'doesnotexist' ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `WARN`
    Message: `Item '01234567-abcd-1abc-abcd-0123456789ab' does not exist.`
╔═ Update error 'doesnotexist' jwt ═╗

╔═ Update success ═╗
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `INFO`
    Message: `Created new item.
    ID: '01234567-abcd-1abc-abcd-0123456789ab'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Created item data: 'Consultation(id=01234567-abcd-1abc-abcd-0123456789ab, user=ConsultationUser(id=01234567-abcd-1abc-abcd-0123456789ab, gender=Man, birthday=1970-01-01, age=55), symptoms=[Smoker], notes=[John Doe notes], timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
Logger: 'com.medilabosolutions.repositories.Repository'
    Level: `DEBUG`
    Message: `Updated old item: 'Consultation(id=01234567-abcd-1abc-abcd-0123456789ab, user=ConsultationUser(id=01234567-abcd-1abc-abcd-0123456789ab, gender=Man, birthday=1970-01-01, age=55), symptoms=[Smoker], notes=[John Doe notes], timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'
    New item: 'ConsultationNullable(id=01234567-abcd-1abc-abcd-0123456789ab, user=ConsultationUser(id=01234567-abcd-1abc-abcd-0123456789ab, gender=Man, birthday=1970-01-01, age=55), symptoms=[Smoker], notes=[Updated], lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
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
    Message: `Deleted item: 'Consultation(id=01234567-abcd-1abc-abcd-0123456789ab, user=ConsultationUser(id=01234567-abcd-1abc-abcd-0123456789ab, gender=Man, birthday=1970-01-01, age=55), symptoms=[Smoker], notes=[Updated], timestamp=1970-01-01T00:00:00Z, lastUpdatedTimestamp=1970-01-01T00:00:00Z)'`
╔═ [end of file] ═╗
