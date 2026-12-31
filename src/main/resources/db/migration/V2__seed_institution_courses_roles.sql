INSERT INTO institution (name, code)
VALUES ('AdmitFlow Institute', 'AFI');

INSERT INTO role (name) VALUES
('ADMIN'),
('VERIFIER'),
('ACCOUNTS'),
('PRINCIPAL');

INSERT INTO course (institution_id, name, code) VALUES
(1, 'Computer', 'COMP'),
(1, 'Mechanical', 'MECH'),
(1, 'Electrical', 'ELEC'),
(1, 'Civil', 'CIVIL'),
(1, 'E&TC', 'ENTC');