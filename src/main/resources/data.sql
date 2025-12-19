INSERT INTO persona (id, nombre, apellidos) VALUES (1, 'Juan', 'Perez');
INSERT INTO persona (id, nombre, apellidos) VALUES (2, 'Maria', 'Garcia');
INSERT INTO persona (id, nombre, apellidos) VALUES (3, 'Pedro', 'Rodriguez');
INSERT INTO persona (id, nombre, apellidos) VALUES (4, 'Ana', 'Lopez');
INSERT INTO persona (id, nombre, apellidos) VALUES (5, 'Luis', 'Martinez');
INSERT INTO persona (id, nombre, apellidos) VALUES (6, 'Ana', 'Garcia');
INSERT INTO persona (id, nombre, apellidos) VALUES (7, 'Luis', 'Rodriguez');
INSERT INTO persona (id, nombre, apellidos) VALUES (8, 'Ana', 'Lopez');
INSERT INTO persona (id, nombre, apellidos) VALUES (9, 'Luis', 'Martinez');

INSERT INTO reunion (id, asunto, fecha) VALUES (1, 'Progreso Personal', '2025-12-18');
INSERT INTO reunion (id, asunto, fecha) VALUES (2, 'Seguimiento Equipo', '2025-12-18');
INSERT INTO reunion (id, asunto, fecha) VALUES (3, 'Progreso Proyecto', '2025-12-18');

INSERT INTO asistente (persona_id, reunion_id) VALUES (1, 1);
INSERT INTO asistente (persona_id, reunion_id) VALUES (2, 1);
INSERT INTO asistente (persona_id, reunion_id) VALUES (3, 2);
INSERT INTO asistente (persona_id, reunion_id) VALUES (4, 2);
INSERT INTO asistente (persona_id, reunion_id) VALUES (5, 2);
INSERT INTO asistente (persona_id, reunion_id) VALUES (6, 3);
INSERT INTO asistente (persona_id, reunion_id) VALUES (7, 3);
INSERT INTO asistente (persona_id, reunion_id) VALUES (8, 3);
INSERT INTO asistente (persona_id, reunion_id) VALUES (9, 3);
INSERT INTO asistente (persona_id, reunion_id) VALUES (1, 3);
