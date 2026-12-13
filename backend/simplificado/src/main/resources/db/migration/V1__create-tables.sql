CREATE TABLE enderecos (
    id BIGSERIAL PRIMARY KEY,
    uf VARCHAR(2) NOT NULL,
    cidade VARCHAR(50) NOT NULL,
    bairro VARCHAR(50) NOT NULL,
    rua VARCHAR(50) NOT NULL,
    numero VARCHAR(10) NOT NULL,
    complemento VARCHAR(150) NOT NULL,
    cep VARCHAR(9) NOT NULL
);

CREATE TABLE departamentos (
    id BIGINT PRIMARY KEY,
    nome VARCHAR(30) NOT NULL UNIQUE,
    centro_custo BIGINT NOT NULL UNIQUE,
    endereco_id BIGINT NOT NULL,

    CONSTRAINT fk_departamento_endereco FOREIGN KEY (endereco_id) REFERENCES enderecos(id)
);

CREATE TABLE funcionarios (
    funcional BIGSERIAL PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    perfil VARCHAR(20) DEFAULT 'FUNCIONARIO',
    acesso VARCHAR(20),
    ativo BOOLEAN DEFAULT TRUE,
    departamento_id BIGINT NOT NULL,

    CONSTRAINT fk_funcionario_departamento FOREIGN KEY (departamento_id) REFERENCES departamentos(id)
);