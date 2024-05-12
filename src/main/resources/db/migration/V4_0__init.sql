INSERT INTO player (player_id, room_id, score) VALUES
    ('9404faee-aba2-435f-a81f-c78160247ddf', null, 0),
    ('4b10a1db-e4be-4078-9284-e7ba825ae115', null, 0);

INSERT INTO users (player_id, username, password, email, enabled) values
    ('9404faee-aba2-435f-a81f-c78160247ddf', 'USER', '$2a$10$9Hf/o7qllSUpID7h0cBS5ulbRUaiVWX0B.xO5W.VQ34uF.YjOF66K', 'user@example.com', true),
    ('4b10a1db-e4be-4078-9284-e7ba825ae115', 'ADMIN', '$2a$10$hYgQOW/P.2kZ5PZn5mTQhuny23vc2Ltp74JoSh8ouabqbc2MQeQRy', 'admin@example.com', true);

INSERT INTO user_roles (email, role) values
    ('user@example.com', 'USER'),
    ('admin@example.com', 'ADMIN');
