DROP TABLE IF EXISTS public."user" CASCADE;

CREATE TABLE public."user" (
    id UUID NOT NULL DEFAULT uuid_generate_v7() PRIMARY KEY,
    surname TEXT NOT NULL,
    name TEXT NOT NULL,
    role "Typing"."Role" NOT NULL,
    password "Typing"."Argon2" NOT NULL,
    birthday DATE NOT NULL,
    gender "Typing"."Gender" NOT NULL,
    address TEXT,
    phone_number "Typing"."PhoneNumber",
    timestamp TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    last_updated_timestamp TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

ALTER TABLE public."user" OWNER TO CURRENT_USER;
