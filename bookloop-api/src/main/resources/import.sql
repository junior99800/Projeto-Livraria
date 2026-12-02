-- 1. INSERIR ROLES
INSERT INTO tb_role (authority) VALUES ('ROLE_ADMIN');
INSERT INTO tb_role (authority) VALUES ('ROLE_USER');

-- 2. INSERIR USUÁRIOS
INSERT INTO tb_users (name, email, password) VALUES ('Administrador', 'admin@bookloop.com', '$2a$10$R9h/cIPz0gi.URNNX3kh2OPST9/PgBkqquzi.Ss7KIUgO2t0jWMUW');
INSERT INTO tb_users (name, email, password) VALUES ('João Leitor', 'joao@email.com', '$2a$10$R9h/cIPz0gi.URNNX3kh2OPST9/PgBkqquzi.Ss7KIUgO2t0jWMUW');

-- 3. VINCULAR USUÁRIOS A ROLES
INSERT INTO tb_user_role (user_id, role_id) VALUES (1, 1);
INSERT INTO tb_user_role (user_id, role_id) VALUES (1, 2);
INSERT INTO tb_user_role (user_id, role_id) VALUES (2, 2);

-- 4. INSERIR GÊNEROS
INSERT INTO tb_genero (name) VALUES ('Fantasia');
INSERT INTO tb_genero (name) VALUES ('Ficção Científica');
INSERT INTO tb_genero (name) VALUES ('Romance');
INSERT INTO tb_genero (name) VALUES ('Suspense');

-- 5. INSERIR LIVROS (Tudo na mesma linha!)
INSERT INTO tb_books (dono, titulo, autor, descricao, capa, status) VALUES ('Administrador', 'O Senhor dos Anéis', 'J.R.R. Tolkien', '978-8595084759', 'https://covers.openlibrary.org/b/id/8259441-L.jpg', 'Disponivel');
INSERT INTO tb_books (dono, titulo, autor, descricao, capa, status) VALUES ('João Leitor', 'Duna', 'Frank Herbert', '978-8576573139', 'https://covers.openlibrary.org/b/id/11481354-L.jpg', 'indisponivel');
INSERT INTO tb_books (dono, titulo, autor, descricao, capa, status) VALUES ('João Leitor', 'O Hobbit', 'J.R.R. Tolkien', '978-8595084742', 'https://covers.openlibrary.org/b/id/6979861-L.jpg', 'Disponivel');

-- 6. VINCULAR LIVROS A GÊNEROS (Tudo na mesma linha!)
INSERT INTO tb_book_genero (book_id, genero_id) VALUES (1, 1);
INSERT INTO tb_book_genero (book_id, genero_id) VALUES (2, 2);
INSERT INTO tb_book_genero (book_id, genero_id) VALUES (3, 1);