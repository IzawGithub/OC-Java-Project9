DROP TYPE IF EXISTS "Typing"."Risk" CASCADE;

CREATE TYPE "Typing"."Risk" AS ENUM (
    'None',
    'Borderline',
    'Danger',
    'EarlyOnset'
);

ALTER TYPE "Typing"."Risk" OWNER TO CURRENT_USER;
