INSERT INTO public."user"(name, surname, role, password, birthday, gender, address, phone_number)
VALUES (
    'Test',
    'TestNone',
    'Patient',
    -- TestNone
    '$argon2id$v=19$m=12288,t=3,p=1$Kiwx77+9Xu+/vQc+$1N8yJ+YyEqYVb+ugZNqKTFNNGZo5s/WSxdx8QXK0XG4',
    '1966-12-31',
    'Woman',
    'Brookside St',
    '100-222-3333'
),
(
    'Test',
    'TestBorderline',
    'Patient',
    -- TestBorderline
    '$argon2id$v=19$m=12288,t=3,p=1$77+9P1vvv705d++/vWw$kDlyI0UdivSDEELPgh7want3jwpHcFCX23Gs+Gdgl1Y',
    '1945-06-24',
    'Man',
    'High St',
    '200-333-4444'
),
(
    'Test',
    'TestDanger',
    'Patient',
    -- TestDanger
    '$argon2id$v=19$m=12288,t=3,p=1$X1NS4ZC4Pys$TarvwtWs28Y+uEfkj6dkQ51LWk9iUEJ8vPNxaC5RsD0',
    '2004-06-18',
    'Man',
    'Club Road',
    '300-444-5555'
),
(
    'Test',
    'TestEarlyOnset',
    'Patient',
    -- TestEarlyOnset
    '$argon2id$v=19$m=16384,t=2,p=1$UGFzc3dvcmRUZXN0$jFW6WC1qnwPzUUs5ZRgwQQ',
    '2002-06-28',
    'Woman',
    'Valley Dr',
    '400-555-6666'
);
