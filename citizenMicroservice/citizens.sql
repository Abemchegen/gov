
INSERT INTO
    citizen (
        fayda_id,
        maritial_status,
        birth_certificate_id,
        digital_id_id,
        house_id
    )
VALUES
    ('A9F7K3L2M8N6P1Q4', true, NULL, NULL, NULL), -- Abem (Owner of House 1, lives there)
    ('Z4X8C2V9B7N1M5L3', false, NULL, NULL, NULL), -- Nardos (Occupant of House 1)
    ('Q7W2E9R4T6Y1U3I8', false, NULL, NULL, NULL), -- Tamirat (Occupant of House 2)
    ('H5J8K2L9M3N7B1V4', true, NULL, NULL, NULL); -- Hayle (Owner of House 2, rents it out, lives in House 3)



INSERT INTO
    house (id, region, city, subcity, fayda_id)
VALUES
    (
        1,
        'Addis Ababa',
        'Addis Ababa',
        'Akaki Kality',
        'A9F7K3L2M8N6P1Q4'
    ), -- Owner: Abem
    (
        2,
        'Addis Ababa',
        'Addis Ababa',
        'Nifas Silk Lafto',
        'H5J8K2L9M3N7B1V4'
    );-- Owner: Hayle
    




-- House 1: Owner Abem + Nardos
UPDATE citizen
SET
    house_id = 1
WHERE
    fayda_id IN ('A9F7K3L2M8N6P1Q4', 'Z4X8C2V9B7N1M5L3');

-- House 2: Only Tamirat lives here
UPDATE citizen
SET
    house_id = 2
WHERE
    fayda_id = 'Q7W2E9R4T6Y1U3I8';



