
CREATE TABLE country (
                         id BIGSERIAL PRIMARY KEY,
                         name VARCHAR(100) NOT NULL,
                         continent VARCHAR(100) NOT NULL
);

CREATE TABLE author (
                        id BIGSERIAL PRIMARY KEY,
                        created_at TIMESTAMP,
                        updated_at TIMESTAMP,
                        name VARCHAR(100) NOT NULL,
                        surname VARCHAR(100) NOT NULL,
                        country_id BIGINT,
                        CONSTRAINT fk_author_country
                            FOREIGN KEY (country_id)
                                REFERENCES country(id)
);

CREATE TABLE book (
                      id BIGSERIAL PRIMARY KEY,
                      created_at TIMESTAMP,
                      updated_at TIMESTAMP,
                      name VARCHAR(200) NOT NULL,
                      category VARCHAR(50),
                      state VARCHAR(50),
                      available_copies INTEGER,
                      author_id BIGINT,
                      CONSTRAINT fk_book_author
                          FOREIGN KEY (author_id)
                              REFERENCES author(id)
);


INSERT INTO country (name, continent) VALUES
                                          ('North Macedonia', 'Europe'),
                                          ('USA', 'North America'),
                                          ('United Kingdom', 'Europe'),
                                          ('France', 'Europe');

INSERT INTO author (created_at, updated_at, name, surname, country_id) VALUES
                                                                           (NOW(), NOW(), 'Jane', 'Austen', 3),
                                                                           (NOW(), NOW(), 'Victor', 'Hugo', 4),
                                                                           (NOW(), NOW(), 'Stephen', 'King', 2),
                                                                           (NOW(), NOW(), 'Petre', 'Andreevski', 1);

INSERT INTO book (created_at, updated_at, name, category, state, available_copies, author_id) VALUES
                                                                                                  (NOW(), NOW(), 'Pride and Prejudice', 'NOVEL', 'GOOD', 10, 1),
                                                                                                  (NOW(), NOW(), 'Les Miserables', 'CLASSICS', 'GOOD', 5, 2),
                                                                                                  (NOW(), NOW(), 'The Shining', 'THRILER', 'GOOD', 7, 3),
                                                                                                  (NOW(), NOW(), 'Pirej', 'DRAMA', 'GOOD', 3, 4);