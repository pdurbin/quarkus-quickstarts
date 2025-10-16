SELECT p.*
FROM person p
JOIN person_installation pi ON pi.person_id = p.id
JOIN installation i ON i.id = pi.installations_id
WHERE i.name = 'QDR';
