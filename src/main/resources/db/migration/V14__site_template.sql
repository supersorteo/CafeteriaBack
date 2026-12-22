ALTER TABLE tenants
    ADD COLUMN template VARCHAR(20) NOT NULL DEFAULT 'terraza',
    ADD CONSTRAINT tenants_template_ck CHECK (template IN ('terraza', 'nocturna', 'fresca', 'editorial'));
