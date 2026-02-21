ALTER TABLE enrollment
    ADD CONSTRAINT enrollment_status_chk
        CHECK (status IN ('INVITED','ACTIVE','PAUSED','CANCELED'));

CREATE UNIQUE INDEX ux_enrollment_coach_client
    ON enrollment (coach_id, client_id);

CREATE INDEX ix_enrollment_coach ON enrollment (coach_id);
CREATE INDEX ix_enrollment_client ON enrollment (client_id);