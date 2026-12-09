CREATE TABLE IF NOT EXISTS produto (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(120) NOT NULL UNIQUE,
    descricao VARCHAR(300) NOT NULL,
    preco NUMERIC(10, 2) NOT NULL,
    ativo BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS usuario (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE,
    senha VARCHAR(100) NOT NULL,
    ativo BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS pedido (
    id SERIAL PRIMARY KEY,
    usuario_id INTEGER NOT NULL REFERENCES usuario (id),
    data_hora TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    total NUMERIC(10, 2) NOT NULL
);

CREATE TABLE IF NOT EXISTS pedido_item (
    id SERIAL PRIMARY KEY,
    pedido_id INTEGER NOT NULL REFERENCES pedido (id),
    produto_id INTEGER NOT NULL REFERENCES produto (id),
    quantidade INTEGER NOT NULL,
    preco_unitario NUMERIC(10, 2) NOT NULL
);

INSERT INTO produto (nome, descricao, preco)
VALUES
    ('Notebook', 'Notebook para trabalho e estudos.', 3500.00),
    ('Mouse', 'Mouse óptico USB.', 80.00),
    ('Teclado Mecânico', 'Teclado mecânico para produtividade.', 250.00),
    ('Monitor', 'Monitor para estação de trabalho.', 1200.00),
    ('Headset', 'Headset para aulas e reuniões.', 180.00)
ON CONFLICT (nome) DO NOTHING;

INSERT INTO usuario (nome, email, senha)
VALUES
    ('Millena', 'millena@gmail.com', '123asdf'),
    ('Carlos Lima', 'carloslima@gmail.com', 'mel'),
    ('Ana Beatriz Santos', 'anaanana@gmail.com', 'ana1234')
ON CONFLICT (email) DO NOTHING;
