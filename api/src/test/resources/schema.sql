CREATE TABLE IF NOT EXISTS pessoas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    ativo BOOLEAN DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS roles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    funcao VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS pessoa_roles (
    pessoa_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    PRIMARY KEY (pessoa_id, role_id),
    FOREIGN KEY (pessoa_id) REFERENCES pessoas(id),
    FOREIGN KEY (role_id) REFERENCES roles(id)
);

CREATE TABLE IF NOT EXISTS veiculos (
    placa VARCHAR(255) PRIMARY KEY,
    modelo VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS pessoa_veiculos (
    pessoa_id BIGINT NOT NULL,
    veiculo_placa VARCHAR(255) NOT NULL,
    PRIMARY KEY (pessoa_id, veiculo_placa),
    FOREIGN KEY (pessoa_id) REFERENCES pessoas(id),
    FOREIGN KEY (veiculo_placa) REFERENCES veiculos(placa)
);

CREATE TABLE IF NOT EXISTS registros (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_evento VARCHAR(255) NOT NULL UNIQUE,
    tipo VARCHAR(50) NOT NULL,
    placa VARCHAR(255) NOT NULL,
    timestamp TIMESTAMP WITH TIME ZONE NOT NULL,
    id_camera VARCHAR(255) NOT NULL,
    url_imagem VARCHAR(500),
    status VARCHAR(50) NOT NULL,
    timestamp_saida TIMESTAMP WITH TIME ZONE,
    duracao_minutos BIGINT,
    veiculo_placa VARCHAR(255),
    pessoa_id BIGINT,
    FOREIGN KEY (veiculo_placa) REFERENCES veiculos(placa),
    FOREIGN KEY (pessoa_id) REFERENCES pessoas(id)
);