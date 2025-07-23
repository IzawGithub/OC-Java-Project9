DROP TYPE IF EXISTS "Typing"."Role" CASCADE;

CREATE TYPE "Typing"."Role" AS ENUM (
    'Admin',
    'Organizer',
    'Patient',
    'Practitioner'
);

ALTER TYPE "Typing"."Role" OWNER TO CURRENT_USER;
