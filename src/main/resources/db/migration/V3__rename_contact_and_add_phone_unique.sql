ALTER TABLE contact RENAME to contacts;

ALTER TABLE contacts RENAME CONSTRAINT fk_contact_user TO fk_contacts_user;

ALTER TABLE contacts ADD CONSTRAINT uk_contacts_phone_user UNIQUE (phone, user_id);