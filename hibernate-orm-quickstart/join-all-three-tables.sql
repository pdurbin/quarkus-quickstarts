SELECT
    p.id AS person_id,
    p.githubUsername,
    i.id AS installation_id,
    i.name AS installation_name
FROM person_installation pi
JOIN person p ON pi.person_id = p.id
JOIN installation i ON pi.installations_id = i.id
ORDER BY p.githubUsername, i.name;

