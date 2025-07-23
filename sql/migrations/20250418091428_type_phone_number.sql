DROP DOMAIN IF EXISTS "Typing"."PhoneNumber" CASCADE;

CREATE DOMAIN "Typing"."PhoneNumber" AS TEXT CONSTRAINT phone_number CHECK (
    value ~ '^\d{3}-\d{3}-\d{4}$'
);

ALTER DOMAIN "Typing"."PhoneNumber" OWNER TO CURRENT_USER;
