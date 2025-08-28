CREATE TABLE question (
    question_id CHAR(36) NOT NULL,
    question_text VARCHAR NOT NULL,
    correct_answer_id CHAR(36) NOT NULL,
    question_score INTEGER NOT NULL,
    PRIMARY KEY (question_id)
);

CREATE TABLE answer (
    answer_id char(36) PRIMARY KEY,
    question_id char(36) NOT NULL,
    FOREIGN KEY (question_id) REFERENCES question(question_id),
    answer_text varchar NOT NULL
);

CREATE TABLE room (
    room_id CHAR(36) NOT NULL,
    owner_id char(36) NOT NULL,
    room_name VARCHAR,
    PRIMARY KEY (room_id)
);

CREATE TABLE game (
    status VARCHAR,
    room_id CHAR(36) NOT NULL,
    question_id VARCHAR,
    question_number INTEGER,
    question_count INTEGER,
    start_date_time VARCHAR,
    PRIMARY KEY (room_id),
    CONSTRAINT game_room_id_fkey
        FOREIGN KEY (room_id)
        REFERENCES room(room_id)
);

CREATE TABLE player (
    player_id CHAR(36) NOT NULL,
    room_id CHAR(36),
    is_owner BOOLEAN,
    score INTEGER,
    question_id VARCHAR,
    question_number INTEGER,
    PRIMARY KEY (player_id),
    CONSTRAINT player_room_id_fkey
        FOREIGN KEY (room_id)
        REFERENCES room(room_id)
);