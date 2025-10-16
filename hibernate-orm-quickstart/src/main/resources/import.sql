INSERT INTO person(id, githubUsername) VALUES (DEFAULT, 'pdurbin');
INSERT INTO person(id, githubUsername) VALUES (DEFAULT, 'qqmyers');

INSERT INTO installation(id, name) VALUES (DEFAULT, 'Harvard Dataverse');
INSERT INTO installation(id, name) VALUES (DEFAULT, 'QDR');
INSERT INTO installation(id, name) VALUES (DEFAULT, 'TDL');

INSERT INTO person_installation (person_id, installations_id)
VALUES (
  (SELECT id FROM person WHERE githubUsername = 'pdurbin'),
  (SELECT id FROM installation WHERE name = 'Harvard Dataverse')
);
INSERT INTO person_installation (person_id, installations_id)
VALUES (
  (SELECT id FROM person WHERE githubUsername = 'qqmyers'),
  (SELECT id FROM installation WHERE name = 'QDR')
);
INSERT INTO person_installation (person_id, installations_id)
VALUES (
  (SELECT id FROM person WHERE githubUsername = 'qqmyers'),
  (SELECT id FROM installation WHERE name = 'TDL')
);