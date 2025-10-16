SELECT i.*
FROM installation i
JOIN person_installation pi ON pi.installations_id = i.id
JOIN person p ON p.id = pi.person_id
WHERE p.githubUsername = 'pdurbin';
