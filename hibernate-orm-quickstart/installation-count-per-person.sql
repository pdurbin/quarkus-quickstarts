SELECT
    p.githubUsername,
    COUNT(pi.installations_id) AS installation_count
FROM person p
LEFT JOIN person_installation pi ON p.id = pi.person_id
GROUP BY p.githubUsername
ORDER BY installation_count DESC;

