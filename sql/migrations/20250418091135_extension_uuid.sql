CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- Remove for Postgres v18
-- Got it from https://priver.dev/blog/postgres/implementing-v7-uuid-in-postgres/
CREATE OR REPLACE FUNCTION uuid_generate_v7() RETURNS uuid AS $$
SELECT ENCODE(
        SET_BIT(
            SET_BIT(
                OVERLAY(
                    UUID_SEND(gen_random_uuid()) PLACING SUBSTRING(
                        int8send(
                            FLOOR(
                                EXTRACT(
                                    epoch
                                    FROM clock_timestamp()
                                ) * 1000
                            )::BIGINT
                        )
                        FROM 3
                    )
                    FROM 1 for 6
                ),
                52,
                1
            ),
            53,
            1
        ),
        'hex'
    )::uuid;

$$ LANGUAGE SQL VOLATILE;
