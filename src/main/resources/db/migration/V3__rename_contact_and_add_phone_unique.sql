ALTER TABLE contact RENAME TO contacts;

ALTER TABLE contacts RENAME CONSTRAINT fk_contact_user TO fk_contacts_user;

ALTER INDEX idx_contact_user_id RENAME TO idx_contacts_user_id;

ALTER TABLE contacts ADD CONSTRAINT uk_contacts_phone_user UNIQUE (phone, user_id);