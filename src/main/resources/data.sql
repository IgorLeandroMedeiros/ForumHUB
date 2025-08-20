-- Usuários
INSERT INTO usuario (id, login, senha) VALUES
(1, 'admin', '$2a$10$KIXQ2u8L2i9Hf2tH8z9O0uVYb8P1N4NzhZ1ixq1N8YyPn6UfH2eGq'), -- senha: admin123
(2, 'usuario', '$2a$10$zI7YJ8fD9yQ1f2L8d3P4xe9k6V1uR7rO7sH9WzP8tF8X9YpQ4kF7e'); -- senha: user123

-- Tópicos
INSERT INTO topico (id, titulo, mensagem) VALUES
(1, 'Primeiro Tópico', 'Este é o primeiro tópico de teste.'),
(2, 'Segundo Tópico', 'Este é o segundo tópico de teste.'),
(3, 'Dúvida sobre Spring', 'Como configurar Spring Security com JWT?'),
(4, 'Dica de MySQL', 'Use migrations para organizar seu banco de dados.');
