DROP SCHEMA IF EXISTS "Typing" CASCADE;

CREATE SCHEMA "Typing";

ALTER SCHEMA "Typing" OWNER TO CURRENT_USER;

ALTER USER CURRENT_USER SET search_path TO pg_catalog,"Typing",public,"$user";
