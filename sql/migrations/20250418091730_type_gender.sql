DROP TYPE IF EXISTS "Typing"."Gender" CASCADE;

CREATE TYPE "Typing"."Gender" AS ENUM (
    'Man',
    'Woman'
);

ALTER TYPE "Typing"."Gender" OWNER TO CURRENT_USER;
