create table users (
  player_id CHAR(36) NOT NULL,
  username VARCHAR(256),
  password VARCHAR(256),
  email VARCHAR(256) PRIMARY KEY,
  enabled boolean,
  CONSTRAINT users_player_id_fkey
          FOREIGN KEY (player_id)
          REFERENCES player(player_id)
);

create table user_roles (
  email  VARCHAR(256) REFERENCES users(email) ON DELETE CASCADE,
  role VARCHAR(256),
  PRIMARY KEY (email, role)
);
