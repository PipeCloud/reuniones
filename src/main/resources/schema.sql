CREATE TABLE reunion(
    id BIGSERIAL PRIMARY KEY,
    asunto VARCHAR(255) NOT NULL,
    fecha DATE NOT NULL
);

CREATE TABLE persona(
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    apellidos VARCHAR(255) NOT NULL
);

CREATE TABLE asistente(
    persona_id BIGSERIAL NOT NULL,
    reunion_id BIGSERIAL NOT NULL,
    PRIMARY KEY (persona_id, reunion_id),
    FOREIGN KEY (persona_id) REFERENCES persona(id),
    FOREIGN KEY (reunion_id) REFERENCES reunion(id)
);