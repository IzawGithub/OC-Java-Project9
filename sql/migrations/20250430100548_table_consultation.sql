DROP TABLE IF EXISTS public."consultation" CASCADE;

CREATE TABLE public."consultation" (
    id UUID NOT NULL DEFAULT uuid_generate_v7() PRIMARY KEY,
    id_user UUID NOT NULL,
    symptoms "Typing"."Symptoms" ARRAY NOT NULL DEFAULT array[]::"Typing"."Symptoms"[],
    notes TEXT NOT NULL,

    -- No cascading, even if the user is deleted, we need to stores that data by law for some(how much?) time
    -- TODO: Auto delete for RGPD depending on time, using a trigger/CRON?
    CONSTRAINT "FK_User" FOREIGN KEY(id_user) REFERENCES public."user" (id) MATCH FULL
);

ALTER TABLE public."consultation" OWNER TO CURRENT_USER;
