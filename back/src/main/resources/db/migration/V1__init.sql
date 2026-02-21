CREATE TABLE enrollment (
                            id UUID PRIMARY KEY,
                            coach_id UUID NOT NULL,
                            client_id UUID NOT NULL,
                            status VARCHAR(30) NOT NULL,
                            created_at TIMESTAMP NOT NULL,
                            updated_at TIMESTAMP NOT NULL
);