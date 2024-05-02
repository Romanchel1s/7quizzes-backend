CREATE TABLE question (
    questionid CHAR(36) NOT NULL,
    questiontext VARCHAR NOT NULL,
    correctanswerid CHAR(36) NOT NULL,
    questionscore INTEGER NOT NULL,
    PRIMARY KEY (questionid)
);

CREATE TABLE answer (
    answerid char(36) PRIMARY KEY,
    questionid char(36) NOT NULL,
    FOREIGN KEY (questionid) REFERENCES question(questionid),
    answertext varchar NOT NULL
);

CREATE TABLE room (
    roomid CHAR(36) NOT NULL,
    roomname VARCHAR,
    PRIMARY KEY (roomid)
);

CREATE TABLE game (
    status VARCHAR,
    roomid CHAR(36) NOT NULL,
    questionid VARCHAR,
    questionnumber INTEGER,
    questioncount INTEGER,
    PRIMARY KEY (roomid),
    CONSTRAINT game_roomid_fkey
        FOREIGN KEY (roomid)
        REFERENCES room(roomid)
);

CREATE TABLE player (
    playerid CHAR(36) NOT NULL,
    roomid CHAR(36),
    score INTEGER,
    PRIMARY KEY (playerid),
    CONSTRAINT player_roomid_fkey
        FOREIGN KEY (roomid)
        REFERENCES room(roomid)
);