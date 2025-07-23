CREATE FUNCTION pg_temp.find_id_user(TEXT) RETURNS UUID AS 'SELECT id FROM public."user" WHERE surname = $1' LANGUAGE SQL IMMUTABLE;

INSERT INTO public."consultation"(id_user, symptoms, notes)
VALUES (
        pg_temp.find_id_user('TestNone'),
        '{}',
        'None'
    ),
    (
        pg_temp.find_id_user('TestBorderline'),
        '{
            "Height",
            "Weight"
        }',
        'Borderline'
    ),
    (
        pg_temp.find_id_user('TestDanger'),
        '{
            "Height",
            "Smoker",
            "Weight"
        }',
        'Danger'
    ),
    (
        pg_temp.find_id_user('TestEarlyOnset'),
        '{
            "Anormal",
            "Antibody",
            "Cholesterol",
            "Glycohemoglobin",
            "Height",
            "Microalbuminuria",
            "Reaction",
            "Relapse",
            "Smoker",
            "Vertigo",
            "Weight"
        }',
        'EarlyOnset'
    );
