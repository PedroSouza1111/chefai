-- V1: Cria as tabelas iniciais para receitas e ingredientes

CREATE TABLE receita (
    id BIGSERIAL PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    descricao TEXT,
    modo_de_preparo TEXT NOT NULL
);

CREATE TABLE ingrediente (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    quantidade VARCHAR(50),
    unidade_de_medida VARCHAR(50),
    
    receita_id BIGINT NOT NULL,
    CONSTRAINT fk_receita
        FOREIGN KEY(receita_id) 
        REFERENCES receita(id)
        ON DELETE CASCADE
);