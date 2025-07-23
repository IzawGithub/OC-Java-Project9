DROP TYPE IF EXISTS "Typing"."Symptoms" CASCADE;

CREATE TYPE "Typing"."Symptoms" AS ENUM (
    'Anormal',
    'Antibody',
    'Cholesterol',
    'Glycohemoglobin',
    'Height',
    'Microalbuminuria',
    'Reaction',
    'Relapse',
    'Smoker',
    'Vertigo',
    'Weight'
);

ALTER TYPE "Typing"."Symptoms" OWNER TO CURRENT_USER;
