INSERT INTO question (question_id, question_text, correct_answer_id, question_score)
VALUES
  ('7bc94855-0596-46d8-8ce0-bafdb4fb8b08', 'What is the capital of France?', 'ef10fc39-751b-43dd-84fe-f50659bd2675', 10),
  ('309a3693-d136-4049-80ef-471e94ee00e1', 'What is 2 + 2?', '4f69945b-a75a-4cb0-9fae-e064a3bc10d2', 5),
  ('9e4fae16-7fdf-4000-84a6-34bf41678802', 'What is the largest planet in our solar system?', 'ecdba9c5-39c9-45fb-a4ae-469beed2ee6a', 15),
  ('114d75f5-cc1d-4386-9d3a-fef3c5007080', 'Who wrote "Hamlet"?', 'e2ae3fe0-1324-4e25-8937-6fb30f09b7dc', 20),
  ('54db744d-b8cf-46b8-8369-057d42481672', 'What is the chemical symbol for water?', '8378fa82-1717-4e75-bbe7-78d61649da56', 10);

INSERT INTO answer (answer_id, question_id, answer_text)
VALUES
  ('ef10fc39-751b-43dd-84fe-f50659bd2675', '7bc94855-0596-46d8-8ce0-bafdb4fb8b08', 'Paris'),
  ('ee8c3c00-755a-48d6-a756-fea2906afe69', '7bc94855-0596-46d8-8ce0-bafdb4fb8b08', 'London'),
  ('fce716b1-61a4-402d-9845-de449d136554', '7bc94855-0596-46d8-8ce0-bafdb4fb8b08', 'Rome'),
  ('4f69945b-a75a-4cb0-9fae-e064a3bc10d2', '309a3693-d136-4049-80ef-471e94ee00e1', '4'),
  ('5d9fef41-78aa-4340-8f7e-edfa0f317274', '309a3693-d136-4049-80ef-471e94ee00e1', '5'),
  ('ecdba9c5-39c9-45fb-a4ae-469beed2ee6a', '9e4fae16-7fdf-4000-84a6-34bf41678802', 'Jupiter'),
  ('07dd1f5c-2655-4b74-8ba7-3e7af7dabeea', '9e4fae16-7fdf-4000-84a6-34bf41678802', 'Mars'),
  ('eb1fbf98-7c38-4a61-b9ea-6e4e45576bef', '9e4fae16-7fdf-4000-84a6-34bf41678802', 'Saturn'),
  ('e2ae3fe0-1324-4e25-8937-6fb30f09b7dc', '114d75f5-cc1d-4386-9d3a-fef3c5007080', 'William Shakespeare'),
  ('53436e04-2333-42da-81b1-e65e6bed96b4', '114d75f5-cc1d-4386-9d3a-fef3c5007080', 'Charles Dickens'),
  ('8378fa82-1717-4e75-bbe7-78d61649da56', '54db744d-b8cf-46b8-8369-057d42481672', 'H2O'),
  ('72c722cb-f849-4b31-a1aa-d7a2042efd32', '54db744d-b8cf-46b8-8369-057d42481672', 'O2'),
  ('64272a8d-5839-4115-a9ca-7167fc545901', '54db744d-b8cf-46b8-8369-057d42481672', 'CO2');