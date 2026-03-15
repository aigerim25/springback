ALTER TABLE events
    ADD COLUMN event_description VARCHAR(100),
    ADD COLUMN organizer_contact VARCHAR(255),
    ADD COLUMN ticket_prices DECIMAL;