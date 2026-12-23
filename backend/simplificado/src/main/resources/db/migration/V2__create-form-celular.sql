CREATE TABLE celulares_categorias (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(50) NOT NULL
);

CREATE TABLE celulares_subcategorias (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(50) NOT NULL,
    categoria_id BIGINT NOT NULL,
    CONSTRAINT fK_subcategoria_categoria
        FOREIGN KEY (categoria_id)
            REFERENCES celulares_categorias(id)
);

CREATE TABLE celulares_resolucoes (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(50) NOT NULL,
    subcategoria_id BIGINT NOT NULL,
    CONSTRAINT fk_resolucoes_subcategoria
        FOREIGN KEY (subcategoria_id)
            REFERENCES celulares_subcategorias(id)
);

CREATE TABLE celulares(
    id BIGSERIAL PRIMARY KEY,

    analista BIGINT NOT NULL,
    funcionario BIGINT NOT NULL,

    telefone VARCHAR(20),
    descricao VARCHAR(150),

    categoria_id BIGINT NOT NULL,
    subcategoria_id BIGINT NOT NULL,
    resolucao_id BIGINT NOT NULL,

    equipe VARCHAR(20) NOT NULL,
    status VARCHAR(20) NOT NULL,

    data TIMESTAMPTZ DEFAULT NOW(),

    CONSTRAINT fk_analista
        FOREIGN KEY (analista)
            REFERENCES funcionarios(id),

    CONSTRAINT fk_funcionario
        FOREIGN KEY (funcionario)
            REFERENCES funcionarios(id),

    CONSTRAINT fk_categoria
        FOREIGN KEY (categoria_id)
            REFERENCES celulares_categorias(id),

    CONSTRAINT fk_subcategoria
        FOREIGN KEY (subcategoria_id)
            REFERENCES celulares_subcategorias(id),

    CONSTRAINT fk_resolucoes
        FOREIGN KEY (resolucao_id)
            REFERENCES celulares_resolucoes(id)
);