INSERT INTO public."user"(id, name, surname, role, password, birthday, gender)
VALUES (
    '0196edf9-366b-74a9-9972-e52347c1ee68',
    'MediLabo Admin',
    'MediLabo',
    'Admin',
    -- MediLabo
    '$argon2id$v=19$m=12288,t=3,p=1$Be+/ve+/vTg4V++/vQ$Q65TIp3gJIvVY4utqUHHCO+6UpZgcB+nOzAVHFA2KRA',
    '1970-01-01',
    'Man'
),
(
    DEFAULT,
    'UserOrganizer',
    'Organizer',
    'Organizer',
    -- TestOrganizer
    '$argon2id$v=19$m=12288,t=3,p=1$WD9zPO+/vVN2bQ$znbBgzJ3ntNoFPETivYAIE6B1YbxXvssTpmM0FPNnTQ',
    '1970-01-01',
    'Man'
),
(
    DEFAULT,
    'Practitioner',
    'Practitioner',
    'Practitioner',
    -- TestPractitioner
    '$argon2id$v=19$m=12288,t=3,p=1$SjoqDO+/vWcl77+9$iN4Iu4K9iav4TIYNUXP9ltXO3f4U7Mc/qtOCObgcv5o',
    '1970-01-01',
    'Man'
);
